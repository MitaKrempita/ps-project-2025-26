package raf.ppantic.maintenance_service.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request object for creating a maintenance task")
public class CreateMaintenanceTaskRequest {

    @NotBlank(message = "Task name is required")
    @Schema(description = "Name of the task", example = "General Cleaning")
    private String taskName;

    @NotNull(message = "Estimated duration is required")
    @Positive(message = "Duration must be positive")
    @Schema(description = "Estimated duration in hours", example = "3")
    private Integer estimatedDurationHours;
}