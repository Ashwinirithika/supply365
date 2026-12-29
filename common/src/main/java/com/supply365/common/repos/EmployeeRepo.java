package com.supply365.common.repos;

import com.supply365.common.models.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
public interface EmployeeRepo extends JpaRepository<Employee, UUID> {
    public Employee findByWorkEmail(String email);

}
