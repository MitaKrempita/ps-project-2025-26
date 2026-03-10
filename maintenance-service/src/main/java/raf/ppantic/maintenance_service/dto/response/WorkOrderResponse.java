package raf.ppantic.maintenance_service.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import raf.ppantic.maintenance_service.entity.WorkOrderStatus;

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
    private WorkOrderStatus status;
    private LocalDateTime scheduledFor;
}
