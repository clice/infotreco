package com.infotreco.view;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.hibernate.Hibernate;

import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.awt.event.ActionEvent;

import com.infotreco.model.Usuario;
import com.infotreco.repository.UsuarioDAO;

import com.infotreco.view.Login;
import com.infotreco.view.Principal;

import java.awt.Toolkit;
import javax.swing.ImageIcon;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Login extends JFrame {

	UsuarioDAO LoginUsuario = new UsuarioDAO();

	private JPanel contentPane;
	private JTextField tfLoginUsuario;
	private JPasswordField pwSenhaUsuario;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login frame = new Login();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 * 
	 * @throws SQLException
	 */
	/*
	 * @SuppressWarnings("deprecation") public void acessarSistema() { try {
	 * Conexao conexao = new Conexao(); conexao.abrirConexao(); conexao.stmt =
	 * conexao.con.createStatement();
	 * 
	 * conexao.rs.first(); if
	 * (tfLoginUsuario.getText().equals(conexao.rs.getString("nomeUsuario")) &&
	 * pwSenhaUsuario.getText().equals(conexao.rs.getString("senhaUsuario"))) {
	 * JOptionPane.showMessageDialog(null, "Acesso permitido!"); } else {
	 * JOptionPane.showMessageDialog(null, "Acesso negado!"); }
	 * }catch(SQLException e) {
	 * 
	 * } /* UsuarioDAO usuarioDAO = new UsuarioDAO(); (tfLoginUsuario.getText(),
	 * pwSenhaUsuario.getText());
	 */

	public Login() {
		setIconImage(
				Toolkit.getDefaultToolkit().getImage("D:\\Java\\New\\Infotreco\\Infotreco\\src\\imgs\\login50.png"));

		setTitle("Login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 350, 414);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		JPanel panel = new JPanel();
		panel.setLayout(null);
		panel.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.add(panel, BorderLayout.CENTER);

		JLabel lbLogin = new JLabel("Login");
		lbLogin.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lbLogin.setBounds(136, 113, 46, 21);
		panel.add(lbLogin);

		JLabel lbSenha = new JLabel("Senha");
		lbSenha.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lbSenha.setBounds(136, 197, 46, 14);
		panel.add(lbSenha);

		tfLoginUsuario = new JTextField();
		tfLoginUsuario.setBounds(29, 147, 260, 29);
		panel.add(tfLoginUsuario);
		tfLoginUsuario.setColumns(10);

		pwSenhaUsuario = new JPasswordField();
		pwSenhaUsuario.setBounds(29, 222, 260, 29);
		panel.add(pwSenhaUsuario);

		JButton btnEntrar = new JButton("Entrar");
		btnEntrar.setIcon(new ImageIcon("D:\\Java\\New\\Infotreco\\Infotreco\\src\\imgs\\Entrar.png"));
		btnEntrar.addActionListener(new ActionListener() {


			public void actionPerformed(ActionEvent arg0) {
				UsuarioDAO usuarioDAO = new UsuarioDAO();
				Usuario usuario = new Usuario();
				usuario = usuarioDAO.Acesso(tfLoginUsuario.getText(), pwSenhaUsuario.getText());

				/**
				 * Para chamar uma variavel estatica não precisa instanciar a
				 * classe, enfim se o acesso == true então estamos logados Caso
				 * Contrário algo está incorreto
				 */
				if (UsuarioDAO.acesso) {
					JOptionPane.showMessageDialog(null, "Usuario Logado: " + usuario.getNomeUsuario());
					// Chama uma tela
					Principal p = new Principal();
					p.setVisible(true);
					dispose();

				} else {
					JOptionPane.showMessageDialog(null, "Login ou Senha Incorretos");
				}

				/*
				 * Acesso a = new Acesso(); a.Acesso(tfLoginUsuario.getText(),
				 * pwSenhaUsuario.getText()); if(a.acesso == true){ Principal p
				 * = new Principal(); p.show(); p.setExtendedState(new
				 * Principal().MAXIMIZED_BOTH); dispose(); }
				 * 
				 * if(a.acesso == false){ tfLoginUsuario.setText("");
				 * pwSenhaUsuario.setText(""); tfLoginUsuario.requestFocus(); }
				 * 
				 * a.acesso = false;
				 */

				/*
				 * @Override public void actionPerformed(ActionEvent e) { String
				 * senha = String.valueOf(pwSenhaUsuario.getPassword());
				 * if(tfLoginUsuario.getText().equals("java7") &&
				 * senha.equals("java7")){ JOptionPane.showMessageDialog(null,
				 * "Acesso permitido!"); dispose(); Principal p = new
				 * Principal(); p.setVisible(true); }else{
				 * JOptionPane.showMessageDialog(null,
				 * "Login ou Senha incorretas"); }
				 */

			}
		});

		btnEntrar.setFont(new Font("Tahoma", Font.PLAIN, 17));
		btnEntrar.setBounds(29, 282, 111, 36);
		panel.add(btnEntrar);

		JButton btnSair = new JButton("Sair");
		btnSair.setIcon(new ImageIcon("D:\\Java\\New\\Infotreco\\Infotreco\\src\\imgs\\sair.png"));
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnSair.setFont(new Font("Tahoma", Font.PLAIN, 17));
		btnSair.setBounds(178, 282, 111, 36);
		panel.add(btnSair);

		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Java\\New\\Infotreco\\Infotreco\\src\\imgs\\userFormLogin.png"));
		lblNewLabel.setBounds(134, 37, 50, 57);
		panel.add(lblNewLabel);
	}
}
