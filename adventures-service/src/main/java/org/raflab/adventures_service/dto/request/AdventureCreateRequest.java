package org.raflab.adventures_service.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class AdventureCreateRequest {
    @NotBlank(message = "Naslov je obavezan")
    private String title;

    @Size(max = 1000)
    private String description;

    @Pattern(regexp = "EASY|MEDIUM|HARD", message = "Tezina moze biti samo EASY, MEDIUM ili HARD")
    private String difficultyLevel;

    @Positive(message = "Cena mora biti veca od nule")
    private Double basePrice;

    private Long categoryId;
}