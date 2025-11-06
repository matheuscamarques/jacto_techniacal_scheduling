package br.com.jacto.user_service.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "clients") // Tabela específica para clientes
@DiscriminatorValue("CLIENT")
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true) // Adicionado para corrigir o aviso de equals/hashCode
public class Client extends User {

    // Construtor para criação de perfil assíncrona
    public Client(UUID authServiceId, String fullName, String email) {
        super(authServiceId, fullName, email);
    }
}
