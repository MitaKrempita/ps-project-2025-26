package org.raflab.adventures_service.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.raflab.adventures_service.dto.response.AdventureDTO;
import org.raflab.adventures_service.service.AdventureService;
import org.springframework.beans.factory.annotation.Autowired;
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
}
