package raf.ppantic.accomodation_service.dto.maintenance;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Work order details returned by the API")
public class WorkOrderResponse {
    private Long id;
    private Long unitId;
    private String workerName;
    private String taskName;
    private Integer estimatedDurationHours;
    private String status;
    private LocalDateTime scheduledFor;
}
