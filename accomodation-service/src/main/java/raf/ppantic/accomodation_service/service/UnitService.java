package raf.ppantic.accomodation_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import raf.ppantic.accomodation_service.client.BookingClient;
import raf.ppantic.accomodation_service.dto.request.*;
import raf.ppantic.accomodation_service.dto.response.*;
import raf.ppantic.accomodation_service.entity.*;
import raf.ppantic.accomodation_service.factory.AccomodationUnit;
import raf.ppantic.accomodation_service.factory.AccomodationUnitFactory;
import raf.ppantic.accomodation_service.repository.*;
import raf.ppantic.accomodation_service.strategy.PricingStrategy;
import raf.ppantic.accomodation_service.strategy.PricingStrategyContext;
import raf.ppantic.accomodation_service.strategy.PromoCodePricingStrategy;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class UnitService {
    private final UnitRepository unitRepository;
    private final AddressRepository addressRepository;
    private final PriceTierRepository priceTierRepository;
    private final AvailabilityCalendarRepository availabilityCalendarRepository;
    private final FacilityRepository facilityRepository;

    private final AccomodationUnitFactory unitFactory;
    private final PricingStrategyContext strategyContext;
    private final BookingClient bookingClient;


    // unit crud
    public UnitResponse createUnit(CreateUnitRequest request) {
        Address address = addressRepository.findById(request.getAddressId())
                .orElseThrow(() -> new RuntimeException("Address not found with id: " + request.getAddressId()));

        List<Facility> facilities = facilityRepository.findAllById(request.getFacilityIds());

        Unit unit = new Unit();
        unit.setName(request.getName());
        unit.setUnitType(request.getUnitType());
        unit.setBasePrice(request.getBasePrice());
        unit.setAddress(address);
        unit.setFacilities(facilities);

        return mapToUnitResponse(unitRepository.save(unit));
    }

    public UnitResponse getUnitById(Long id) {
        Unit unit = unitRepository.findById(id).orElseThrow(() -> new RuntimeException("Unit not found with id: " + id));
        return mapToUnitResponse(unit);
    }

    public List<UnitResponse> filterUnits(String city, String unitType) {
        List<Unit> units;
        if (city != null && unitType != null) {
            units = unitRepository.findByUnitTypeAndAddress_City(unitType, city);
        } else if (city != null) {
            units = unitRepository.findByAddress_City(city);
        } else if (unitType != null) {
            units = unitRepository.findByUnitType(unitType);
        } else {
            units = unitRepository.findAll();
        }
        return units.stream().map(this::mapToUnitResponse).toList();
    }

    public void deleteUnit(Long id) {
        Unit unit = unitRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Unit not found with id: " + id));

        List<BookingClient.BookingDTO> activeBookings = bookingClient.getBookingsByUnitId(id)
                .stream()
                .filter(b -> "CONFIRMED".equalsIgnoreCase(b.status()) || "PENDING".equalsIgnoreCase(b.status()))
                .toList();

        if (!activeBookings.isEmpty()) {
            throw new IllegalStateException("Cannot delete unit with " + activeBookings.size() + " active bookings");
        }
        unitRepository.deleteById(id);
    }

    // dostupnost

    public AvailabilityResponse blockDates(CreateAvailabilityRequest request) {
        if (request.getBlockedDateStart().isAfter(request.getBlockedDateEnd())) {
            throw new IllegalArgumentException("Start date must be before end date");
        }

        Unit unit = unitRepository.findById(request.getUnitId()).orElseThrow(() -> new RuntimeException("Unit not found with id: " + request.getUnitId()));

        AvailabilityCalendar entry = new AvailabilityCalendar();
        entry.setUnit(unit);
        entry.setBlockedDateStart(request.getBlockedDateStart());
        entry.setBlockedDateEnd(request.getBlockedDateEnd());
        entry.setReason(request.getReason());

        AvailabilityCalendar saved = availabilityCalendarRepository.save(entry);
        return new AvailabilityResponse(saved.getId(), unit.getId(), saved.getBlockedDateStart(), saved.getBlockedDateEnd(), saved.getReason());
    }

    public boolean isUnitAvailable(Long unitId, LocalDate startDate, LocalDate endDate) {
        return !availabilityCalendarRepository.existsOverlap(unitId, startDate, endDate);
    }

    // kalkulacija cene

    public PriceCalculationResponse calculatePrice(Long unitId, LocalDate startDate, LocalDate endDate) {
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date must be before end date");
        }


        Unit unit = unitRepository.findById(unitId)
                .orElseThrow(() -> new RuntimeException("Unit not found with id: " + unitId));

        int nights = (int) ChronoUnit.DAYS.between(startDate, endDate);
        if (nights == 0) throw new IllegalArgumentException("Minimum stay is 1 night");

        double multiplier = priceTierRepository
                .findActiveForDate(unitId, startDate)
                .map(PriceTier::getMultiplier)
                .orElse(1.0);

        double facilitiesExtraCost = unit.getFacilities()
                .stream()
                .mapToDouble(Facility::getExtraCost)
                .sum();

        double totalPrice = ((unit.getBasePrice() * multiplier) + facilitiesExtraCost) * nights;

        return new PriceCalculationResponse(
                unitId,
                startDate,
                endDate,
                nights,
                unit.getBasePrice(),
                multiplier,
                facilitiesExtraCost,
                totalPrice,
                0,
                null,
                null
        );
    }

    public PriceCalculationResponse calculatePriceWithStrategy(CalculatePriceWithStrategyRequest request) {
        if (request.getStartDate().isAfter(request.getEndDate())) {
            throw new IllegalArgumentException("Start date must be before end date");
        }

        Unit unit = unitRepository.findById(request.getUnitId())
                .orElseThrow(() -> new RuntimeException("Unit not found with id: " + request.getUnitId()));

        AccomodationUnit accommodationUnit = unitFactory.create(unit);

        int nights = (int) java.time.temporal.ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate());
        if (nights == 0) throw new IllegalArgumentException("Minimum stay is 1 night");
        if (nights < accommodationUnit.getMinStayNights()) {
            throw new IllegalArgumentException("Minimum stay for this unit type is " + accommodationUnit.getMinStayNights() + " nights");
        }
        if (nights > accommodationUnit.getMaxStayNights()) {
            throw new IllegalArgumentException("Maximum stay for this unit type is " + accommodationUnit.getMaxStayNights() + " nights");
        }
        if (request.getGuestCount() > accommodationUnit.getMaxGuests()) {
            throw new IllegalArgumentException("Maximum guests for this unit type is " + accommodationUnit.getMaxGuests());
        }

        PricingStrategy strategy = request.getStrategyType() != null
                ? strategyContext.getStrategy(request.getStrategyType())
                : strategyContext.autoSelectStrategy(request.getStartDate());

        if (strategy instanceof PromoCodePricingStrategy promoStrategy) {
            promoStrategy.setPromoCode(request.getPromoCode());
        }

        double multiplier = strategy.calculateMultiplier(unit, request.getStartDate(), request.getEndDate());
        double facilitiesExtraCost = unit.getFacilities().stream().mapToDouble(Facility::getExtraCost).sum();
        double cleaningFee = unit.getBasePrice() * accommodationUnit.getCleaningFeeMultiplier();

        double totalPrice = ((unit.getBasePrice() * multiplier) + facilitiesExtraCost + cleaningFee) * nights;

        return new PriceCalculationResponse(
                unit.getId(),
                request.getStartDate(),
                request.getEndDate(),
                nights,
                unit.getBasePrice(),
                multiplier,
                facilitiesExtraCost,
                cleaningFee,
                totalPrice,
                strategy.getType().name(),
                strategy.getDescription()
        );
    }

    public UnitResponse updateUnit(Long id, UpdateUnitRequest request) {
        Unit unit = unitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Unit not found with id: " + id));

        Address address = addressRepository.findById(request.getAddressId())
                .orElseThrow(() -> new RuntimeException("Address not found with id: " + request.getAddressId()));

        List<Facility> facilities = facilityRepository.findAllById(request.getFacilityIds());

        unit.setName(request.getName());
        unit.setUnitType(request.getUnitType());
        unit.setBasePrice(request.getBasePrice());
        unit.setAddress(address);
        unit.setFacilities(facilities);

        return mapToUnitResponse(unitRepository.save(unit));
    }

    public AddressResponse updateAddress(Long id, CreateAddressRequest request) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found with id: " + id));

        address.setCity(request.getCity());
        address.setZipCode(request.getZipCode());
        address.setStreetAddress(request.getStreetAddress());

        return mapToAddressResponse(addressRepository.save(address));
    }

    public void deleteAddress(Long id) {
        if (!addressRepository.existsById(id)) {
            throw new RuntimeException("Address not found with id: " + id);
        }
        addressRepository.deleteById(id);
    }

    // adresa
    public AddressResponse createAddress(CreateAddressRequest request) {
        Address address = new Address();
        address.setCity(request.getCity());
        address.setZipCode(request.getZipCode());
        address.setStreetAddress(request.getStreetAddress());
        return mapToAddressResponse(addressRepository.save(address));
    }

    // mapperi
    private UnitResponse mapToUnitResponse(Unit unit) {
        List<FacilityResponse> facilityResponses = unit.getFacilities()
                .stream()
                .map(f -> new FacilityResponse(f.getId(), f.getName(), f.getExtraCost()))
                .toList();

        AddressResponse addressResponse = mapToAddressResponse(unit.getAddress());

        return new UnitResponse(
                unit.getId(),
                unit.getName(),
                unit.getUnitType(),
                unit.getBasePrice(),
                addressResponse,
                facilityResponses
        );
    }

    private AddressResponse mapToAddressResponse(Address address) {
        return new AddressResponse(
                address.getId(),
                address.getCity(),
                address.getZipCode(),
                address.getStreetAddress()
        );
    }
}
