package backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "maintenance")
public class Maintenance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long vehicleId;
    private String vehicleName;
    private String licensePlate;
    private String issueType;
    private String description;
    private String severity;
    private String status;
    private LocalDate scheduledDate;
    private LocalDate completedDate;
    private Double cost;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        if (status == null) status = "PENDING";
        if (severity == null) severity = "MEDIUM";
    }
}