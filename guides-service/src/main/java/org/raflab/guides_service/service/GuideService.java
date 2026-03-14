package org.raflab.guides_service.service;

import org.raflab.guides_service.dto.request.GuideCreateRequest;
import org.raflab.guides_service.dto.response.GuideDTO;
import org.raflab.guides_service.model.Guide;
import org.raflab.guides_service.repository.GuideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GuideService {

    @Autowired
    private GuideRepository guideRepository;

    public List<GuideDTO> findAll() {
        return guideRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<GuideDTO> findHighRated(Double minRating) {
        return guideRepository.findAll().stream()
                .filter(g -> g.getRating() >= minRating)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void delete(Long id) {
        if (!guideRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Vodic sa ID-jem " + id + " ne postoji.");
        }
        guideRepository.deleteById(id);
    }

    public GuideDTO save(GuideCreateRequest request) {
        Guide guide = new Guide();
        guide.setFirstName(request.getFirstName());
        guide.setLastName(request.getLastName());
        guide.setBio(request.getBio());
        guide.setRating(request.getRating());

        Guide saved = guideRepository.save(guide);
        return convertToDTO(saved);
    }

    public GuideDTO findById(Long id) {
        Guide guide = guideRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vodic sa ID-jem " + id + " ne postoji."));
        return convertToDTO(guide);
    }

    @Transactional
    public GuideDTO updateGuide(Long id, GuideCreateRequest request) {
        Guide guide = guideRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vodic sa ID-jem " + id + " ne postoji."));

        guide.setFirstName(request.getFirstName());
        guide.setLastName(request.getLastName());
        guide.setBio(request.getBio());
        guide.setRating(request.getRating());

        return convertToDTO(guideRepository.save(guide));
    }

    private GuideDTO convertToDTO(Guide guide) {
        GuideDTO dto = new GuideDTO();
        dto.setId(guide.getId());
        dto.setFullName(guide.getFirstName() + " " + guide.getLastName());
        dto.setBio(guide.getBio());
        dto.setRating(guide.getRating());

        if (guide.getCertifications() != null) {
            dto.setCertifications(guide.getCertifications().stream()
                    .map(c -> c.getName() + " " + c.getIssuingBody())
                    .collect(Collectors.toList()));
        }

        if (guide.getLanguages() != null) {
            dto.setLanguages(guide.getLanguages().stream()
                    .map(l -> l.getLanguageName())
                    .collect(Collectors.toList()));
        }

        return dto;
    }
}