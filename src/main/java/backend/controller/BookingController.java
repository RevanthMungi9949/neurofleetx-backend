package backend.controller;

import backend.model.Booking;
import backend.model.Vehicle;
import backend.repository.BookingRepository;
import backend.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @GetMapping
    public List<Booking> getAll() {
        return bookingRepository.findAll();
    }

    @GetMapping("/customer/{email}")
    public List<Booking> getByCustomer(@PathVariable String email) {
        return bookingRepository.findByCustomerEmail(email);
    }

    @PostMapping
    public ResponseEntity<?> createBooking(
            @RequestBody Booking booking) {
        // Check vehicle availability
        Vehicle vehicle = vehicleRepository
                .findById(booking.getVehicleId())
                .orElse(null);

        if (vehicle == null) {
            return ResponseEntity.badRequest()
                    .body("Vehicle not found!");
        }

        if (vehicle.getStatus() !=
                Vehicle.VehicleStatus.AVAILABLE) {
            return ResponseEntity.badRequest()
                    .body("Vehicle is not available!");
        }

        // Calculate cost (₹500 per day base)
        if (booking.getBookingDate() != null
                && booking.getReturnDate() != null) {
            long days = booking.getReturnDate()
                    .toEpochDay() -
                    booking.getBookingDate().toEpochDay();
            if (days < 1) days = 1;
            double rate = Boolean.TRUE.equals(
                    vehicle.getIsElectric()) ? 800 : 500;
            booking.setTotalCost(days * rate);
        }

        booking.setVehicleName(vehicle.getName());
        booking.setLicensePlate(vehicle.getLicensePlate());
        booking.setVehicleType(vehicle.getType());
        booking.setIsElectric(vehicle.getIsElectric());

        // Update vehicle status to IN_USE
        vehicle.setStatus(Vehicle.VehicleStatus.IN_USE);
        vehicleRepository.save(vehicle);

        return ResponseEntity.ok(
                bookingRepository.save(booking));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Booking> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return bookingRepository.findById(id).map(booking -> {
            booking.setStatus(status);
            // If completed, set vehicle back to available
            if (status.equals("COMPLETED")) {
                vehicleRepository.findById(booking.getVehicleId())
                        .ifPresent(v -> {
                            v.setStatus(Vehicle.VehicleStatus.AVAILABLE);
                            vehicleRepository.save(v);
                        });
            }
            return ResponseEntity.ok(
                    bookingRepository.save(booking));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        bookingRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}