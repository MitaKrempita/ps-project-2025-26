package raf.ppantic.accomodation_service.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import raf.ppantic.accomodation_service.dto.request.CreateFacilityRequest;
import raf.ppantic.accomodation_service.dto.request.CreatePriceTierRequest;
import raf.ppantic.accomodation_service.dto.response.FacilityResponse;
import raf.ppantic.accomodation_service.dto.response.PriceTierResponse;
import raf.ppantic.accomodation_service.entity.Facility;
import raf.ppantic.accomodation_service.service.FacilityService;

import java.util.List;

@RestController
@RequestMapping("/facilities")
@RequiredArgsConstructor
public class FacilityController {
    private final FacilityService facilityService;

    @Operation(summary = "Create a facility")
    @PostMapping
    public ResponseEntity<FacilityResponse> createFacility(@Valid @RequestBody CreateFacilityRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(facilityService.createFacility(request));
    }

    @Operation(summary = "Get a list of all possible facilities")
    @GetMapping
    public ResponseEntity<List<FacilityResponse>> getAllFacilities() {
        return ResponseEntity.ok(facilityService.getAllFacilities());
    }

    @Operation(summary = "Create a price tier for an unit")
    @PostMapping("/price-tiers")
    public ResponseEntity<PriceTierResponse> createPriceTier(@Valid @RequestBody CreatePriceTierRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(facilityService.createPriceTier(request));
    }

    @Operation(summary = "Get all price tiers for a specific unit")
    @GetMapping("/price-tiers/{unitId}")
    public ResponseEntity<List<PriceTierResponse>> getPriceTiersForUnit(@PathVariable Long unitId) {
        return ResponseEntity.ok(facilityService.getPriceTiersForUnit(unitId));
    }

    @Operation(summary = "Update an existing price tier")
    @PutMapping("/price-tiers/{id}")
    public ResponseEntity<PriceTierResponse> updatePriceTier(
            @PathVariable Long id,
            @Valid @RequestBody CreatePriceTierRequest request) {
        return ResponseEntity.ok(facilityService.updatePriceTier(id, request));
    }

    @Operation(summary = "Delete a price tier by ID")
    @DeleteMapping("/price-tiers/{id}")
    public ResponseEntity<Void> deletePriceTier(@PathVariable Long id) {
        facilityService.deletePriceTier(id);
        return ResponseEntity.noContent().build();
    }

}
