package backend.controller;

import backend.model.Maintenance;
import backend.repository.MaintenanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/maintenance")
public class MaintenanceController {

    @Autowired
    private MaintenanceRepository maintenanceRepository;

    @GetMapping
    public List<Maintenance> getAll() {
        return maintenanceRepository.findAll();
    }

    @PostMapping
    public Maintenance create(@RequestBody Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Maintenance> update(
            @PathVariable Long id,
            @RequestBody Maintenance updated) {
        return maintenanceRepository.findById(id).map(m -> {
            m.setIssueType(updated.getIssueType());
            m.setDescription(updated.getDescription());
            m.setSeverity(updated.getSeverity());
            m.setStatus(updated.getStatus());
            m.setScheduledDate(updated.getScheduledDate());
            m.setCompletedDate(updated.getCompletedDate());
            m.setCost(updated.getCost());
            return ResponseEntity.ok(
                    maintenanceRepository.save(m));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        maintenanceRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Maintenance> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return maintenanceRepository.findById(id).map(m -> {
            m.setStatus(status);
            return ResponseEntity.ok(
                    maintenanceRepository.save(m));
        }).orElse(ResponseEntity.notFound().build());
    }
}