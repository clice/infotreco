package com.infotreco.repository;

import java.util.Date;
import java.util.List;

public interface DAO<Generic> {

	public boolean salvar(Generic generic);
	
	public boolean alterar(Generic generic);
	
	public boolean remover(Generic generic);
	
	public List<Generic> listar();
	
	public List<Generic> selecionar(String campo, Object valor);
	
	public String transformarDataParaString(Date data);
	
	public Date tranformarStringParaHora(String hora);

}
