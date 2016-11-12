package com.infotreco.model;

import javax.persistence.Id;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;

@Entity
public class Dentista {

	//////////////////// ATRIBUTOS////////////////////
	@Id
	@GeneratedValue
	private Long idDentista;

	@Column(nullable = false, length = 200)
	private String nomeDentista;

	//////////////////// CONSTRUTOR////////////////////
	public Dentista() {

	}

	//////////////////// METODOS////////////////////

	public Long getIdDentista() {
		return idDentista;
	}

	public void setIdDentista(Long idDentista) {
		this.idDentista = idDentista;
	}

	public String getNomeDentista() {
		return nomeDentista;
	}

	public void setNomeDentista(String nomeDentista) {
		this.nomeDentista = nomeDentista;
	}

}
