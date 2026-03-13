package org.raflab.adventures_service.service;

import org.raflab.adventures_service.dto.response.AdventureDTO;
import org.raflab.adventures_service.model.Adventure;
import org.raflab.adventures_service.repository.AdventureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdventureService {

    @Autowired
    private AdventureRepository adventureRepository;

    public List<AdventureDTO> findAll() {
        return adventureRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private AdventureDTO convertToDTO(Adventure adventure) {
        AdventureDTO dto = new AdventureDTO();
        dto.setId(adventure.getId());
        dto.setTitle(adventure.getTitle());
        dto.setDescription(adventure.getDescription());
        dto.setDifficultyLevel(adventure.getDifficultyLevel());
        dto.setBasePrice(adventure.getBasePrice());

        if (adventure.getCategory() != null) {
            dto.setCategoryName(adventure.getCategory().getName());
        }

        return dto;
    }
}