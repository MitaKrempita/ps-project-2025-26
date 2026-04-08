package org.raflab.adventures_service.dto.external;

import lombok.Data;
import java.util.List;

@Data
public class GuideDTO {
    private Long id;
    private String fullName;
    private String bio;
    private Double rating;
    private List<String> certifications;
    private List<String> languages;
}