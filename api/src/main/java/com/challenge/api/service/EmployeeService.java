package com.challenge.api.service;

import com.challenge.api.model.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmployeeService {

    private final List<Employee> employeeDatabase = new ArrayList<>();

    public EmployeeService() {
        employeeDatabase.add(new EmployeeImpl(
                UUID.randomUUID(),
                "Miguel",
                "Castiblanco",
                85000,
                24,
                "Associate Soft Engineer",
                "mac.melendez2001@gmail.com",
                Instant.parse("2026-11-05T00:00:00Z"),
                null));
        employeeDatabase.add(new EmployeeImpl(
                UUID.randomUUID(),
                "John",
                "Doe",
                75000,
                32,
                "Software Engineer",
                "john.doe@company.com",
                Instant.parse("2021-03-15T00:00:00Z"),
                null));
        employeeDatabase.add(new EmployeeImpl(
                UUID.randomUUID(),
                "Sarah",
                "Mitchell",
                92000,
                28,
                "Product Manager",
                "sarah.mitchell@company.com",
                Instant.parse("2020-07-01T00:00:00Z"),
                null));

        employeeDatabase.add(new EmployeeImpl(
                UUID.randomUUID(),
                "Carlos",
                "Rivera",
                65000,
                45,
                "QA Engineer",
                "carlos.rivera@company.com",
                Instant.parse("2019-11-20T00:00:00Z"),
                Instant.parse("2023-06-30T00:00:00Z")));
    }

    public List<Employee> getAllEmployees() {
        return employeeDatabase;
    }

    public Employee getEmployeeByUuid(UUID id) {
        for (Employee employee : employeeDatabase) {
            if (employee.getUuid().equals(id)) return employee;
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }

    public Employee createEmployee(CreateEmployeeRequest request) {
        Employee newEmployee = new EmployeeImpl(
                UUID.randomUUID(), // generate a new UUID automatically
                request.getFirstName(),
                request.getLastName(),
                request.getSalary(),
                request.getAge(),
                request.getJobTitle(),
                request.getEmail(),
                request.getContractHireDate(),
                request.getContractTerminationDate());
        employeeDatabase.add(newEmployee);
        return newEmployee;
    }
}
