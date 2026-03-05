package raf.ppantic.accomodation_service.controller;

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

    @PostMapping
    public ResponseEntity<FacilityResponse> createFacility(@Valid @RequestBody CreateFacilityRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(facilityService.createFacility(request));
    }

    @GetMapping
    public ResponseEntity<List<FacilityResponse>> getAllFacilities() {
        return ResponseEntity.ok(facilityService.getAllFacilities());
    }

    @PostMapping("/price-tiers")
    public ResponseEntity<PriceTierResponse> createPriceTier(@Valid @RequestBody CreatePriceTierRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(facilityService.createPriceTier(request));
    }

    @GetMapping("/price-tiers/{unitId}")
    public ResponseEntity<List<PriceTierResponse>> getPriceTiersForUnit(@PathVariable Long unitId) {
        return ResponseEntity.ok(facilityService.getPriceTiersForUnit(unitId));
    }
}
