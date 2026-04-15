package org.raflab.guides_service.service;

import org.raflab.guides_service.dto.response.CertificationDTO;
import org.raflab.guides_service.model.Certification;
import org.raflab.guides_service.model.Guide;
import org.raflab.guides_service.repository.CertificationRepository;
import org.raflab.guides_service.repository.GuideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CertificationService {

    @Autowired
    private CertificationRepository certificationRepository;

    @Autowired
    private GuideRepository guideRepository;

    public List<CertificationDTO> getCertificationsByGuideId(Long guideId) {
        Guide guide = guideRepository.findById(guideId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vodic ne postoji."));

        return guide.getCertifications().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private CertificationDTO convertToDTO(Certification cert) {
        CertificationDTO dto = new CertificationDTO();
        dto.setId(cert.getId());
        dto.setName(cert.getName());
        dto.setIssuingBody(cert.getIssuingBody());
        dto.setExpiryDate(cert.getExpiryDate());

        dto.setExpired(cert.getExpiryDate() != null && cert.getExpiryDate().isBefore(LocalDate.now()));

        return dto;
    }
}