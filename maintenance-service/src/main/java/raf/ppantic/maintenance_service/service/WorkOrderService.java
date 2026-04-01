package raf.ppantic.maintenance_service.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import raf.ppantic.maintenance_service.dto.request.CreateWorkOrderRequest;
import raf.ppantic.maintenance_service.dto.request.UpdateWorkOrderStatusRequest;
import raf.ppantic.maintenance_service.dto.response.MaintenanceLogResponse;
import raf.ppantic.maintenance_service.dto.response.WorkOrderResponse;
import raf.ppantic.maintenance_service.entity.*;
import raf.ppantic.maintenance_service.repository.MaintenanceLogRepository;
import raf.ppantic.maintenance_service.repository.MaintenanceTaskRepository;
import raf.ppantic.maintenance_service.repository.WorkOrderRepository;
import raf.ppantic.maintenance_service.repository.WorkerRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkOrderService {
    private final WorkOrderRepository workOrderRepository;
    private final WorkerRepository workerRepository;
    private final MaintenanceTaskRepository maintenanceTaskRepository;
    private final MaintenanceLogRepository maintenanceLogRepository;

    public WorkOrderResponse createWorkOrder(CreateWorkOrderRequest request) {
        validateTaskExists(request.getTaskId());

        Worker worker = workerRepository.findById(request.getWorkerId())
                .orElseThrow(() -> new RuntimeException("Worker not found with id: " + request.getWorkerId()));

        MaintenanceTask task = maintenanceTaskRepository.findById(request.getTaskId())
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + request.getTaskId()));

        validateWorkerAvailability(request.getWorkerId(), request.getScheduledFor());

        WorkOrder workOrder = new WorkOrder();
        workOrder.setUnitId(request.getUnitId());
        workOrder.setWorker(worker);
        workOrder.setTask(task);
        workOrder.setStatus(WorkOrderStatus.PENDING);
        workOrder.setScheduledFor(request.getScheduledFor());

        return mapToWorkOrderResponse(workOrderRepository.save(workOrder));
    }

    public WorkOrderResponse updateStatus(Long id, UpdateWorkOrderStatusRequest request) {
        WorkOrder order = workOrderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Work order not found with id: " + id));

        validateStatusTransition(order.getStatus(), request.getStatus());

        order.setStatus(request.getStatus());

        if (request.getStatus() == WorkOrderStatus.COMPLETED) {
            createMaintenanceLog(order);
        }

        return mapToWorkOrderResponse(workOrderRepository.save(order));
    }

    public List<WorkOrderResponse> filterWorkOrders(WorkOrderStatus status, Long unitId, Long workerId) {
        if (status != null && unitId != null) {
            return workOrderRepository.findByStatusAndUnitId(status, unitId)
                    .stream().map(this::mapToWorkOrderResponse).toList();
        } else if (status != null) {
            return workOrderRepository.findByStatus(status)
                    .stream().map(this::mapToWorkOrderResponse).toList();
        } else if (unitId != null) {
            return workOrderRepository.findByUnitId(unitId)
                    .stream().map(this::mapToWorkOrderResponse).toList();
        } else if (workerId != null) {
            return workOrderRepository.findByWorker_Id(workerId)
                    .stream().map(this::mapToWorkOrderResponse).toList();
        }

        return workOrderRepository.findAll()
                .stream().map(this::mapToWorkOrderResponse).toList();
    }

    public List<MaintenanceLogResponse> getMaintenanceLogsByUnit(Long unitId) {
        return maintenanceLogRepository.findByUnitId(unitId)
                .stream()
                .map(this::mapToLogResponse)
                .toList();
    }

    public WorkOrderResponse getWorkOrderById(Long id) {
        WorkOrder order = workOrderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("WorkOrder not found with id: " + id));
        return mapToWorkOrderResponse(order);
    }

    public void deleteWorkOrder(Long id) {
        if (!workOrderRepository.existsById(id)) {
            throw new RuntimeException("WorkOrder not found with id: " + id);
        }
        workOrderRepository.deleteById(id);
    }

    // logika

    private void createMaintenanceLog(WorkOrder order) {
        int duration = order.getTask().getEstimatedDurationHours();
        String workerFullName = order.getWorker().getFirstName() + " " + order.getWorker().getLastName();

        MaintenanceLog log = new MaintenanceLog();
        log.setUnitId(order.getUnitId());
        log.setTaskDescription(order.getTask().getTaskName() +
                " (estimated duration: " + duration + "h)");
        log.setWorkerName(workerFullName);
        log.setCompletedAt(LocalDateTime.now());
        log.setNotes("Completed via work order #" + order.getId());

        maintenanceLogRepository.save(log);
    }

    // validacije

    private void validateStatusTransition(WorkOrderStatus current, WorkOrderStatus next) {
        if (next.ordinal() <= current.ordinal()) {
            throw new IllegalArgumentException(
                    "Invalid status transition from " + current + " to " + next +
                            ". Status can only move forward: PENDING → IN_PROGRESS → COMPLETED"
            );
        }
    }

    public void validateWorkerAvailability(Long workerId, LocalDateTime scheduledFor) {
        List<WorkOrder> existing = workOrderRepository.findByWorker_Id(workerId);
        boolean conflict = existing.stream()
                .anyMatch(wo -> wo.getStatus() != WorkOrderStatus.COMPLETED
                && wo.getScheduledFor().equals(scheduledFor));
        if (conflict) {
            throw new IllegalStateException(
                    "Worker " + workerId + " already has an order scheduled at " + scheduledFor
            );
        }
    }

    public void validateTaskExists(Long taskId) {
        boolean exists = workOrderRepository.existsById(taskId);
        if (!exists) {
            throw new EntityNotFoundException(
                    "Maintenance task with ID " + taskId + " does not exist"
            );
        }
    }


    // mapperi
    private WorkOrderResponse mapToWorkOrderResponse(WorkOrder order) {
        String workerName = order.getWorker().getFirstName() + " " + order.getWorker().getLastName();
        return new WorkOrderResponse(
                order.getId(),
                order.getUnitId(),
                workerName,
                order.getTask().getTaskName(),
                order.getTask().getEstimatedDurationHours(),
                order.getStatus(),
                order.getScheduledFor()
        );
    }

    private MaintenanceLogResponse mapToLogResponse(MaintenanceLog log) {
        return new MaintenanceLogResponse(
                log.getId(),
                log.getUnitId(),
                log.getTaskDescription(),
                log.getWorkerName(),
                log.getCompletedAt(),
                log.getNotes()
        );
    }
}
