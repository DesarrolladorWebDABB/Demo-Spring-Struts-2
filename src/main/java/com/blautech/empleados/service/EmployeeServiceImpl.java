package com.blautech.empleados.service;

import com.blautech.empleados.dao.EmployeeDao;
import com.blautech.empleados.dao.EmployeeDaoImpl;
import com.blautech.empleados.exception.BusinessException;
import com.blautech.empleados.model.Employee;
import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeDao employeeDao;
    private static final Logger log = Logger.getLogger(EmployeeServiceImpl.class);
    public EmployeeServiceImpl(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    @Override
    @Transactional
    public Long createEmployee(Employee employee) {
        try {
            log.info("Intentando crear empleado: "+ employee.getNombre());
            Long id = employeeDao.save(employee);
            log.info("Empleado creado con ID: "+ id);
            return id;
        } catch (DataAccessException e) {
            log.error("Error de base de datos al crear empleado: "+ employee.getNombre(), e);
            throw new BusinessException("Error al guardar el empleado en la base de datos ", e);
        } catch (Exception e) {
            log.error("Error inesperado al crear empleado: "+ employee.getNombre(), e);
            throw new BusinessException("Error inesperado al registrar el empleado", e);
        }
    }

    @Override
    public List<Employee> listEmployees() {
        try {
            log.info("Consultando lista de empleados...");
            List<Employee> empleados = employeeDao.findAll();
            log.info("Se encontraron  empleados."+ empleados.size());
            return empleados;
        } catch (DataAccessException e) {
            log.error("Error de base de datos al consultar empleados", e);
            throw new BusinessException("Error al consultar la lista de empleados", e);
        } catch (Exception e) {
            log.error("Error inesperado al listar empleados", e);
            throw new BusinessException("Error inesperado al listar los empleados", e);
        }
    }
}
