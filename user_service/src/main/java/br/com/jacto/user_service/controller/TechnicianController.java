package br.com.jacto.user_service.controller;

import br.com.jacto.user_service.dto.TechnicianCreateDTO;
import br.com.jacto.user_service.dto.TechnicianUpdateDTO;
import br.com.jacto.user_service.model.Technician;
import br.com.jacto.user_service.service.TechnicianService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/technicians")
public class TechnicianController {

    private final TechnicianService technicianService;

    public TechnicianController(TechnicianService technicianService) {
        this.technicianService = technicianService;
    }

    @GetMapping
    public List<Technician> getAllTechnicians() {
        return technicianService.getAllTechnicians();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Technician> getTechnicianById(@PathVariable UUID id) {
        return technicianService.getTechnicianById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')") // Adicionado para restringir o acesso a admins
    public Technician createTechnician(@RequestBody TechnicianCreateDTO technicianDTO) {
        Technician technician = new Technician();
        technician.setFullName(technicianDTO.getFullName());
        technician.setEmail(technicianDTO.getEmail());
        technician.setPhoneNumber(technicianDTO.getPhoneNumber());
        technician.setAddress(technicianDTO.getAddress());
        return technicianService.createTechnician(technician);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')") // Adicionado para restringir o acesso a admins
    public ResponseEntity<Technician> updateTechnician(@PathVariable UUID id, @RequestBody TechnicianUpdateDTO technicianDTO) {
        Technician technician = new Technician();
        technician.setFullName(technicianDTO.getFullName());
        technician.setEmail(technicianDTO.getEmail());
        technician.setPhoneNumber(technicianDTO.getPhoneNumber());
        technician.setAddress(technicianDTO.getAddress());
        technician.setAverageVisitTime(technicianDTO.getAverageVisitTime());
        technician.setCompletedAppointments(technicianDTO.getCompletedAppointments());
        technician.setAverageRating(technicianDTO.getAverageRating());
        return technicianService.updateTechnician(id, technician)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')") // Adicionado para restringir o acesso a admins
    public ResponseEntity<Void> deleteTechnician(@PathVariable UUID id) {
        technicianService.deleteTechnician(id);
        return ResponseEntity.noContent().build();
    }
}
