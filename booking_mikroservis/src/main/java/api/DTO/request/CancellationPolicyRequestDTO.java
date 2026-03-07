package api.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CancellationPolicyRequestDTO {
    @NotNull
    @Schema(example = "1")
    private Integer id;
    @NotNull
    @Schema(example = "Free 48h")
    private String policyName;
    @NotNull
    @Schema(example = "100")
    private Integer refundPercentage;
}
