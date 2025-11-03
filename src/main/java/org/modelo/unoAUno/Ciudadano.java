package org.modelo.unoAUno;

import javax.annotation.Generated;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

/*
 * EJEMPLO: CARDINALIDAD UNO A UNO
 * 
 * CIUDADANO ________________ 	CIUDADANODETALLE
 * ID		NUMBER				ID
 * NOMBRE	VARCHAR2			REFC
 * APEPAT	VARCHAR2			CURP
 * APEMAT	VARCHAR2			ID_CIUDADANO_FK
 * 
 * */

@Entity
public class Ciudadano {
	
	private int id;
	private String nombre;
	private String apepat;
	private String apemat;
	
	
	@Id
	@Column(nullable = false)
	@GeneratedValue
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
	public String getApepat() {
		return apepat;
	}
	public void setApepat(String apepat) {
		this.apepat = apepat;
	}
	public String getApemat() {
		return apemat;
	}
	public void setApemat(String apemat) {
		this.apemat = apemat;
	}
	
	

}
