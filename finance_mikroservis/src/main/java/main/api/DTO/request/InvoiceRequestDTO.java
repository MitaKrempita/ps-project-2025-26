package main.api.DTO.request;

import io.swagger.v3.oas.annotations.media.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class InvoiceRequestDTO {
    @Schema(example = "1") private Integer id;
    @NotNull @Schema(example = "1") private Integer bookingId;
    @NotNull @Schema(example = "1") private Integer taxRateId;
    @NotNull @Positive @Schema(example = "200") private Double subtotal;
    @NotNull @Positive @Schema(example = "500") private Double totalAmount;
    @NotEmpty @Schema(example = "ACTIVE") private String status;


}
