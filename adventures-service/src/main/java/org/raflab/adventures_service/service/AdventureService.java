package org.raflab.adventures_service.service;

import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.raflab.adventures_service.client.GuideClient;
import org.raflab.adventures_service.dto.external.GuideDTO;
import org.raflab.adventures_service.dto.request.AdventureCreateRequest;
import org.raflab.adventures_service.dto.response.AdventureDTO;
import org.raflab.adventures_service.factory.GearMessageFactory;
import org.raflab.adventures_service.model.Adventure;
import org.raflab.adventures_service.model.AdventureCategory;
import org.raflab.adventures_service.model.GearRequirement;
import org.raflab.adventures_service.model.TimeSlot;
import org.raflab.adventures_service.repository.AdventureCategoryRepository;
import org.raflab.adventures_service.repository.AdventureRepository;
import org.raflab.adventures_service.strategy.PricingStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RefreshScope
public class AdventureService {

    @Autowired
    private AdventureRepository adventureRepository;

    @Autowired
    private AdventureCategoryRepository categoryRepository;

    @Autowired
    private GuideClient guideClient;

    @Autowired
    private List<PricingStrategy> pricingStrategies;

    public GuideDTO fallbackGetGuide(Long id, Throwable t) {
        GuideDTO fallback = new GuideDTO();
        fallback.setId(id);
        if (t instanceof CallNotPermittedException) {
            fallback.setFullName("Osigurac otvoren");
            fallback.setBio("Poziv blokiran jer je osigurac otvoren.");
        } else {
            fallback.setFullName("Vodic nedostupan");
            fallback.setBio("Greska pri pozivu servisa: " + t.getMessage());
        }
        return fallback;
    }

    @CircuitBreaker(name = "guideServiceCB", fallbackMethod = "fallbackGetGuide")
    @Retry(name = "guideServiceRetry")
    public GuideDTO getGuideForAdventure(Long guideId) {
        return guideClient.getGuideById(guideId);
    }

    public List<GuideDTO> fallbackGetGuides(Throwable t) {
        GuideDTO fallback = new GuideDTO();
        if (t instanceof CallNotPermittedException) {
            fallback.setFullName("Osigurac otvoren");
            fallback.setBio("Poziv blokiran jer je osigurac otvoren.");
        } else {
            fallback.setFullName("Vodici nedostupni");
            fallback.setBio("Greška: " + t.getMessage());
        }
        return List.of(fallback);
    }

    @CircuitBreaker(name = "guideServiceCB", fallbackMethod = "fallbackGetGuides")
    public List<GuideDTO> getAllGuidesFromExternal() {
        return guideClient.getAllGuides();
    }

    @CircuitBreaker(name = "guideServiceCB", fallbackMethod = "fallbackGetGuides")
    public List<GuideDTO> getTopRatedGuidesFromExternal(Double minRating) {
        return guideClient.getTopRatedGuides(minRating);
    }

    public Double calculateFinalPrice(Long adventureId) {
        Adventure adventure = adventureRepository.findById(adventureId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Avantura nije pronadjena"));

        Double basePrice = adventure.getBasePrice();
        String difficulty = adventure.getDifficultyLevel().toLowerCase();
        PricingStrategy chosenStrategy = null;

        for (PricingStrategy s : pricingStrategies) {
            if (s.getClass().getSimpleName().toLowerCase().contains(difficulty)) {
                chosenStrategy = s;
                break;
            }
        }
        if (chosenStrategy == null) {
            chosenStrategy = pricingStrategies.get(1);
        }

        return chosenStrategy.calculatePrice(basePrice);
    }

    public List<String> getGearNotices(Long adventureId) {
        Adventure adventure = adventureRepository.findById(adventureId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Avantura nije pronadjena"));

        List<String> notices = new ArrayList<>();

        for (GearRequirement gear : adventure.getGearRequirements()) {
            String type = gear.getIsMandatory() ? "MANDATORY" : "OPTIONAL";
            String notice = GearMessageFactory.createGearNotice(type, gear.getItemName());
            notices.add(notice);
        }

        return notices;
    }

    public List<AdventureDTO> getHighlyRated(Double minRating) {
        List<Adventure> adventures = adventureRepository.findHighlyRatedAdventures(minRating);
        List<AdventureDTO> dtos = new ArrayList<>();

        for (Adventure a : adventures) {
            dtos.add(this.convertToDTO(a));
        }

        return dtos;
    }

    public List<AdventureDTO> getAvailableAdventures() {
        List<Adventure> adventures = adventureRepository.findAvailableAdventures();
        List<AdventureDTO> dtos = new ArrayList<>();

        for (Adventure a : adventures) {
            dtos.add(this.convertToDTO(a));
        }

        return dtos;
    }

    public List<AdventureDTO> findAll() {
        List<Adventure> adventures = adventureRepository.findAll();
        List<AdventureDTO> dtos = new ArrayList<>();

        for (Adventure a : adventures) {
            dtos.add(this.convertToDTO(a));
        }

        return dtos;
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
        List<Adventure> adventures = adventureRepository.findByDifficultyLevel(difficulty);
        List<AdventureDTO> dtos = new ArrayList<>();

        for (Adventure a : adventures) {
            dtos.add(this.convertToDTO(a));
        }

        return dtos;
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