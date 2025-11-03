package org.modelo.unoAUno;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
public class CiudadanoDetalle {
	
	private int id;
	private String rfc;
	private String curp;
	private Ciudadano id_ciudadano_fk;
	
	
	@Id
	@Column(nullable = false)
	@GeneratedValue
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getCurp() {
		return curp;
	}
	public void setCurp(String curp) {
		this.curp = curp;
	}
	
	/*
	 * EAGER: ANSIOSO, PERMITE CARGAR TODAS LA TABLAS RELACIONADA.
	 * 
	 * LAZY: PEREZOSO, CARGA SOLO 1 TABLA A LA VEZ.
	 * */
	
	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "id_ciudadano_fk")
	public Ciudadano getId_cCiudadano_fkCiudadano() {
		return id_ciudadano_fk;
	}
	public void setId_cCiudadano_fkCiudadano(Ciudadano id_ciudadano_fk) {
		this.id_ciudadano_fk = id_ciudadano_fk;
	}
	
	

}
