package com.infotreco.model;

import java.util.Date;

import javax.persistence.Id;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.GeneratedValue;

@Entity
public class Dentista {

	//////////////////// ATRIBUTOS////////////////////
	@Id
	@GeneratedValue
	private Long idDentista;

	@Column(nullable = false, length = 200)
	private String nomeDentista;

	@Column(length = 20)
	private String cpfDentista;

	@Column(length = 20)
	@Temporal(TemporalType.DATE)
	private Date dataNascimentoDentista;

	@Column(length = 200)
	private String enderecoDentista;

	@Column(length = 50)
	private String estadoDentista;

	@Column(length = 15)
	private String telDentista;

	@Column(length = 50)
	private String cidadeDentista;

	@Column(length = 50)
	private String bairroDentista;

	@Column(length = 10)
	private String cepDentista;

	@Column(length = 20)
	private String sexoDentista;

	@Column(length = 50)
	private String emailDentista;

	@Column(length = 30)
	private String estadoCivilDentista;

	@Column(length = 100)
	private String categoriaDentista;

	@Column(length = 30)
	private String estadoCRODentista;

	@Column(length = 30)
	private String croDentista;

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

	public String getCPFDentista() {
		return cpfDentista;
	}

	public void setCPFDentista(String cpfDentista) {
		this.cpfDentista = cpfDentista;
	}

	public Date getDataNascimentoDentista() {
		return dataNascimentoDentista;
	}

	public void setDataNascimentoDentista(Date dataNascimentoDentista) {
		this.dataNascimentoDentista = dataNascimentoDentista;
	}

	public String getEnderecoDentista() {
		return enderecoDentista;
	}

	public void setEnderecoDentista(String enderecoDentista) {
		this.enderecoDentista = enderecoDentista;
	}

	public String getEstadoDentista() {
		return estadoDentista;
	}

	public void setEstadoDentista(String estadoDentista) {
		this.estadoDentista = estadoDentista;
	}

	public String getTelDentista() {
		return telDentista;
	}

	public void setTelDentista(String telDentista) {
		this.telDentista = telDentista;
	}

	public String getCidadeDentista() {
		return cidadeDentista;
	}

	public void setCidadeDentista(String cidadeDentista) {
		this.cidadeDentista = cidadeDentista;
	}

	public String getBairroDentista() {
		return bairroDentista;
	}

	public void setBairroDentista(String bairroDentista) {
		this.bairroDentista = bairroDentista;
	}

	public String getCEPDentista() {
		return cepDentista;
	}
	
	public void setCEPDentista(String cepDentista) {
		this.cepDentista = cepDentista;
	}
	
	public String getSexoDentista() {
		return sexoDentista;
	}
	
	public void setSexoDentista(String sexoDentista) {
		this.sexoDentista = sexoDentista;
	}
	
	public String getEmailDentista() {
		return emailDentista;
	}
	
	public void setEmailDentista(String emailDentista) {
		this.emailDentista = emailDentista;
	}
	
	public String getEstadoCivilDentista() {
		return estadoCivilDentista;
	}
	
	public void setEstadoCivilDentista(String estadoCivilDentista) {
		this.estadoCivilDentista = estadoCivilDentista;
	}
	
	public String getCategoriaDentista() {
		return categoriaDentista;
	}
	
	public void setCategoriaDentista(String categoriaDentista) {
		this.categoriaDentista = categoriaDentista;
	}
	
	public String getEstadoCRODentista() {
		return estadoCRODentista;
	}
	
	public void setEstadoCRODentista(String estadoCRODentista) {
		this.estadoCRODentista = estadoCRODentista;
	}
	
	public String getCRODentista() {
		return croDentista;
	}
	
	public void setCRODentista(String croDentista) {
		this.croDentista = croDentista;
	}

}