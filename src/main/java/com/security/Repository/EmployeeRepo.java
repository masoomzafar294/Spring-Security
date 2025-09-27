package com.security.Repository;

import com.security.Entity.EmployeesignUp;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<EmployeesignUp, Integer> {
}
