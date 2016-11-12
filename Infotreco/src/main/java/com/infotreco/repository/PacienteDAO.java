package com.infotreco.repository;

import com.infotreco.model.Paciente;

public class PacienteDAO extends GenericDAO<Paciente> {

	public PacienteDAO() {
		super(Paciente.class);
	}
	
	public boolean salvar(Paciente p) {
		if(p.getIdPaciente() == null) {
			return super.salvar(p);
		} else {
			return super.alterar(p);
		}
	}

}
