package raf.ppantic.maintenance_service.controller;

import io.swagger.v3.oas.annotations.Operation;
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

    @Operation(summary = "Create a new worker")
    @PostMapping
    public ResponseEntity<WorkerResponse> createWorker(@Valid @RequestBody CreateWorkerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(workerService.createWorker(request));
    }

    @Operation(summary = "Get all workers")
    @GetMapping
    public ResponseEntity<List<WorkerResponse>> getAllWorkers(
            @RequestParam(required = false) String specialty) {
        return ResponseEntity.ok(workerService.getAllWorkers(specialty));
    }

    @Operation(summary = "Get a worker by id")
    @GetMapping("/{id}")
    public ResponseEntity<WorkerResponse> getWorkerById(@PathVariable Long id) {
        return ResponseEntity.ok(workerService.getWorkerById(id));
    }

    @Operation(summary = "Delete a worker")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorker(@PathVariable Long id) {
        workerService.deleteWorker(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Create a task")
    @PostMapping("/tasks")
    public ResponseEntity<MaintenanceTaskResponse> createTask(
            @Valid @RequestBody CreateMaintenanceTaskRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(workerService.createTask(request));
    }

    @Operation(summary = "Get all tasks")
    @GetMapping("/tasks")
    public ResponseEntity<List<MaintenanceTaskResponse>> getAllTasks() {
        return ResponseEntity.ok(workerService.getAllTasks());
    }

    @Operation(summary = "Update an existing worker")
    @PutMapping("/{id}")
    public ResponseEntity<WorkerResponse> updateWorker(
            @PathVariable Long id,
            @Valid @RequestBody CreateWorkerRequest request) {
        return ResponseEntity.ok(workerService.updateWorker(id, request));
    }

    @Operation(summary = "Get a task by ID")
    @GetMapping("/tasks/{id}")
    public ResponseEntity<MaintenanceTaskResponse> getTaskById(@PathVariable Long id) {
        return ResponseEntity.ok(workerService.getTaskById(id));
    }

    @Operation(summary = "Update an existing task")
    @PutMapping("/tasks/{id}")
    public ResponseEntity<MaintenanceTaskResponse> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody CreateMaintenanceTaskRequest request) {
        return ResponseEntity.ok(workerService.updateTask(id, request));
    }

    @Operation(summary = "Delete a task by ID")
    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<MaintenanceTaskResponse> deleteTask(@PathVariable Long id) {
        workerService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
