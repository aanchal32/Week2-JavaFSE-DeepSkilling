package com.example.springdatajpademo.service;

import com.example.springdatajpademo.dto.EmployeeDTO;

import java.util.List;

public interface EmployeeService {

    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);

    List<EmployeeDTO> getAllEmployees();

    EmployeeDTO getEmployeeById(Integer id);

    EmployeeDTO updateEmployee(Integer id, EmployeeDTO employeeDTO);

    void deleteEmployee(Integer id);

    List<EmployeeDTO> getEmployeesByDepartment(String department);

    List<EmployeeDTO> getEmployeesBySalaryGreaterThan(Double salary);
}
