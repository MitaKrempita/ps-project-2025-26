package raf.ppantic.accomodation_service.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import raf.ppantic.accomodation_service.dto.maintenance.CreateWorkOrderRequest;
import raf.ppantic.accomodation_service.dto.maintenance.MaintenanceLogResponse;
import raf.ppantic.accomodation_service.dto.maintenance.WorkOrderResponse;
import raf.ppantic.accomodation_service.service.MaintenanceIntegrationService;

import java.util.List;

@RestController
@RequestMapping("/maintenance")
@RequiredArgsConstructor
public class MaintenanceController {
    private final MaintenanceIntegrationService maintenanceIntegrationService;

    @Operation(summary = "Create a work order for a unit")
    @PostMapping("/work-orders")
    public ResponseEntity<WorkOrderResponse> createWorkOrder(
            @RequestBody CreateWorkOrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(maintenanceIntegrationService.createWorkOrder(request));
    }

    @Operation(summary = "Get a work order by ID")
    @GetMapping("/work-orders/{id}")
    public ResponseEntity<WorkOrderResponse> getWorkOrder(@PathVariable Long id) {
        return ResponseEntity.ok(maintenanceIntegrationService.getWorkOrderById(id));
    }

    @Operation(summary = "Get maintenance logs for a unit")
    @GetMapping("/units/{unitId}/logs")
    public ResponseEntity<List<MaintenanceLogResponse>> getLogs(@PathVariable Long unitId) {
        return ResponseEntity.ok(maintenanceIntegrationService.getMaintenanceLogsForUnit(unitId));
    }
}
