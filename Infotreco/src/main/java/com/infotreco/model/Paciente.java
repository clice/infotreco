package com.infotreco.model;

import java.util.Date;

import javax.persistence.Id;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.GeneratedValue;

@Entity
public class Paciente {

	//////////////////// ATRIBUTOS////////////////////
	@Id
	@GeneratedValue
	private Long idPaciente;

	@Column(nullable = false, length = 200)
	private String nomePaciente;

	@Column(length = 20)
	private String cpfPaciente;

	@Column(length = 20)
	@Temporal(TemporalType.DATE)
	private Date dataNascimentoPaciente;

	@Column(length = 10)
	private String numeroProntuario;

	@Column(length = 200)
	private String enderecoPaciente;

	@Column(length = 30)
	private String estadoPaciente;

	@Column(length = 15)
	private String telPaciente;

	@Column(length = 30)
	private String cidadePaciente;

	@Column(length = 30)
	private String bairroPaciente;

	@Column(length = 10)
	private String cepPaciente;

	@Column(length = 10)
	private String sexoPaciente;

	@Column(length = 30)
	private String emailPaciente;

	@Column(length = 20)
	private String estadoCivilPaciente;

	//////////////////// CONSTRUTOR////////////////////
	public Paciente() {

	}

	//////////////////// METODOS////////////////////
	public Long getIdPaciente() {
		return idPaciente;
	}

	public void setIdPaciente(Long idPaciente) {
		this.idPaciente = idPaciente;
	}

	public String getNomePaciente() {
		return nomePaciente;
	}

	public void setNomePaciente(String nomePaciente) {
		this.nomePaciente = nomePaciente;
	}

	public String getCPFPaciente() {
		return cpfPaciente;
	}

	public void setCPFPaciente(String cpfPaciente) {
		this.cpfPaciente = cpfPaciente;
	}

	public Date getDataNascimentoPaciente() {
		return dataNascimentoPaciente;
	}

	public void setDataNascimentoPaciente(Date dataNascimentoPaciente) {
		this.dataNascimentoPaciente = dataNascimentoPaciente;
	}

	public String getEnderecoPaciente() {
		return enderecoPaciente;
	}

	public void setEnderecoPaciente(String enderecoPaciente) {
		this.enderecoPaciente = enderecoPaciente;
	}

	public String getEstadoPaciente() {
		return estadoPaciente;
	}

	public void setEstadoPaciente(String estadoPaciente) {
		this.estadoPaciente = estadoPaciente;
	}

	public String getTelPaciente() {
		return telPaciente;
	}

	public void setTelPaciente(String telPaciente) {
		this.telPaciente = telPaciente;
	}

	public String getCidadePaciente() {
		return cidadePaciente;
	}

	public void setCidadePaciente(String cidadePaciente) {
		this.cidadePaciente = cidadePaciente;
	}

	public String getBairroPaciente() {
		return bairroPaciente;
	}

	public void setBairroPaciente(String bairroPaciente) {
		this.bairroPaciente = bairroPaciente;
	}

	public String getCEPPaciente() {
		return cepPaciente;
	}

	public void setCEPPaciente(String cepPaciente) {
		this.cepPaciente = cepPaciente;
	}

	public String getSexoPaciente() {
		return sexoPaciente;
	}

	public void setSexoPaciente(String sexoPaciente) {
		this.sexoPaciente = sexoPaciente;
	}

	public String getNumeroProntuarioPaciente() {
		return numeroProntuario;
	}

	public void setNumeroProntuario(String numeroProntuario) {
		this.numeroProntuario = numeroProntuario;
	}

	public String getEmailPaciente() {
		return emailPaciente;
	}

	public void setEmailPaciente(String emailPaciente) {
		this.emailPaciente = emailPaciente;
	}

	public String getEstadoCivilPaciente() {
		return estadoCivilPaciente;
	}

	public void setEstadoCivilPaciente(String estadoCivilPaciente) {
		this.estadoCivilPaciente = estadoCivilPaciente;
	}

}
