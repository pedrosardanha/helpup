package com.backend.helpup.client;

import com.backend.helpup.adress.AddressEntity;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.br.CPF;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Data
@Entity
@Table(name="client_table")
public class ClientEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull(message = "Nome não pode ser nulo!")
    private String name;

    @NotNull(message = "Email não pode ser nulo!")
    @Email(message = "Informe um email válido!")
    private String email;

    @CPF(message = "Informe um CPF válido")
    private String cpf;

    private String phoneNumber;

    @NotNull(message = "Senha não pode ser nula!")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    @ManyToMany(mappedBy = "clienties")
    private Set<AddressEntity> addressies = new HashSet<>();
}
