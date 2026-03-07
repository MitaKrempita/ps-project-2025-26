package api.DTO.request;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class BookingRequestDTO {

    @NotNull
    @Schema(example = "1")
    private Integer id;
    @NotNull
    @Schema(example = "101")
    private Integer unitId;
    @NotNull
    @Schema(example = "1")
    private Integer guestId;
    @Schema(example = "1")
    private Integer policyId;
    @NotNull
    @Schema(example = "2026-03-20T14:00:00")
    private Date startDate;
    @NotNull
    @Schema(example = "2026-03-23T11:00:00")
    private Date endDate;
    @Positive
    @Schema(example = "180")
    private Integer totalPrice;
    @NotEmpty
    @Schema(example = "PENDING")
    private String status;
}
