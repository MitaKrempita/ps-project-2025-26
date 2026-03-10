package raf.ppantic.maintenance_service.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import raf.ppantic.maintenance_service.entity.WorkOrderStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request object for updating work order status")
public class UpdateWorkOrderStatusRequest {

    @NotNull(message = "Status is required")
    @Schema(description = "New status", example = "IN_PROGRESS")
    private WorkOrderStatus status;
}
