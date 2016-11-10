package com.infotreco.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.infotreco.model.Usuario;

public class UsuarioDAO extends GenericDAO<Usuario> {

	public UsuarioDAO() {
		super(Usuario.class);
	}

	public static boolean acesso;
	

	public Usuario Acesso(String login, String senha) {
		Usuario user = new Usuario();

		Connection conn = null;
		Statement consulta = null;
		ResultSet tabela = null;

		try {
			Class.forName("com.mysql.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost/infotreco", "root", "");
			consulta = (Statement) conn.createStatement();

			tabela = consulta.executeQuery(
					"SELECT idUsuario, nomeUsuario, loginUsuario, senhaUsuario from usuario WHERE loginUsuario='"
							+ login + "'and senhaUsuario='" + senha + "'");

			if (tabela.next()) {
				user.setIdUsuario(tabela.getLong("idUsuario"));
				user.setNomeUsuario(tabela.getString("nomeUsuario"));
				user.setLoginUsuario(tabela.getString("loginUsuario"));
				user.setSenhaUsuario(tabela.getString("senhaUsuario"));
				
				acesso = true;
			} else {
				acesso = false;
			}

		} catch (ClassNotFoundException | SQLException e) {
			e.getMessage();
		}
		return user;
	}
	
	public boolean salvar(Usuario u) {
		if(u.getIdUsuario() == null) {
			return super.salvar(u);
		} else {
			return super.alterar(u);
		}
	}

}
