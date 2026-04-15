package org.raflab.guides_service.dto.response;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CertificationDTO {
    private Long id;
    private String name;
    private String issuingBody;
    private LocalDate expiryDate;
    private boolean isExpired;
}