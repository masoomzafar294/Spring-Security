package com.security.Controller;

import com.security.Entity.EmployeesignUp;
import com.security.Repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeController {
    @Autowired
    private EmployeeRepo employeeRepo;

    @PostMapping("/signup")
    public String add(@RequestBody EmployeesignUp employeesignUp) {
        employeeRepo.save(employeesignUp);
        return "Employee Registerd";
    }

    @GetMapping("/user")
    public List<EmployeesignUp> getalluser() {
        return employeeRepo.findAll();
    }
}
