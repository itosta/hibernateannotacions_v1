package org.modelo.llaveCompuesta;

import java.io.Serializable;

import javax.persistence.Embeddable;

//Serielizable: Recupera los datos y los convierte en bytes.
@SuppressWarnings("serial")
@Embeddable //Permite integrar la clase en otras clases
public class LlaveCompuesta implements Serializable{
	
	private int id_pk1;
	private int id_pk2;
	
	//CONSTRUCTOR USING FIELDS
	public LlaveCompuesta(int id_pk1, int id_pk2) {
		super();
		this.id_pk1 = id_pk1;
		this.id_pk2 = id_pk2;
	}
	
	
	//GETTERS AND SETTERS
	public int getId_pk1() {
		return id_pk1;
	}

	public void setId_pk1(int id_pk1) {
		this.id_pk1 = id_pk1;
	}

	public int getId_pk2() {
		return id_pk2;
	}

	public void setId_pk2(int id_pk2) {
		this.id_pk2 = id_pk2;
	}
	
	//GETTERS AND SETTERS
	
	
	

	
}
