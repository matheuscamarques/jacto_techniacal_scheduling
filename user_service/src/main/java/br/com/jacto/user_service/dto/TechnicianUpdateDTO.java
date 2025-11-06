package br.com.jacto.user_service.dto;

import lombok.Data;

@Data
public class TechnicianUpdateDTO {
    private String fullName;
    private String email;
    private String phoneNumber;
    private String address;
    private Double averageVisitTime;
    private Long completedAppointments;
    private Double averageRating;
}
