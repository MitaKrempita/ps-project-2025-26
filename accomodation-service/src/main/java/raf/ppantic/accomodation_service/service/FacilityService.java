package raf.ppantic.accomodation_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import raf.ppantic.accomodation_service.dto.request.CreateFacilityRequest;
import raf.ppantic.accomodation_service.dto.request.CreatePriceTierRequest;
import raf.ppantic.accomodation_service.dto.response.FacilityResponse;
import raf.ppantic.accomodation_service.dto.response.PriceTierResponse;
import raf.ppantic.accomodation_service.entity.Facility;
import raf.ppantic.accomodation_service.entity.PriceTier;
import raf.ppantic.accomodation_service.entity.Unit;
import raf.ppantic.accomodation_service.repository.FacilityRepository;
import raf.ppantic.accomodation_service.repository.PriceTierRepository;
import raf.ppantic.accomodation_service.repository.UnitRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FacilityService {
    private final FacilityRepository facilityRepository;
    private final PriceTierRepository priceTierRepository;
    private final UnitRepository unitRepository;

    // facility metode
    public FacilityResponse createFacility(CreateFacilityRequest request) {
        Facility facility = new Facility();
        facility.setName(request.getName());
        facility.setExtraCost(request.getExtraCost());

        Facility saved = facilityRepository.save(facility);
        return mapToFacilityResponse(saved);
    }

    public List<FacilityResponse> getAllFacilities() {
        return facilityRepository.findAll()
                .stream()
                .map(this::mapToFacilityResponse)
                .toList();
    }

    // price tier metode

    public PriceTierResponse createPriceTier(CreatePriceTierRequest request) {
        if (request.getStartDate().isAfter(request.getEndDate())) {
            throw new IllegalArgumentException("Start date must be before end date");
        }

        Unit unit = unitRepository.findById(request.getUnitId())
                .orElseThrow(() -> new RuntimeException("Unit ID " + request.getUnitId() + " not found"));

        PriceTier tier = new PriceTier();
        tier.setUnit(unit);
        tier.setName(request.getName());
        tier.setMultiplier(request.getMultiplier());
        tier.setStartDate(request.getStartDate());
        tier.setEndDate(request.getEndDate());

        return mapToPriceTierResponse(priceTierRepository.save(tier));
    }

    public List<PriceTierResponse> getPriceTiersForUnit(Long unitId) {
        return priceTierRepository.findByUnit_Id(unitId)
                .stream()
                .map(this::mapToPriceTierResponse)
                .toList();
    }

    public FacilityResponse updateFacility(Long id, CreateFacilityRequest request) {
        Facility facility = facilityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facility not found with id: " + id));

        facility.setName(request.getName());
        facility.setExtraCost(request.getExtraCost());

        return mapToFacilityResponse(facilityRepository.save(facility));
    }

    public void deleteFacility(Long id) {
        if (!facilityRepository.existsById(id)) {
            throw new RuntimeException("Facility not found with id: " + id);
        }
        facilityRepository.deleteById(id);
    }

    public PriceTierResponse updatePriceTier(Long id, CreatePriceTierRequest request) {
        if (request.getStartDate().isAfter(request.getEndDate())) {
            throw new IllegalArgumentException("Start date must be before end date");
        }

        PriceTier tier = priceTierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("PriceTier not found with id: " + id));

        Unit unit = unitRepository.findById(request.getUnitId())
                .orElseThrow(() -> new RuntimeException("Unit not found with id: " + request.getUnitId()));

        tier.setUnit(unit);
        tier.setName(request.getName());
        tier.setMultiplier(request.getMultiplier());
        tier.setStartDate(request.getStartDate());
        tier.setEndDate(request.getEndDate());

        return mapToPriceTierResponse(priceTierRepository.save(tier));
    }

    public void deletePriceTier(Long id) {
        if (!priceTierRepository.existsById(id)) {
            throw new RuntimeException("PriceTier not found with id: " + id);
        }
        priceTierRepository.deleteById(id);
    }


    // mapperi
    private FacilityResponse mapToFacilityResponse(Facility facility) {
        return new FacilityResponse(
                facility.getId(),
                facility.getName(),
                facility.getExtraCost()
        );
    }

    private PriceTierResponse mapToPriceTierResponse(PriceTier tier) {
        return new PriceTierResponse(
                tier.getId(),
                tier.getName(),
                tier.getMultiplier(),
                tier.getStartDate(),
                tier.getEndDate()
        );
    }
}
