package br.com.jacto.user_service.model;

import br.com.jacto.user_service.dto.TechnicianCreateDTO;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "technicians") // Tabela específica para técnicos
@DiscriminatorValue("TECHNICIAN")
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true) // Adicionado para corrigir o aviso de equals/hashCode
public class Technician extends User {

    @Column(nullable = false)
    private Double averageVisitTime = 0.0;

    @Column(nullable = false)
    private Long completedAppointments = 0L;

    @Column(nullable = false)
    private Double averageRating = 0.0;

    // Construtor para criação de perfil assíncrona
    public Technician(UUID authServiceId, String fullName, String email) {
        super(authServiceId, fullName, email);
    }

    // Construtor completo para técnicos
    public Technician(UUID authServiceId, String fullName, String email, Double averageVisitTime, Long completedAppointments, Double averageRating) {
        super(authServiceId, fullName, email);
        this.averageVisitTime = averageVisitTime;
        this.completedAppointments = completedAppointments;
        this.averageRating = averageRating;
    }

    public Technician(UUID authServiceId, TechnicianCreateDTO dto) {
        super(authServiceId, dto.getFullName(), dto.getEmail());
        this.setPhoneNumber(dto.getPhoneNumber());
        this.setAddress(dto.getAddress());
    }
}
