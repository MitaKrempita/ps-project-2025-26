package raf.ppantic.accomodation_service.dto.maintenance;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Maintenance log entry returned by the API")
public class MaintenanceLogResponse {
    private Long id;
    private Long unitId;
    private String taskDescription;
    private String workerName;
    private LocalDateTime completedAt;
    private String notes;
}
