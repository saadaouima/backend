package com.gerai.grh_backend.repositories;

import com.gerai.grh_backend.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Custom query method to find employee by email
    Optional<Employee> findByEmail(String email);
}
