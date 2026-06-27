package com.example.springdatajpademo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class EmployeeNotFoundException extends RuntimeException {

    private final Integer employeeId;

    public EmployeeNotFoundException(Integer employeeId) {
        super("Employee not found with id: " + employeeId);
        this.employeeId = employeeId;
    }

    public EmployeeNotFoundException(String message) {
        super(message);
        this.employeeId = null;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }
}
