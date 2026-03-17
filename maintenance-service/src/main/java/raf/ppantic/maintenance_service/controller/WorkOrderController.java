package raf.ppantic.maintenance_service.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import raf.ppantic.maintenance_service.dto.request.CreateMaintenanceTaskRequest;
import raf.ppantic.maintenance_service.dto.request.CreateWorkOrderRequest;
import raf.ppantic.maintenance_service.dto.request.CreateWorkerRequest;
import raf.ppantic.maintenance_service.dto.request.UpdateWorkOrderStatusRequest;
import raf.ppantic.maintenance_service.dto.response.MaintenanceLogResponse;
import raf.ppantic.maintenance_service.dto.response.MaintenanceTaskResponse;
import raf.ppantic.maintenance_service.dto.response.WorkOrderResponse;
import raf.ppantic.maintenance_service.dto.response.WorkerResponse;
import raf.ppantic.maintenance_service.entity.WorkOrderStatus;
import raf.ppantic.maintenance_service.service.WorkOrderService;
import raf.ppantic.maintenance_service.service.WorkerService;

import java.util.List;

@RestController
@RequestMapping("/work-orders")
@RequiredArgsConstructor
public class WorkOrderController {

    private final WorkOrderService workOrderService;

    @Operation(summary = "Create a work order")
    @PostMapping
    public ResponseEntity<WorkOrderResponse> createWorkOrder(
            @Valid @RequestBody CreateWorkOrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(workOrderService.createWorkOrder(request));
    }

    @Operation(summary = "Change the status of a work order")
    @PatchMapping("/{id}/status")
    public ResponseEntity<WorkOrderResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateWorkOrderStatusRequest request) {
        return ResponseEntity.ok(workOrderService.updateStatus(id, request));
    }

    @Operation(summary = "Search for work orders by status, worker on unit")
    @GetMapping
    public ResponseEntity<List<WorkOrderResponse>> filterWorkOrders(
            @RequestParam(required = false) WorkOrderStatus status,
            @RequestParam(required = false) Long unitId,
            @RequestParam(required = false) Long workerId) {
        return ResponseEntity.ok(workOrderService.filterWorkOrders(status, unitId, workerId));
    }

    @Operation(summary = "Get logs of work done on a unit")
    @GetMapping("/units/{unitId}/logs")
    public ResponseEntity<List<MaintenanceLogResponse>> getMaintenanceLogs(
            @PathVariable Long unitId) {
        return ResponseEntity.ok(workOrderService.getMaintenanceLogsByUnit(unitId));
    }

    @Operation(summary = "Get a work order by ID")
    @GetMapping("/{id}")
    public ResponseEntity<WorkOrderResponse> getWorkOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(workOrderService.getWorkOrderById(id));
    }

    @Operation(summary = "Delete a work order by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<WorkOrderResponse> deleteWorkOrder(@PathVariable Long id) {
        workOrderService.deleteWorkOrder(id);
        return ResponseEntity.noContent().build();
    }
}

