package br.com.jacto.auth_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequestDto {
    private String username;
    private String password;
    private String email;

    @NotBlank(message = "User type cannot be blank")
    @Pattern(regexp = "TECHNICIAN|ADMIN|CLIENT", message = "User type must be 'TECHNICIAN', 'ADMIN', or 'CLIENT'")
    @Schema(description = "Type of user, accepted values are 'TECHNICIAN', 'ADMIN', or 'CLIENT'.", example = "TECHNICIAN")
    private String userType;
}
