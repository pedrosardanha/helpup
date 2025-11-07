package com.backend.helpup.adress;

import com.backend.helpup.employee.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AddressRepository extends JpaRepository<EmployeeEntity, UUID> {

}
