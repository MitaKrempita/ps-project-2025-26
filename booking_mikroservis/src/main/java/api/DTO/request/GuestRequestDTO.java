package api.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GuestRequestDTO {
    @NotNull
    @Schema(example = "1")
    private Integer id;
    @NotNull
    @Schema(example = "Mila")
    private String firstName;
    @NotNull
    @Schema(example = "Nikolic")
    private String lastName;
    @NotNull
    @Schema(example = "mila@example.com")
    private String email;
    @NotNull
    @Schema(example = "+381601234567")
    private String telefon;
}
