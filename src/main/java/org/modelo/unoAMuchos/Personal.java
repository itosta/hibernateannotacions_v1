package org.modelo.unoAMuchos;

import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

public class Personal {
	
	private int id;
	private String nombre;
	private Departamento id_departamento_fk;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	@ManyToOne
	@JoinColumn(name = "id_departamento_fk")
	public Departamento getId_departamento_fk() {
		return id_departamento_fk;
	}
	public void setId_departamento_fk(Departamento id_departamento_fk) {
		this.id_departamento_fk = id_departamento_fk;
	}
	
	
}
