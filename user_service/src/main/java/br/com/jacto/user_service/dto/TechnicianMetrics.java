package br.com.jacto.user_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.Embeddable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class TechnicianMetrics {
    private Double averageVisitTime;
    private Long completedAppointments;
    private Double averageRating;
}
