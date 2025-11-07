package com.backend.helpup.employee;

import com.backend.helpup.adress.AddressEntity;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.br.CNPJ;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Data
@Entity
@Table(name = "employee_table")
public class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull(message = "Nome não pode ser nulo!")
    private String name;

    @NotNull(message = "Email não pode ser nulo!")
    @Email(message = "Informe um email válido!")
    private String email;

    @NotNull(message = "Email não pode ser nulo!")
    @CNPJ(message = "Informe um CNPJ válido")
    private String cnpj;

    private String phoneNumber;

    @NotNull(message = "Senha não pode ser nula!")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    @ManyToMany(mappedBy = "employees")
    private Set<AddressEntity> addressies = new HashSet<>();
}
