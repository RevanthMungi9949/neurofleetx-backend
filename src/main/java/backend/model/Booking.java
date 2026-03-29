package backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String customerEmail;
    private Long vehicleId;
    private String vehicleName;
    private String licensePlate;
    private String pickupLocation;
    private String dropLocation;
    private LocalDate bookingDate;
    private LocalDate returnDate;
    private Double totalCost;
    private String status;
    private String vehicleType;
    private Boolean isElectric;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        if (status == null) status = "PENDING";
    }
}