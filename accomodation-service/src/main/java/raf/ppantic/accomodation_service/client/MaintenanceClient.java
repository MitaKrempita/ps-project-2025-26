package raf.ppantic.accomodation_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import raf.ppantic.accomodation_service.dto.maintenance.CreateWorkOrderRequest;
import raf.ppantic.accomodation_service.dto.maintenance.MaintenanceLogResponse;
import raf.ppantic.accomodation_service.dto.maintenance.WorkOrderResponse;

import java.util.List;

@FeignClient(name = "maintenance-service", url = "${maintenance-service.url}")
public interface MaintenanceClient {
    @PostMapping("/work-orders")
    WorkOrderResponse createWorkOrder(@RequestBody CreateWorkOrderRequest request);

    @GetMapping("/work-orders/{id}")
    WorkOrderResponse getWorkOrderById(@PathVariable Long id);

    @GetMapping("/work-orders/units/{unitId}/logs")
    List<MaintenanceLogResponse> getMaintenanceLogsForUnit(@PathVariable Long unitId);


}
