package com.infotreco.model;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class UsuarioModel extends AbstractTableModel {

	private String[] colunas = { "id", "nomeUsuario", "senhaUsuario" };
	private List<Usuario> usuarios;

	public UsuarioModel(List<Usuario> usuarios) {
		this.usuarios = usuarios;
	}

	@Override
	public int getColumnCount() {
		return colunas.length;
	}

	@Override
	public int getRowCount() {
		return usuarios.size();
	}

	@Override
	public Object getValueAt(int linha, int coluna) {
		Usuario usuario = usuarios.get(linha);

		switch (coluna) {
		case 0:
			return usuario.getIdUsuario();

		case 1:
			return usuario.getNomeUsuario();
		}
		return null;
	}

	public Object getValueAt(int linha) {
		return usuarios.get(linha);
	}

	
	public String getColumnName(int coluna) {
		switch (coluna) {
		case 0:
			return colunas[0];

		case 1:
			return colunas[1];
		}
		return null;
	}

}
