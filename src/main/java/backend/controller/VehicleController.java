package backend.controller;

import backend.model.Vehicle;
import backend.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired
    private VehicleRepository vehicleRepository;

    // Get all vehicles
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // Get vehicle by ID
    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> getVehicleById(@PathVariable Long id) {
        return vehicleRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Add new vehicle
    @PostMapping
    public Vehicle addVehicle(@RequestBody Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    // Update vehicle
    @PutMapping("/{id}")
    public ResponseEntity<Vehicle> updateVehicle(
            @PathVariable Long id,
            @RequestBody Vehicle updated) {
        return vehicleRepository.findById(id).map(vehicle -> {
            vehicle.setName(updated.getName());
            vehicle.setType(updated.getType());
            vehicle.setLicensePlate(updated.getLicensePlate());
            vehicle.setLocation(updated.getLocation());
            vehicle.setStatus(updated.getStatus());
            vehicle.setBatteryLevel(updated.getBatteryLevel());
            vehicle.setFuelLevel(updated.getFuelLevel());
            vehicle.setSpeed(updated.getSpeed());
            vehicle.setSeats(updated.getSeats());
            vehicle.setIsElectric(updated.getIsElectric());
            return ResponseEntity.ok(vehicleRepository.save(vehicle));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Delete vehicle
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteVehicle(@PathVariable Long id) {
        return vehicleRepository.findById(id).map(vehicle -> {
            vehicleRepository.delete(vehicle);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    // Update status only
    @PatchMapping("/{id}/status")
    public ResponseEntity<Vehicle> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return vehicleRepository.findById(id).map(vehicle -> {
            vehicle.setStatus(Vehicle.VehicleStatus.valueOf(status));
            return ResponseEntity.ok(vehicleRepository.save(vehicle));
        }).orElse(ResponseEntity.notFound().build());
    }
}