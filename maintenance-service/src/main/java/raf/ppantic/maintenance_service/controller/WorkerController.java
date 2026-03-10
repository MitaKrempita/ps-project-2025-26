package raf.ppantic.maintenance_service.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import raf.ppantic.maintenance_service.dto.request.CreateMaintenanceTaskRequest;
import raf.ppantic.maintenance_service.dto.request.CreateWorkerRequest;
import raf.ppantic.maintenance_service.dto.response.MaintenanceTaskResponse;
import raf.ppantic.maintenance_service.dto.response.WorkerResponse;
import raf.ppantic.maintenance_service.service.WorkerService;

import java.util.List;

@RestController
@RequestMapping("/workers")
@RequiredArgsConstructor
public class WorkerController {

    private final WorkerService workerService;

    @PostMapping
    public ResponseEntity<WorkerResponse> createWorker(@Valid @RequestBody CreateWorkerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(workerService.createWorker(request));
    }

    @GetMapping
    public ResponseEntity<List<WorkerResponse>> getAllWorkers(
            @RequestParam(required = false) String specialty) {
        return ResponseEntity.ok(workerService.getAllWorkers(specialty));
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkerResponse> getWorkerById(@PathVariable Long id) {
        return ResponseEntity.ok(workerService.getWorkerById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorker(@PathVariable Long id) {
        workerService.deleteWorker(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/tasks")
    public ResponseEntity<MaintenanceTaskResponse> createTask(
            @Valid @RequestBody CreateMaintenanceTaskRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(workerService.createTask(request));
    }

    @GetMapping("/tasks")
    public ResponseEntity<List<MaintenanceTaskResponse>> getAllTasks() {
        return ResponseEntity.ok(workerService.getAllTasks());
    }
}
