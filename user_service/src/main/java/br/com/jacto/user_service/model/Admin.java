package br.com.jacto.user_service.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "admins") // Tabela específica para administradores
@DiscriminatorValue("ADMIN")
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Admin extends User {

    // Construtor para criação de perfil assíncrona
    public Admin(UUID authServiceId, String fullName, String email) {
        super(authServiceId, fullName, email);
    }
}
