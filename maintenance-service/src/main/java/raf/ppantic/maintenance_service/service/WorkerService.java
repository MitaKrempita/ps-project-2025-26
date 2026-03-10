package raf.ppantic.maintenance_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import raf.ppantic.maintenance_service.dto.request.CreateMaintenanceTaskRequest;
import raf.ppantic.maintenance_service.dto.request.CreateWorkerRequest;
import raf.ppantic.maintenance_service.dto.response.MaintenanceTaskResponse;
import raf.ppantic.maintenance_service.dto.response.WorkerResponse;
import raf.ppantic.maintenance_service.entity.MaintenanceTask;
import raf.ppantic.maintenance_service.entity.Worker;
import raf.ppantic.maintenance_service.repository.MaintenanceTaskRepository;
import raf.ppantic.maintenance_service.repository.WorkerRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkerService {
    private final WorkerRepository workerRepository;
    private final MaintenanceTaskRepository taskRepository;

    // worker metode
    public WorkerResponse createWorker(CreateWorkerRequest request) {
        Worker worker = new Worker();
        worker.setFirstName(request.getFirstName());
        worker.setLastName(request.getLastName());
        worker.setSpecialty(request.getSpecialty());
        return mapToWorkerResponse(workerRepository.save(worker));
    }

    public List<WorkerResponse> getAllWorkers(String specialty) {
        if (specialty != null) {
            return workerRepository.findBySpecialty(specialty)
                    .stream()
                    .map(this::mapToWorkerResponse)
                    .toList();
        }
        return workerRepository.findAll()
                .stream()
                .map(this::mapToWorkerResponse)
                .toList();
    }

    public WorkerResponse getWorkerById(Long id) {
        Worker worker = workerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Worker not found with id: " + id));
        return mapToWorkerResponse(worker);
    }

    public void deleteWorker(Long id) {
        if (!workerRepository.existsById(id)) {
            throw new RuntimeException("Worker not found with id: " + id);
        }
        workerRepository.deleteById(id);
    }

    // task metode

    public MaintenanceTaskResponse createTask(CreateMaintenanceTaskRequest request) {
        MaintenanceTask task = new MaintenanceTask();
        task.setTaskName(request.getTaskName());
        task.setEstimatedDurationHours(request.getEstimatedDurationHours());
        return mapToTaskResponse(taskRepository.save(task));
    }

    public List<MaintenanceTaskResponse> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(this::mapToTaskResponse)
                .toList();
    }

    // mapperi
    private WorkerResponse mapToWorkerResponse(Worker worker) {
        return new WorkerResponse(worker.getId(), worker.getFirstName(), worker.getLastName(), worker.getSpecialty());
    }

    private MaintenanceTaskResponse mapToTaskResponse(MaintenanceTask task) {
        return new MaintenanceTaskResponse(task.getId(), task.getTaskName(), task.getEstimatedDurationHours());
    }
}
