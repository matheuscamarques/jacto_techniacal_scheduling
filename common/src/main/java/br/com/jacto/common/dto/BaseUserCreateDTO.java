package br.com.jacto.common.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BaseUserCreateDTO {
    private String fullName;
    private String email;
    private String phoneNumber;
    private String address;
}
