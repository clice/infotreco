package com.infotreco.model;

import java.util.Date;

import javax.persistence.Id;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.GeneratedValue;

@Entity
public class Usuario {

	//////////////////// ATRIBUTOS////////////////////
	@Id
	@GeneratedValue
	private Long idUsuario;

	@Column(nullable = false, length = 200)
	private String nomeUsuario;

	@Column(length = 20)
	private String cpfUsuario;

	@Column(length = 20)
	@Temporal(TemporalType.DATE)
	private Date dataNascimentoUsuario;

	@Column(length = 200)
	private String enderecoUsuario;

	@Column(length = 30)
	private String estadoUsuario;

	@Column(length = 15)
	private String telUsuario;

	@Column(length = 30)
	private String cidadeUsuario;

	@Column(length = 30)
	private String bairroUsuario;

	@Column(length = 10)
	private String cepUsuario;

	@Column(length = 10)
	private String sexoUsuario;

	@Column(length = 30)
	private String loginUsuario;

	@Column(length = 20)
	private String senhaUsuario;

	@Column(length = 20)
	private String confirmaSenhaUsuario;

	//////////////////// CONSTRUTOR////////////////////
	public Usuario() {

	}

	//////////////////// METODOS////////////////////
	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getNomeUsuario() {
		return nomeUsuario;
	}

	public void setNomeUsuario(String nomeUsuario) {
		this.nomeUsuario = nomeUsuario;
	}

	public String getCPFUsuario() {
		return cpfUsuario;
	}

	public void setCPFUsuario(String cpfUsuario) {
		this.cpfUsuario = cpfUsuario;
	}

	public Date getDataNascimentoUsuario() {
		return dataNascimentoUsuario;
	}

	public void setDataNascimentoUsuario(Date dataNascimentoUsuario) {
		this.dataNascimentoUsuario = dataNascimentoUsuario;
	}

	public String getEnderecoUsuario() {
		return enderecoUsuario;
	}

	public void setEnderecoUsuario(String enderecoUsuario) {
		this.enderecoUsuario = enderecoUsuario;
	}

	public String getEstadoUsuario() {
		return estadoUsuario;
	}

	public void setEstadoUsuario(String estadoUsuario) {
		this.estadoUsuario = estadoUsuario;
	}

	public String getTelUsuario() {
		return telUsuario;
	}

	public void setTelUsuario(String telUsuario) {
		this.telUsuario = telUsuario;
	}

	public String getCidadeUsuario() {
		return cidadeUsuario;
	}

	public void setCidadeUsuario(String cidadeUsuario) {
		this.cidadeUsuario = cidadeUsuario;
	}

	public String getBairroUsuario() {
		return bairroUsuario;
	}

	public void setBairroUsuario(String bairroUsuario) {
		this.bairroUsuario = bairroUsuario;
	}

	public String getCEPUsuario() {
		return cepUsuario;
	}

	public void setCEPUsuario(String cepUsuario) {
		this.cepUsuario = cepUsuario;
	}

	public String getSexoUsuario() {
		return sexoUsuario;
	}

	public void setSexoUsuario(String sexoUsuario) {
		this.sexoUsuario = sexoUsuario;
	}

	public String getLoginUsuario() {
		return loginUsuario;
	}

	public void setLoginUsuario(String loginUsuario) {
		this.loginUsuario = loginUsuario;
	}

	public String getSenhaUsuario() {
		return senhaUsuario;
	}

	public void setSenhaUsuario(String senhaUsuario) {
		this.senhaUsuario = senhaUsuario;
	}

	public String getConfirmaSenha() {
		return confirmaSenhaUsuario;
	}

	public void setConfirmaSenha(String confirmaSenhaUsuario) {
		this.confirmaSenhaUsuario = confirmaSenhaUsuario;
	}

}