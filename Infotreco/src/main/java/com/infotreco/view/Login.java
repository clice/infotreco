package com.infotreco.view;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.infotreco.repository.UsuarioDAO;

import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JLabel;
import java.awt.Label;
import java.awt.Panel;
import java.awt.Font;
import java.awt.Button;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.SwingConstants;

public class Login extends JFrame {

	private JPanel contentPane;
	private JTextField textField;
	private JPasswordField senhaUsuario;
	private JButton btnSair;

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

	public void acessarSistema() {

		UsuarioDAO usuarioDAO = new UsuarioDAO();

		usuarioDAO.LoginUsuario(, senhaUsuario);

		Principal fp = new Principal();
		fp.setModal(true);
		fp.setVisible(true);

	}

	private void btEntrarActionPerformed(java.awt.event.ActionEvent evt) {                                         
        dispose();
        acessarSistema();
	}


	public Login() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 313, 365);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		textField = new JTextField();
		textField.setBounds(40, 151, 215, 29);
		contentPane.add(textField);
		textField.setColumns(10);

		senhaUsuario = new JPasswordField();
		senhaUsuario.setBounds(40, 224, 215, 29);
		contentPane.add(senhaUsuario);

		JLabel lblLogin = new JLabel("Login");
		lblLogin.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lblLogin.setBounds(118, 126, 46, 21);
		contentPane.add(lblLogin);

		JLabel lblSenha = new JLabel("Senha");
		lblSenha.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lblSenha.setBounds(118, 199, 46, 14);
		contentPane.add(lblSenha);

		JButton btnSair = new JButton("Sair");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				{
					System.exit(0);
				}
			}
		});

	}

}