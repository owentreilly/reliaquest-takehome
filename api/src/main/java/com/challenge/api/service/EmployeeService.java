package main.java.com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class EmployeeService {

    private final List<Employee> mockDatabase = new ArrayList<>();

    public List<Employee> getAllEmployees() {
        return mockDatabase;
    }

    public Employee getEmployeeById(UUID uuid) {
        return mockDatabase.stream()
                .filter(employee -> employee.getUuid().equals(uuid))
                .findFirst()
                .orElse(null);
    }
    public Employee createEmployee(EmployeeImpl newEmployee) {
        // Assign a new UUID and set the contract hire date if they do not exist
        if (newEmployee.getUuid() == null) {
            newEmployee.setUuid(UUID.randomUUID());
        }  
        if (newEmployee.getContractHireDate() == null) {
            newEmployee.setContractHireDate(Instant.now());
        }
        mockDatabase.add(newEmployee);
        return newEmployee;
    }
}
