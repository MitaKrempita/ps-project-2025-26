package raf.ppantic.maintenance_service.controller;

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

    @PostMapping
    public ResponseEntity<WorkOrderResponse> createWorkOrder(
            @Valid @RequestBody CreateWorkOrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(workOrderService.createWorkOrder(request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<WorkOrderResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateWorkOrderStatusRequest request) {
        return ResponseEntity.ok(workOrderService.updateStatus(id, request));
    }

    @GetMapping
    public ResponseEntity<List<WorkOrderResponse>> filterWorkOrders(
            @RequestParam(required = false) WorkOrderStatus status,
            @RequestParam(required = false) Long unitId,
            @RequestParam(required = false) Long workerId) {
        return ResponseEntity.ok(workOrderService.filterWorkOrders(status, unitId, workerId));
    }

    @GetMapping("/units/{unitId}/logs")
    public ResponseEntity<List<MaintenanceLogResponse>> getMaintenanceLogs(
            @PathVariable Long unitId) {
        return ResponseEntity.ok(workOrderService.getMaintenanceLogsByUnit(unitId));
    }
}

