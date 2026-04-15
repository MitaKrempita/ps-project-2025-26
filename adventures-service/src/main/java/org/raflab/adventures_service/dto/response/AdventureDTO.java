package org.raflab.adventures_service.dto.response;

import lombok.Data;

@Data
public class AdventureDTO {
    private Long id;
    private String title;
    private String description;
    private String difficultyLevel;
    private Double basePrice;
    private String categoryName;
}
