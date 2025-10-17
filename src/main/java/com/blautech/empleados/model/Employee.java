package com.blautech.empleados.model;

import java.io.Serializable;


import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

	private Long id;

    @NotNull @Size(min=2, max=100)
    private String nombre;

    @NotNull  @Size(max=100)
    private String correo;

    @NotNull @Size(min=2, max=50)
    private String departamento;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
    
	@Override
	public String toString() {
		return "Employee [id=" + id + ", nombre=" + nombre + ", correo=" + correo + ", departamento=" + departamento
				+ "]";
	}
    
    
}
