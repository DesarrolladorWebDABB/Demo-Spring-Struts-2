package com.blautech.empleados.controller;

import com.blautech.empleados.model.Employee;
import com.blautech.empleados.service.EmployeeService;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@Controller
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;
    //private final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping
    @ResponseBody
    public List<Employee> list() {
        //logger.info("Listando empleados");
        return service.listEmployees();
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody Employee employee) {
        //logger.info("Creando empleado: {}", employee.getNombre());
        Long id = service.createEmployee(employee);
        return ResponseEntity.created(URI.create("/api/employees/" + id)).build();
    }
}
