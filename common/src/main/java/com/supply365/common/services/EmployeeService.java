package com.supply365.common.services;

import com.supply365.common.models.Employee;
import com.supply365.common.repos.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    private EmployeeRepo employeeRepo;

    @Autowired
    public EmployeeService(EmployeeRepo employeeRepo){
        this.employeeRepo = employeeRepo;
    }

    /**
     * This function will fetch employee by its work email.
     * if does not exist it will throw null.
     * @param email
     * @return
     */
    public Employee fetchEmployeeByEmail(String email){
        // We need to call employeeRepo
        return employeeRepo.findByWorkEmail(email);
    }

}
