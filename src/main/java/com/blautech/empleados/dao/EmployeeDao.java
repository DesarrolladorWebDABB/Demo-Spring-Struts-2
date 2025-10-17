package com.blautech.empleados.dao;

import com.blautech.empleados.model.Employee;
import java.util.List;

public interface EmployeeDao {
    Long save(Employee employee);
    List<Employee> findAll();
}
