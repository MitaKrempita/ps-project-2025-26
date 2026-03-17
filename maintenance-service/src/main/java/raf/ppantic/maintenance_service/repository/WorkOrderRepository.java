package raf.ppantic.maintenance_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import raf.ppantic.maintenance_service.entity.WorkOrder;
import raf.ppantic.maintenance_service.entity.WorkOrderStatus;

import java.util.List;

@Repository
public interface WorkOrderRepository extends JpaRepository<WorkOrder, Long> {
    List<WorkOrder> findByStatus(WorkOrderStatus status);
    List<WorkOrder> findByUnitId(Long unitId);
    List<WorkOrder> findByWorker_Id(Long workerId);
    List<WorkOrder> findByStatusAndUnitId(WorkOrderStatus status, Long unitId);
    boolean existsByTaskId(Long taskId);
}
