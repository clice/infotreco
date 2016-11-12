package com.infotreco.repository;

import com.infotreco.model.Consulta;

public class ConsultaDAO extends GenericDAO<Consulta> {
	
	public ConsultaDAO() {
		super(Consulta.class);
	}
	
	public boolean salvar(Consulta c) {
		if(c.getIdConsulta() == null) {
			return super.salvar(c);
		} else {
			return super.alterar(c);
		}
	}

}
