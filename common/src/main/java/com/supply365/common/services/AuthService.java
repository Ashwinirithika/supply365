package com.supply365.common.services;

import com.supply365.common.exceptions.InvalidCredentialsException;
import com.supply365.common.models.Employee;
import com.supply365.common.models.Role;
import com.supply365.common.security.JwtUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

@Service
public class AuthService {
    private EmployeeService employeeService;
    private JwtUtility jwtUtility;

    @Autowired
    public AuthService(EmployeeService employeeService,
                       JwtUtility jwtUtility){
        this.employeeService = employeeService;
        this.jwtUtility = jwtUtility;
    }

    /**
     * auth - email:password - nknkrnvjnvtnktngtigtjjktg133e3e11e3d
     * @param auth
     * @return
     */
    public String loginEmployee(String auth){
        String decodedAuth = new String(
                Base64.getDecoder().decode(auth),
                StandardCharsets.UTF_8
        );
        String [] creds = decodedAuth.split(":");
        String email = creds[0];
        String password = creds[1];
        Employee employee = isCredentialsValid(email, password);
        if(employee == null){
            throw new InvalidCredentialsException("Invalid email or password provided.");
        }

        String workEmail = employee.getWorkEmail();
        List<String> roleNames = new ArrayList<>();
        for(Role role : employee.getRoles()){
            roleNames.add(role.getRoleName());
        }
        return jwtUtility.generateJwtToken(workEmail, roleNames);
    }

    public Employee isCredentialsValid(String email, String password){
        // We need call EmployeeService to fetch employee from Employees table by Email
        Employee employee = employeeService.fetchEmployeeByEmail(email);
        if(employee != null && employee.getPassword().equals(password)){
            return employee;
        }
        return null;
    }

}
