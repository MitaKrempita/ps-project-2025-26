package org.raflab.adventures_service.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.raflab.adventures_service.dto.request.AdventureCreateRequest;
import org.raflab.adventures_service.dto.response.AdventureDTO;
import org.raflab.adventures_service.service.AdventureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/adventures")
public class AdventureController {

    @Autowired
    private AdventureService adventureService;

    @GetMapping
    @Operation(summary = "Dobijanje svih avantura")
    public List<AdventureDTO> getAll() {
        return adventureService.findAll();
    }

    @PostMapping
    @Operation(summary = "Kreiranje nove avanture")
    public ResponseEntity<AdventureDTO> create(@Valid @RequestBody AdventureCreateRequest request) {
        AdventureDTO created = adventureService.createAdventure(request);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Brisanje avanture")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        adventureService.deleteAdventure(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/searchByDiffiulty")
    @Operation(summary = "Filtriranje avantura po tezini")
    public List<AdventureDTO> searchByDifficulty(@RequestParam String difficulty) {
        return adventureService.findByDifficulty(difficulty.toUpperCase());
    }

    @GetMapping("/{id}/occupancy")
    @Operation(summary = "Popunjenost avanture")
    public ResponseEntity<String> getOccupancy(@PathVariable Long id) {
        Double percentage = adventureService.calculateAdventureOccupancy(id);

        return ResponseEntity.ok("Ukupna popunjenost za avanturu ID " + id + " je: " + percentage + "%");
    }

    @GetMapping("/{id}")
    @Operation(summary = "Dobijanje detalja avanture po ID")
    public AdventureDTO getById(@PathVariable Long id) {
        return adventureService.findById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Izmena avanture")
    public AdventureDTO update(@PathVariable Long id, @Valid @RequestBody AdventureCreateRequest request) {
        return adventureService.updateAdventure(id, request);
    }
}
