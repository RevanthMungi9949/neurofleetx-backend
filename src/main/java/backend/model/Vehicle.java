package backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false, unique = true)
    private String licensePlate;

    private String location;

    @Enumerated(EnumType.STRING)
    private VehicleStatus status;

    private Double batteryLevel;
    private Double fuelLevel;
    private Double speed;
    private Integer seats;
    private Boolean isElectric;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        if (status == null) status = VehicleStatus.AVAILABLE;
        if (batteryLevel == null) batteryLevel = 100.0;
        if (fuelLevel == null) fuelLevel = 100.0;
        if (speed == null) speed = 0.0;
    }

    public enum VehicleStatus {
        AVAILABLE, IN_USE, NEEDS_SERVICE, MAINTENANCE
    }
}
