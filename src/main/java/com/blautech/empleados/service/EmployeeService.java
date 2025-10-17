package com.blautech.empleados.service;

import com.blautech.empleados.model.Employee;
import java.util.List;

public interface EmployeeService {
    Long createEmployee(Employee employee);
    List<Employee> listEmployees();
}
