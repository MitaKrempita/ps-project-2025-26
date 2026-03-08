package main.api.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import jdk.jfr.Percentage;
import lombok.Data;

@Data
public class TaxRateRequestDTO {
    @Schema(example = "1")private Integer id;
    @Schema(example = "Samohrana majka") @NotEmpty private String taxName;
    @Schema(example = "250") @Positive @NotNull private Double percentage;
}
