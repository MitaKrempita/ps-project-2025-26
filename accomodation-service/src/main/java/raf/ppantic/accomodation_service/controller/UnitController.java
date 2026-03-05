package raf.ppantic.accomodation_service.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import raf.ppantic.accomodation_service.dto.request.CreateAddressRequest;
import raf.ppantic.accomodation_service.dto.request.CreateAvailabilityRequest;
import raf.ppantic.accomodation_service.dto.request.CreateUnitRequest;
import raf.ppantic.accomodation_service.dto.response.AddressResponse;
import raf.ppantic.accomodation_service.dto.response.AvailabilityResponse;
import raf.ppantic.accomodation_service.dto.response.PriceCalculationResponse;
import raf.ppantic.accomodation_service.dto.response.UnitResponse;
import raf.ppantic.accomodation_service.service.UnitService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/units")
@RequiredArgsConstructor
public class UnitController {

    private final UnitService unitService;

    @PostMapping
    public ResponseEntity<UnitResponse> createUnit(@Valid @RequestBody CreateUnitRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(unitService.createUnit(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UnitResponse> getUnitById(@PathVariable Long id) {
        return ResponseEntity.ok(unitService.getUnitById(id));
    }

    @GetMapping
    public ResponseEntity<List<UnitResponse>> filterUnits(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String unitType) {
        return ResponseEntity.ok(unitService.filterUnits(city, unitType));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUnit(@PathVariable Long id) {
        unitService.deleteUnit(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/availability")
    public ResponseEntity<AvailabilityResponse> blockDates(
            @PathVariable Long id,
            @Valid @RequestBody CreateAvailabilityRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(unitService.blockDates(request));
    }

    @GetMapping("/{id}/availability")
    public ResponseEntity<Boolean> checkAvailability(
            @PathVariable Long id,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        return ResponseEntity.ok(unitService.isUnitAvailable(id, startDate, endDate));
    }

    @GetMapping("/{id}/price")
    public ResponseEntity<PriceCalculationResponse> calculatePrice(
            @PathVariable Long id,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        return ResponseEntity.ok(unitService.calculatePrice(id, startDate, endDate));
    }

    @PostMapping("/addresses")
    public ResponseEntity<AddressResponse> createAddress(@Valid @RequestBody CreateAddressRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(unitService.createAddress(request));
    }
}
