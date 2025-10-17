package com.blautech.empleados.web.action;

import com.blautech.empleados.exception.BusinessException;
import com.blautech.empleados.model.Employee;
import com.blautech.empleados.service.EmployeeService;
import com.opensymphony.xwork2.ActionSupport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.apache.log4j.Logger;

import java.util.List;

@Component("employeeAction")
public class EmployeeAction extends ActionSupport {

    private static final long serialVersionUID = 1L;
    private static final Logger log = Logger.getLogger(EmployeeAction.class);

    @Autowired
    private EmployeeService employeeService;

    private String nombre;
    private String correo;
    private String departamento;

    private List<Employee> employees;

    public String index() {
        log.info("Accediendo a la página principal de empleados.");
        return SUCCESS;
    }

    public String showRegister() {
        log.info("Mostrando formulario de registro de empleado.");
        return SUCCESS;
    }

    public String register() {
        log.info("Iniciando registro de nuevo empleado.");

        // ✅ Validaciones básicas
        if (nombre == null || nombre.trim().length() < 2) {
            addFieldError("nombre", "Nombre inválido");
            log.warn("Validación fallida: nombre inválido -> " + nombre);
            return INPUT;
        }

        if (correo == null || !correo.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            addFieldError("correo", "Correo inválido");
            log.warn("Validación fallida: correo inválido -> " + correo);
            return INPUT;
        }

        if (departamento == null || departamento.trim().length() < 2) {
            addFieldError("departamento", "Departamento inválido");
            log.warn("Validación fallida: departamento inválido -> " + departamento);
            return INPUT;
        }

        try {
            // ✅ Crear empleado
            Employee emp = new Employee();
            emp.setNombre(nombre);
            emp.setCorreo(correo);
            emp.setDepartamento(departamento);

            Long id = employeeService.createEmployee(emp);
            log.info("Empleado creado exitosamente con ID: " + id);

            addActionMessage("Empleado registrado correctamente.");
            employees = employeeService.listEmployees();
            return SUCCESS;

        } catch (BusinessException e) {
            log.error("Error de negocio al registrar empleado: " + e.getMessage(), e);
            addActionError("Ocurrió un error al registrar el empleado: " + e.getMessage());
            return ERROR;

        } catch (Exception e) {
            log.error("Error inesperado al registrar empleado.", e);
            addActionError("Error inesperado al registrar el empleado. Por favor intente nuevamente.");
            return ERROR;
        }
    }

    public String list() {
        log.info("Listando empleados registrados.");
        try {
            employees = employeeService.listEmployees();
            log.info("Se encontraron " + employees.size() + " empleados.");
            return SUCCESS;
        } catch (BusinessException e) {
            log.error("Error de negocio al listar empleados: " + e.getMessage(), e);
            addActionError("Ocurrió un error al listar empleados: " + e.getMessage());
            return ERROR;
        } catch (Exception e) {
            log.error("Error inesperado al listar empleados.", e);
            addActionError("Error inesperado al listar los empleados. Intente nuevamente.");
            return ERROR;
        }
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    public List<Employee> getEmployees() { return employees; }
}
