package org.modelo.llaveCompuesta;

import javax.annotation.Generated;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;


@Entity
public class ClaveInterbancaria {

	private LlaveCompuesta llaveCompuesta;
	
	
	@Id
	@Column(nullable = false)
	@GeneratedValue
	public LlaveCompuesta getLlaveCompuesta() {
		return llaveCompuesta;
	}

	public void setLlaveCompuesta(LlaveCompuesta llaveCompuesta) {
		this.llaveCompuesta = llaveCompuesta;
	}
	
	
	
	
}
