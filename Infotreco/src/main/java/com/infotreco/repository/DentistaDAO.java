package com.infotreco.repository;

import com.infotreco.model.Dentista;

public class DentistaDAO extends GenericDAO<Dentista> {
	
	public DentistaDAO() {
		super(Dentista.class);
	}
	
	public boolean salvar(Dentista d) {
		if(d.getIdDentista() == null) {
			return super.salvar(d);
		} else {
			return super.alterar(d);
		}
	}

}
