package raf.ppantic.accomodation_service.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateAddressRequest {
    @NotBlank(message = "City is required")
    @Schema(description = "City where address is located", example = "Belgrade")
    private String city;

    @NotBlank(message = "Zip code is required")
    @Schema(description = "Zip code of the location", example = "11000")
    private String zipCode;

    @NotBlank(message = "Street address is required")
    @Schema(description = "Street and number", example = "Sokolska 14")
    private String streetAddress;
}
