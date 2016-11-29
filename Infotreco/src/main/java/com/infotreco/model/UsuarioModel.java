package com.infotreco.model;

import java.util.List;
import com.infotreco.model.Usuario;
import com.infotreco.repository.UsuarioDAO;

import javax.swing.table.AbstractTableModel;

public class UsuarioModel extends AbstractTableModel {
	
	public String[] colunas = { "Código", "Nome", "Telefone", "Endereço", "Data de Nascimento", "CPF" };
	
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
		
		UsuarioDAO usuarioDAO = new UsuarioDAO();

		switch (coluna) {
		case 0:
			return usuario.getIdUsuario();

		case 1:
			return usuario.getNomeUsuario();

		case 2:
			return usuario.getTelUsuario();
			
		case 3:
			return usuario.getEnderecoUsuario();
			
		case 4:
			return usuarioDAO.transformarDataParaString(usuario.getDataNascimentoUsuario());
			
		case 5:
			return usuario.getCPFUsuario();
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
			
		case 3:
			return colunas[3];
			
		case 4:
			return colunas[4];
			
		case 5:
			return colunas[5];
		}
		return null;
	}

}
