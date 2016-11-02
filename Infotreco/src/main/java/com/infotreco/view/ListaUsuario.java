package com.infotreco.view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Toolkit;

import com.infotreco.model.Usuario;
import com.infotreco.model.UsuarioModel;
import com.infotreco.repository.DAO;
import com.infotreco.repository.UsuarioDAO;

import java.util.List;
import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.SystemColor;
import javax.swing.border.LineBorder;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class ListaUsuario extends JFrame {

	private JPanel contentPane;
	private JTable tbUsuarios;
	private JTextField textField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ListaUsuario frame = new ListaUsuario();
					frame.setVisible(true);
					frame.setLocationRelativeTo(null);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public ListaUsuario() {
		setTitle("Lista de Usuários");
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(ListaUsuario.class.getResource("/com/infotreco/img/user.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 924, 561);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btSair = new JButton("Sair");
		btSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			dispose();
			}
		});
		btSair.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/sair.png")));
		btSair.setBounds(751, 479, 147, 33);
		contentPane.add(btSair);
		
		JButton btAlterarUsuario = new JButton("Alterar Usuário");
		btAlterarUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				CadastroUsuario c = new CadastroUsuario();
				c.setVisible(true);
				c.setLocationRelativeTo(null);
			}
		});
		btAlterarUsuario.setHorizontalAlignment(SwingConstants.LEFT);
		btAlterarUsuario.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/alteraUsuario.png")));
		btAlterarUsuario.setBounds(594, 479, 147, 33);
		contentPane.add(btAlterarUsuario);
		
		JButton btCadastrarUsuario = new JButton("Cadastrar Usuário");
		btCadastrarUsuario.setHorizontalAlignment(SwingConstants.LEFT);
		btCadastrarUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CadastroUsuario c = new CadastroUsuario();
				c.setVisible(true);
				c.setLocationRelativeTo(null);
			}
		});
		btCadastrarUsuario.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/cadastrarnovo.png")));
		btCadastrarUsuario.setBounds(437, 479, 147, 33);
		contentPane.add(btCadastrarUsuario);
		
		JButton btExcluirUsuario = new JButton("Excluir Usuário");
		btExcluirUsuario.setHorizontalAlignment(SwingConstants.LEFT);
		btExcluirUsuario.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/excluirUsuario.png")));
		btExcluirUsuario.setBounds(280, 479, 147, 33);
		contentPane.add(btExcluirUsuario);
		
		JLabel lblListaDeUsurios = new JLabel("LISTA DE USUÁRIOS");
		lblListaDeUsurios.setForeground(SystemColor.textHighlight);
		lblListaDeUsurios.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblListaDeUsurios.setBounds(597, 11, 175, 20);
		contentPane.add(lblListaDeUsurios);
		
		textField = new JTextField();
		textField.setBounds(125, 33, 333, 33);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JButton btnNewButton = new JButton("Buscar");
		btnNewButton.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/buscar.png")));
		btnNewButton.setBounds(10, 33, 105, 33);
		contentPane.add(btnNewButton);
		
		JPanel panel = new JPanel();
		panel.setForeground(SystemColor.textHighlight);
		panel.setBackground(SystemColor.textHighlight);
		panel.setBounds(0, 82, 908, 10);
		contentPane.add(panel);

		tbUsuarios = new JTable();
		tbUsuarios.setFont(new Font("Tahoma", Font.PLAIN, 14));
		tbUsuarios.setBorder(new LineBorder(new Color(0, 0, 0), 2, true));
		tbUsuarios.setBounds(10, 93, 888, 375);
		contentPane.add(tbUsuarios);
		
////////////////////CHAMANDO MÉTODO PARA PREENCHER A TABELA////////////////////
		DAO<Usuario> dao = new UsuarioDAO();
		dadosTabelaUsuario(dao.listar());
	}

////////////////////CHAMANDO MÉTODO PARA PREENCHER A TABELA////////////////////
	public void dadosTabelaUsuario(List<Usuario> usuarios) {
		UsuarioModel um = new UsuarioModel(usuarios);
		tbUsuarios.setModel(um);
	}
	
}
