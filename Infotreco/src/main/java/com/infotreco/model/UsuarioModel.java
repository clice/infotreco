package com.infotreco.model;

import java.util.List;
import com.infotreco.model.Usuario;
import javax.swing.table.AbstractTableModel;

public class UsuarioModel extends AbstractTableModel {
	
	private String[] colunas = { "Id", "Nome", "Senha" };
	private List<Usuario> usuarios;

	public UsuarioModel(List<Usuario> usuarios) {
		this.usuarios = usuarios;
	}

	@Override
	public int getRowCount() {
		return usuarios.size();
	}

	@Override
	public int getColumnCount() {
		return colunas.length;
	}

	@Override
	public Object getValueAt(int linha, int coluna) {
		Usuario usuario = usuarios.get(linha);

		switch (coluna) {
		case 0:
			return usuario.getIdUsuario();

		case 1:
			return usuario.getNomeUsuario();

		case 2:
			return usuario.getSenhaUsuario();
		}
		return null;
	}

	public Object getValueAt(int row) {
		return usuarios.get(row);
	}

	@Override
	public String getColumnName(int coluna) {
		switch (coluna) {
		case 0:
			return colunas[0];

		case 1:
			return colunas[1];

		case 2:
			return colunas[2];
		}
		return null;
	}

}
