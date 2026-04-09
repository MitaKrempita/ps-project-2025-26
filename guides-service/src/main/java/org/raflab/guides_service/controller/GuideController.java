package org.raflab.guides_service.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.raflab.guides_service.dto.request.GuideCreateRequest;
import org.raflab.guides_service.dto.response.CertificationDTO;
import org.raflab.guides_service.dto.response.GuideDTO;
import org.raflab.guides_service.service.CertificationService;
import org.raflab.guides_service.service.GuideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guides")
public class GuideController {

    @Autowired
    private GuideService guideService;
    @Autowired
    private CertificationService certificationService;

    @GetMapping
    @Operation(summary = "Prikaz svih vodica sa njihovim sertifikatima")
    public List<GuideDTO> getAll() {
        return guideService.findAll();
    }

    @GetMapping("/top-rated")
    @Operation(summary = "Filtriranje po oceni")
    public List<GuideDTO> getTopRated(@RequestParam Double minRating) {
        return guideService.findHighRated(minRating);
    }

    @PostMapping
    @Operation(summary = "Kreiranje novog vodica")
    public ResponseEntity<GuideDTO> create(@Valid @RequestBody GuideCreateRequest request) {
        return ResponseEntity.status(201).body(guideService.save(request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Brisanje vodica")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        guideService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/certifications")
    @Operation(summary = "Prikaz svih sertifikata za odredjenog vodica")
    public List<CertificationDTO> getCertifications(@PathVariable Long id) {
        return certificationService.getCertificationsByGuideId(id);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Dobijanje detalja jednog vodica")
    public GuideDTO getById(@PathVariable Long id) {
        return guideService.findById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Izmena podataka o vodicu")
    public GuideDTO update(@PathVariable Long id, @Valid @RequestBody GuideCreateRequest request) {
        return guideService.updateGuide(id, request);
    }

    @GetMapping("/{id}/verify")
    @Operation(summary = "Verifikacija vodica")
    public ResponseEntity<String> verifyProfile(@PathVariable Long id) {
        return ResponseEntity.ok(guideService.verifyGuideProfile(id));
    }
}