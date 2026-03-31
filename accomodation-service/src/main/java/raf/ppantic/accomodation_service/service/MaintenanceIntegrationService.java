package raf.ppantic.accomodation_service.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import raf.ppantic.accomodation_service.client.MaintenanceClient;
import raf.ppantic.accomodation_service.dto.maintenance.CreateWorkOrderRequest;
import raf.ppantic.accomodation_service.dto.maintenance.MaintenanceLogResponse;
import raf.ppantic.accomodation_service.dto.maintenance.WorkOrderResponse;

import java.util.Collections;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MaintenanceIntegrationService {
    private final MaintenanceClient maintenanceClient;

    @CircuitBreaker(name = "maintenance-service", fallbackMethod = "createWorkOrderFallback")
    public WorkOrderResponse createWorkOrder(CreateWorkOrderRequest request) {
        return maintenanceClient.createWorkOrder(request);
    }

    @CircuitBreaker(name = "maintenance-service", fallbackMethod = "getWorkOrderFallback")
    @Retry(name = "maintenance-service")
    public WorkOrderResponse getWorkOrderById(Long id) {
        return maintenanceClient.getWorkOrderById(id);
    }

    @CircuitBreaker(name = "maintenance-service", fallbackMethod = "getLogsFallback")
    @Retry(name = "maintenance-service")
    public List<MaintenanceLogResponse> getMaintenanceLogsForUnit(Long unitId) {
        return maintenanceClient.getMaintenanceLogsForUnit(unitId);
    }

    // fallback

    public WorkOrderResponse createWorkOrderFallback(CreateWorkOrderRequest request, Throwable t) {
        log.warn("Maintenance service unavailable when creating work order. Cause: {}", t.getMessage());
        return new WorkOrderResponse(null, request.getUnitId(), null, null, null, "PENDING_OFFLINE", null);
    }

    public WorkOrderResponse getWorkOrderFallback(Long id, Throwable t) {
        log.warn("Maintenance service unavailable when fetching work order {}. Cause: {}", id, t.getMessage());
        return new WorkOrderResponse(id, null, null, null, null, "UNAVAILABLE", null);
    }

    public List<MaintenanceLogResponse> getLogsFallback(Long unitId, Throwable t) {
        log.warn("Maintenance service unavailable when fetching logs for unit {}. Cause: {}", unitId, t.getMessage());
        return Collections.emptyList();
    }
}
