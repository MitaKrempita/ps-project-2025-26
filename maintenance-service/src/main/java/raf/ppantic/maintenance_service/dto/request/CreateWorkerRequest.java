package raf.ppantic.maintenance_service.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request object for creating a new worker")
public class CreateWorkerRequest {
    @NotBlank(message = "First name is required")
    @Schema(description = "Worker's first name", example = "Marko")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Schema(description = "Worker's last name", example = "Markovic")
    private String lastName;

    @NotBlank(message = "Specialty is required")
    @Schema(description = "Worker's specialty", example = "Electrician")
    private String specialty;
}
