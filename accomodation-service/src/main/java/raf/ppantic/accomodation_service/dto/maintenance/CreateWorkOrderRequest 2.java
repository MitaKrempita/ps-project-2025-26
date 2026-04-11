package raf.ppantic.accomodation_service.dto.maintenance;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request object for creating a work order")
public class CreateWorkOrderRequest {

    @NotNull(message = "Unit ID is required")
    @Schema(description = "ID of the unit to be maintained", example = "1")
    private Long unitId;

    @NotNull(message = "Worker ID is required")
    @Schema(description = "ID of the assigned worker", example = "1")
    private Long workerId;

    @NotNull(message = "Task ID is required")
    @Schema(description = "ID of the maintenance task", example = "1")
    private Long taskId;

    @NotNull(message = "Scheduled date is required")
    @Future(message = "Scheduled date must be in the future")
    @Schema(description = "When the work order is scheduled", example = "2025-07-01T09:00:00")
    private LocalDateTime scheduledFor;
}

