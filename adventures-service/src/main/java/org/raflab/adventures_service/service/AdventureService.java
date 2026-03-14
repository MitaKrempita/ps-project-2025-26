package org.raflab.adventures_service.service;

import com.sun.net.httpserver.HttpsServer;
import org.raflab.adventures_service.dto.request.AdventureCreateRequest;
import org.raflab.adventures_service.dto.response.AdventureDTO;
import org.raflab.adventures_service.model.Adventure;
import org.raflab.adventures_service.model.AdventureCategory;
import org.raflab.adventures_service.model.TimeSlot;
import org.raflab.adventures_service.repository.AdventureCategoryRepository;
import org.raflab.adventures_service.repository.AdventureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdventureService {

    @Autowired
    private AdventureRepository adventureRepository;

    @Autowired
    private AdventureCategoryRepository categoryRepository;

    public List<AdventureDTO> findAll() {
        return adventureRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public AdventureDTO createAdventure(AdventureCreateRequest request) {
        AdventureCategory category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Kategorija sa ID " + request.getCategoryId() + " ne postoji."));

        Adventure adventure = new Adventure();
        adventure.setTitle(request.getTitle());
        adventure.setDescription(request.getDescription());
        adventure.setDifficultyLevel(request.getDifficultyLevel());
        adventure.setBasePrice(request.getBasePrice());
        adventure.setCategory(category);

        Adventure savedAdventure = adventureRepository.save(adventure);

        return convertToDTO(savedAdventure);
    }

    @Transactional
    public void deleteAdventure(Long id) {
        if (!adventureRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Avantura sa ID-jem " + id + " ne postoji.");
        }

        adventureRepository.deleteById(id);
    }

    public List<AdventureDTO> findByDifficulty(String difficulty) {
        return adventureRepository.findByDifficultyLevel(difficulty)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Double calculateAdventureOccupancy(Long adventureId) {
        Adventure adventure = adventureRepository.findById(adventureId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Avantura sa ID " + adventureId + " ne postoji."));
        List<TimeSlot> slots = adventure.getTimeSlots();
        if (slots == null || slots.isEmpty()) {
            return 0.0;
        }

        int totalCurrent = 0;
        int totalMax = 0;

        for (TimeSlot slot : slots) {
            if(slot.getCurrentOccupancy() != null){
                totalCurrent += slot.getCurrentOccupancy();
            }
            if(slot.getMaxParticipants() != null){
                totalMax += slot.getMaxParticipants();
            }
        }

        if (totalMax == 0)
            return 0.0;

        double occupancyPercentage = ((double) totalCurrent / totalMax) * 100;

        return Math.round(occupancyPercentage * 100.0) / 100.0;
    }

    public AdventureDTO findById(Long id) {
        Adventure adventure = adventureRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Avantura sa ID-jem " + id + " ne postoji."));
        return convertToDTO(adventure);
    }

    @Transactional
    public AdventureDTO updateAdventure(Long id, AdventureCreateRequest request) {
        Adventure adventure = adventureRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Avantura sa ID-jem " + id + " ne postoji."));

        AdventureCategory category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Kategorija ne postoji."));

        adventure.setTitle(request.getTitle());
        adventure.setDescription(request.getDescription());
        adventure.setDifficultyLevel(request.getDifficultyLevel());
        adventure.setBasePrice(request.getBasePrice());
        adventure.setCategory(category);

        return convertToDTO(adventureRepository.save(adventure));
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