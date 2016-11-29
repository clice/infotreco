package com.infotreco.model;

import java.text.NumberFormat;
import java.util.Date;

import javax.persistence.Id;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.GeneratedValue;

@Entity
public class Consulta {

	//////////////////// ATRIBUTOS////////////////////
	@Id
	@GeneratedValue
	private Long idConsulta;

	@Column(length = 20)
	@Temporal(TemporalType.DATE)
	private Date dataConsulta;	
	
	@Column(length = 10)
	private double valorConsulta;
	
	@Column(length = 20)
	@Temporal(TemporalType.TIME)
	private Date horarioConsulta;
	
	@Column(length = 200)
	private String procedimentoConsulta;
	
	@Column(length = 200)
	private String nomePaciente;
	
	@Column(length = 200)
	private String nomeDentista;
	
	@Column(length = 50)
	private String formaPagamentoConsulta;
	
	@Column(length = 20)
	private boolean statusPagamentoConsulta;
	
	@Column(length = 20)
	private String parcelaPagamentoConsulta;
	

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

	public Date getDataConsulta() {
		return dataConsulta;
	}

	public void setDataConsulta(Date dataNascimentoPaciente) {
		this.dataConsulta = dataNascimentoPaciente;
	}
	
	public double getValorConsulta() {
		return valorConsulta;
	}

	public void setValorConsulta(double valorConsulta) {
		this.valorConsulta = valorConsulta;
	}

	public String getProcedimentoConsulta() {
		return procedimentoConsulta;
	}

	public void setProcedimentoConsulta(String procedimentoConsulta) {
		this.procedimentoConsulta = procedimentoConsulta;
	}

	public Date getHorarioConsulta() {
		return horarioConsulta;
	}

	public void setHorarioConsulta(Date horarioConsulta) {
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

	public String getFormaPagamentoConsulta() {
		return formaPagamentoConsulta;
	}

	public void setFormaPagamentoConsulta(String formaPagamentoConsulta) {
		this.formaPagamentoConsulta = formaPagamentoConsulta;
	}

	public boolean getStatusPagamentoConsulta() {
		return statusPagamentoConsulta;
	}

	public void setStatusPagamentoConsulta(boolean statusPagamentoConsulta) {
		this.statusPagamentoConsulta = statusPagamentoConsulta;
	}

	public String getParcelaPagamentoConsulta() {
		return parcelaPagamentoConsulta;
	}

	public void setParcelaPagamentoConsulta(String parcelaPagamentoConsulta) {
		this.parcelaPagamentoConsulta = parcelaPagamentoConsulta;
	}
	
}
