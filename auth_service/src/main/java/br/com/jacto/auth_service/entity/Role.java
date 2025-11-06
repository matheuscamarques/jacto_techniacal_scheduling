package br.com.jacto.auth_service.entity;



import jakarta.persistence.*;

import lombok.Data;

import org.hibernate.annotations.GenericGenerator;



import java.util.UUID;



@Entity

@Table(name = "roles")

@Data

public class Role {



    @Id

    @GeneratedValue(generator = "UUID")

    @GenericGenerator(

            name = "UUID",

            strategy = "org.hibernate.id.UUIDGenerator"

    )

    @Column(updatable = false, nullable = false)

    private UUID id;



    @Column(unique = true, nullable = false)

    private String name;

}
