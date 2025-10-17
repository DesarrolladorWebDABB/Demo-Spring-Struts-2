package com.blautech.empleados.dao;

import com.blautech.empleados.model.Employee;
import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {

    private static final Logger log = Logger.getLogger(EmployeeDaoImpl.class);

    private final JdbcTemplate jdbcTemplate;

    public EmployeeDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Long save(Employee employee) {
        final String sql = "INSERT INTO EMPLEADOS (NOMBRE, CORREO, DEPARTAMENTO) VALUES (?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        try {
            log.info("clase EmployeeDaoImpl metodo  save empleado: " + employee.toString());

            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(sql, new String[]{"ID"});
                ps.setString(1, employee.getNombre());
                ps.setString(2, employee.getCorreo());
                ps.setString(3, employee.getDepartamento());
                return ps;
            }, keyHolder);

            Number key = keyHolder.getKey();
            Long generatedId = (key != null) ? key.longValue() : null;

            log.info("Empleado guardado exitosamente con ID: " + generatedId);
            return generatedId;

        } catch (DataAccessException e) {
            log.error("Error al guardar empleado en la base de datos", e);
            throw new RuntimeException("Error al guardar empleado", e);
        }
    }

    @Override
    public List<Employee> findAll() {
        final String sql = "SELECT ID, NOMBRE, CORREO, DEPARTAMENTO FROM EMPLEADOS ORDER BY ID";
        try {
            log.info("Consultando lista de empleados...");
            List<Employee> empleados = jdbcTemplate.query(sql, (rs, rowNum) -> {
                Employee e = new Employee();
                e.setId(rs.getLong("ID"));
                e.setNombre(rs.getString("NOMBRE"));
                e.setCorreo(rs.getString("CORREO"));
                e.setDepartamento(rs.getString("DEPARTAMENTO"));
                return e;
            });

            log.info("Consulta exitosa, empleados encontrados: " + empleados.size());
            return empleados;

        } catch (DataAccessException e) {
            log.error("Error al consultar empleados", e);
            throw new RuntimeException("Error al obtener lista de empleados", e);
        }
    }
}
