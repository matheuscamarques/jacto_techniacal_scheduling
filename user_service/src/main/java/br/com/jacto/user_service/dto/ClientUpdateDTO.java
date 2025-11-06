package br.com.jacto.user_service.dto;

import lombok.Data;

@Data
public class ClientUpdateDTO {
    private String fullName;
    private String email;
    private String phoneNumber;
    private String address;
}
