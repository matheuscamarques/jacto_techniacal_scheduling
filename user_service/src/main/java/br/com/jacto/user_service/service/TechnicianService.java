package br.com.jacto.user_service.service;

import br.com.jacto.user_service.dto.TechnicianCreateDTO;
import br.com.jacto.user_service.model.Technician;
import br.com.jacto.user_service.repository.TechnicianRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TechnicianService {
    private final TechnicianRepository technicianRepository;

    public TechnicianService(TechnicianRepository technicianRepository) {
        this.technicianRepository = technicianRepository;
    }

    public List<Technician> getAllTechnicians() {
        return technicianRepository.findAll();
    }

    public Optional<Technician> getTechnicianById(UUID id) {
        return technicianRepository.findById(id);
    }

    public Technician createTechnician(TechnicianCreateDTO technicianCreateDTO, UUID authServiceId) {
        Technician technician = new Technician(authServiceId, technicianCreateDTO);
        return createTechnician(technician);
    }

    public Technician createTechnician(Technician technician) {
        return technicianRepository.save(technician);
    }

    public Optional<Technician> updateTechnician(UUID id, Technician technicianDetails) {
        return technicianRepository.findById(id).map(technician -> {
            technician.setFullName(technicianDetails.getFullName());
            technician.setEmail(technicianDetails.getEmail());
            technician.setPhoneNumber(technicianDetails.getPhoneNumber());
            technician.setAddress(technicianDetails.getAddress());
            technician.setAverageVisitTime(technicianDetails.getAverageVisitTime());
            technician.setCompletedAppointments(technicianDetails.getCompletedAppointments());
            technician.setAverageRating(technicianDetails.getAverageRating());
            return technicianRepository.save(technician);
        });
    }

    public void deleteTechnician(UUID id) {
        technicianRepository.deleteById(id);
    }
}
