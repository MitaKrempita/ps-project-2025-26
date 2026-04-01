package raf.ppantic.maintenance_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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

    @Query("""
        SELECT w.unitId, COUNT(w.id), SUM(w.task.estimatedDurationHours)
        FROM WorkOrder w
        WHERE w.status = :status
        GROUP BY w.unitId
        ORDER BY COUNT(w.id) DESC
    """)
    List<Object[]> findWorkloadSummaryByStatus(@Param("status") WorkOrderStatus status);

    @Query("""
        SELECT w FROM WorkOrder w
        JOIN FETCH w.worker wr
        JOIN FETCH w.task t
        WHERE wr.specialty = :specialty
        AND w.status = :status
    """)
    List<WorkOrder> findByWorkerSpecialtyAndStatus(
            @Param("specialty") String specialty,
            @Param("status") WorkOrderStatus status
    );
}
