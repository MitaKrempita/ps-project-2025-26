package raf.ppantic.maintenance_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "maintenance_logs")
public class MaintenanceLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long unitId;

    @Column(nullable = false)
    private String taskDescription;

    @Column(nullable = false)
    private String workerName;

    @Column(nullable = false)
    private LocalDateTime completedAt;

    @Column(columnDefinition = "text")
    private String notes;
}
