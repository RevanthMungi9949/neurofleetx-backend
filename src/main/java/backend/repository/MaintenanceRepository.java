package backend.repository;

import backend.model.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MaintenanceRepository
        extends JpaRepository<Maintenance, Long> {
    List<Maintenance> findByStatus(String status);
    List<Maintenance> findByVehicleId(Long vehicleId);
    List<Maintenance> findBySeverity(String severity);
}