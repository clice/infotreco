package com.infotreco.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Conexao {
	
	public Connection con;
	public Statement stmt;
	public ResultSet rs;
	
	String url = "jdbc:mysql://localhost/infotreco";
	String driver = "com.mysql.jdbc.Driver";
	String user = "root";
	String password = "";
	
	
	
	public void abrirConexao(){
		try {
			Class.forName(driver).newInstance();
			con = DriverManager.getConnection(url, user, password);
			
			stmt = con.createStatement();		
		} catch (Exception e) {
	
		}
	}
}
