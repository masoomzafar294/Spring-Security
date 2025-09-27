package com.security.Controller;

import com.security.Employee.Employee;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController public class UserauthenticationController {

    private List<Employee> list = new ArrayList<>(List.of(
        new Employee(101, "masoom", 21)
    ));

    @GetMapping("/employee")
    public List<Employee> getEmployee() {
        return list;
    }

    @PostMapping("/add")
    public void add(@RequestBody Employee employee) {
        list.add(employee);
    }

    @GetMapping("/home")
    public String hello() {
        return "hello masoom ";
    }

    @GetMapping("/csrf")
    public CsrfToken Session(HttpServletRequest request) {
        return (CsrfToken) request. getAttribute("_csrf");
    }


}
