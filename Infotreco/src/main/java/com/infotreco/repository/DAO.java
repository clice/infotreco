package com.infotreco.repository;

import java.util.List;

public interface DAO<Generic> {

	public boolean salvar(Generic generic);
	
	public List<Generic> listar();

}
