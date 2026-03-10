package raf.ppantic.maintenance_service.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Maintenance task details returned by the API")
public class MaintenanceTaskResponse {
    private Long id;
    private String taskName;
    private Integer estimatedDurationHours;
}
