package com.infotreco.model;

import javax.persistence.Id;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;

@Entity
public class Consulta {

	//////////////////// ATRIBUTOS////////////////////
	@Id
	@GeneratedValue
	private Long idConsulta;

	@Column(length = 10)
	private String dataConsulta;

	@Column(length = 10)
	private String valorConsulta;
	
	@Column(length = 10)
	private String horarioConsulta;
	
	@Column(length = 200)
	private String procedimentoConsulta;
	
	@Column(length = 200)
	private String nomePaciente;
	
	@Column(length = 200)
	private String nomeDentista;
	
	@Column(length = 50)
	private String formaPagamento;
	
	@Column(length = 20)
	private String statusPagamento;
	

	//////////////////// CONSTRUTOR////////////////////
	public Consulta() {

	}

	//////////////////// METODOS////////////////////
	public Long getIdConsulta() {
		return idConsulta;
	}

	public void setIdConsulta(Long idConsulta) {
		this.idConsulta = idConsulta;
	}

	public String getDataConsulta() {
		return dataConsulta;
	}

	public void setDataConsulta(String dataNascimentoPaciente) {
		this.dataConsulta = dataNascimentoPaciente;
	}
	
	public String getValorConsulta() {
		return valorConsulta;
	}

	public void setValorConsulta(String valorConsulta) {
		this.valorConsulta = valorConsulta;
	}

	public String getProcedimentoConsulta() {
		return procedimentoConsulta;
	}

	public void setProcedimentoConsulta(String procedimentoConsulta) {
		this.procedimentoConsulta = procedimentoConsulta;
	}

	public String getHorarioConsulta() {
		return horarioConsulta;
	}

	public void setHorarioConsulta(String horarioConsulta) {
		this.horarioConsulta = horarioConsulta;
	}
	
	public String getNomePaciente() {
		return nomePaciente;
	}
	
	public void setNomePaciente(String nomePaciente) {
		this.nomePaciente = nomePaciente;
	}
	
	public String getNomeDentista() {
		return nomeDentista;
	}
	
	public void setNomeDentista(String nomeDentista) {
		this.nomeDentista = nomeDentista;
	}
	
	public String getFormaPagamento() {
		return formaPagamento;
	}
	
	public void setFormaPagamento(String formaPagamento) {
		this.formaPagamento = formaPagamento;
	}
	
	public String getStatusPagamento () {
		return statusPagamento;
	}
	
	public void setStatusPagamento(String statusPagamento) {
		this.statusPagamento = statusPagamento;
	}
	
}
