package com.backend.helpup.adress;

import ch.qos.logback.core.net.server.Client;
import com.backend.helpup.client.ClientEntity;
import com.backend.helpup.employee.EmployeeEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Data
@Entity
@Table(name = "address_table")
public class AddressEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull(message = "Número não pode ser nulo!")
    private int number;

    @NotNull(message = "Rua não pode ser nulo!")
    private String street;

    @NotNull(message = "Bairro não pode ser nulo!")
    private String neighborhood;

    @NotNull(message = "Cidade não pode ser nulo!")
    private String city;

    @NotNull(message = "Estado não pode ser nulo!")
    private String state;

    @NotNull(message = "País não pode ser nulo!")
    private String country = "Brasil";

    private String complement;

    @ManyToMany
    @JoinTable(
            name = "client_address_table",
            joinColumns = @JoinColumn(name = "client_id"),
            inverseJoinColumns = @JoinColumn(name = "address_id")
    )
    private Set<ClientEntity> clienties = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "employee_address_table",
            joinColumns = @JoinColumn(name = "employee_id"),
            inverseJoinColumns = @JoinColumn(name = "address_id")
    )
    private Set<EmployeeEntity> employees = new HashSet<>();
}
