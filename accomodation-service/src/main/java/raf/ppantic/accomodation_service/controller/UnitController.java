package raf.ppantic.accomodation_service.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import raf.ppantic.accomodation_service.dto.request.CalculatePriceWithStrategyRequest;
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

    @Operation(summary = "Create a new unit")
    @PostMapping
    public ResponseEntity<UnitResponse> createUnit(@Valid @RequestBody CreateUnitRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(unitService.createUnit(request));
    }

    @Operation(summary = "Get unit by ID")
    @GetMapping("/{id}")
    public ResponseEntity<UnitResponse> getUnitById(@PathVariable Long id) {
        return ResponseEntity.ok(unitService.getUnitById(id));
    }

    @Operation(summary = "Search units by city or type")
    @GetMapping
    public ResponseEntity<List<UnitResponse>> filterUnits(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String unitType) {
        return ResponseEntity.ok(unitService.filterUnits(city, unitType));
    }

    @Operation(summary = "Delete a unit by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUnit(@PathVariable Long id) {
        unitService.deleteUnit(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Set units unavailable during a timeframe")
    @PostMapping("/{id}/availability")
    public ResponseEntity<AvailabilityResponse> blockDates(
            @PathVariable Long id,
            @Valid @RequestBody CreateAvailabilityRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(unitService.blockDates(request));
    }

    @Operation(summary = "Check if unit is available for a timeframe")
    @GetMapping("/{id}/availability")
    public ResponseEntity<Boolean> checkAvailability(
            @PathVariable Long id,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        return ResponseEntity.ok(unitService.isUnitAvailable(id, startDate, endDate));
    }

    @Operation(summary = "Calculate the price of a stay")
    @GetMapping("/{id}/price")
    public ResponseEntity<PriceCalculationResponse> calculatePrice(
            @PathVariable Long id,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        return ResponseEntity.ok(unitService.calculatePrice(id, startDate, endDate));
    }

    @PostMapping("/calculate-price-strategy")
    public ResponseEntity<PriceCalculationResponse> calculatePriceWithStrategy(
            @Valid @RequestBody CalculatePriceWithStrategyRequest request) {
        return ResponseEntity.ok(unitService.calculatePriceWithStrategy(request));
    }

    @Operation(summary = "Create an address")
    @PostMapping("/addresses")
    public ResponseEntity<AddressResponse> createAddress(@Valid @RequestBody CreateAddressRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(unitService.createAddress(request));
    }

    @Operation(summary = "Update an existing address")
    @PutMapping("/addresses/{id}")
    public ResponseEntity<AddressResponse> updateAddress(
            @PathVariable Long id,
            @Valid @RequestBody CreateAddressRequest request) {
        return ResponseEntity.ok(unitService.updateAddress(id, request));
    }

    @Operation(summary = "Delete an address by ID")
    @DeleteMapping("/addresses/{id}")
    public ResponseEntity<Void> deleteAddress(@PathVariable Long id) {
        unitService.deleteAddress(id);
        return ResponseEntity.noContent().build();
    }
}
