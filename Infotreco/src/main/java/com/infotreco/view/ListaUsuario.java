package com.infotreco.view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import java.awt.Toolkit;

import com.infotreco.model.Usuario;
import com.infotreco.model.UsuarioModel;
import com.infotreco.repository.DAO;
import com.infotreco.repository.UsuarioDAO;
import com.infotreco.view.CadastroUsuario;

import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.SystemColor;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import org.springframework.beans.factory.annotation.Autowired;

public class ListaUsuario extends JFrame {

	private JTable tbUsuarios = new JTable();
	private JTextField nome = new JTextField();
	private JTextField código = new JTextField();
	private JTextField Telefone = new JTextField();
	private JTextField CPF = new JTextField();
	private JTable table;

	private JPanel contentPane;
	private JTextField tfBuscar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ListaUsuario frame = new ListaUsuario();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public ListaUsuario() {
		setTitle("Lista de Usuários");
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(ListaUsuario.class.getResource("/com/infotreco/img/user.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1018, 577);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
	

		//////////////////// BOTÕES ///////////////
		JButton btAlterarUsuario = new JButton("Alterar Usuário");
		btAlterarUsuario.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btAlterarUsuario.addActionListener(new ActionListener() {
			@Autowired
			public void actionPerformed(ActionEvent arg0) {
				int linhaSelecionada = tbUsuarios.getSelectedRow();

				if (linhaSelecionada < 0) {
					JOptionPane.showMessageDialog(rootPane, "Selecione um registro!");
				} else {
					CadastroUsuario c = new CadastroUsuario();
					c.setVisible(true);
					c.setLocationRelativeTo(null);
					c.setTitle("Alteração de Dados do Usuario");

					Usuario usuario = new Usuario();

					JOptionPane.showMessageDialog(rootPane, "Id: " + usuario.getIdUsuario());

					// JOptionPane.showMessageDialog(rootPane, "Usuário: " +
					// usuario.getIdUsuario());

					c.usuario.setLoginUsuario((String) tbUsuarios.getValueAt(tbUsuarios.getSelectedRow(), 9));

					/*
					 * if (usuario.getIdUsuario() == 2) {
					 * 
					 * c.usuario.setLoginUsuario(usuario.getLoginUsuario());
					 * c.tfLoginUsuario.setText(usuario.getLoginUsuario());
					 */

					// user.buscaInfo(usuario);
					// }
				}
			}
		});
		btAlterarUsuario.setHorizontalAlignment(SwingConstants.LEFT);
		btAlterarUsuario.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/alteraUsuario.png")));
		btAlterarUsuario.setBounds(688, 495, 147, 33);
		contentPane.add(btAlterarUsuario);

		JButton btCadastrarUsuario = new JButton("Cadastrar Usuário");
		btCadastrarUsuario.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btCadastrarUsuario.setHorizontalAlignment(SwingConstants.LEFT);
		btCadastrarUsuario.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				CadastroUsuario c = new CadastroUsuario();
				c.setVisible(true);
				c.setLocationRelativeTo(null);
			}
		});
		btCadastrarUsuario
				.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/cadastrarnovo.png")));
		btCadastrarUsuario.setBounds(531, 495, 147, 33);
		contentPane.add(btCadastrarUsuario);

		JButton btBuscar = new JButton("Buscar");
		btBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				buscarPaciente();
			}
		});
		btBuscar.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/buscar.png")));
		btBuscar.setBounds(10, 33, 105, 33);
		contentPane.add(btBuscar);

		JButton btExcluirUsuario = new JButton("Excluir Usuário");
		btExcluirUsuario.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btExcluirUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int linhaSelecionada = tbUsuarios.getSelectedRow();
				try {
					if (linhaSelecionada < 0) {
						JOptionPane.showMessageDialog(rootPane, "Selecione um registro!");
					} else {
						Object objeto = tbUsuarios.getValueAt(linhaSelecionada, 0);
						UsuarioDAO usuarioDAO = new UsuarioDAO();
						Usuario u = usuarioDAO.selecionar("idUsuario", objeto).get(0);

						if (JOptionPane.showConfirmDialog(rootPane, "Deseja excluir?", "Excluir",
								JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
							usuarioDAO.remover(u);
							JOptionPane.showMessageDialog(rootPane, "Usuário excluído com sucesso!");
							preencherTabela();
						}
					}
				} catch (Exception e) {
					JOptionPane.showMessageDialog(rootPane, "Erro na exclusão do registro");
				}
			}
		});
		btExcluirUsuario.setHorizontalAlignment(SwingConstants.LEFT);
		btExcluirUsuario
				.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/excluirUsuario.png")));
		btExcluirUsuario.setBounds(374, 495, 147, 33);
		contentPane.add(btExcluirUsuario);

		JButton btSair = new JButton("Sair");
		btSair.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btSair.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/sair.png")));
		btSair.setBounds(845, 495, 147, 33);
		contentPane.add(btSair);

		//////////////////// LABEL
		JLabel lbListaDeUsuarios = new JLabel("LISTA DE USUÁRIOS");
		lbListaDeUsuarios.setForeground(SystemColor.textHighlight);
		lbListaDeUsuarios.setFont(new Font("Tahoma", Font.BOLD, 16));
		lbListaDeUsuarios.setBounds(817, 11, 175, 20);
		contentPane.add(lbListaDeUsuarios);

		//////////////////// PAINEL
		JPanel panel = new JPanel();
		panel.setForeground(SystemColor.textHighlight);
		panel.setBackground(SystemColor.textHighlight);
		panel.setBounds(0, 82, 1002, 10);
		contentPane.add(panel);

		//////////////////// TABELA
		table = new JTable();
		tbUsuarios.setBounds(1, 33, 967, 57);
		contentPane.add(tbUsuarios);
		tbUsuarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		JScrollPane scrollPane = new JScrollPane(tbUsuarios);
		scrollPane.setBounds(10, 103, 982, 343);
		contentPane.add(scrollPane);

		tfBuscar = new JTextField();
		tfBuscar.setBounds(125, 33, 333, 33);
		contentPane.add(tfBuscar);
		tfBuscar.setColumns(10);

		preencherTabela();
	}

	//////////////////// CONFIGURANDO A TABELA////////////////////
	/*
	 * private void configTabela() { DefaultTableModel modelo = new
	 * DefaultTableModel();
	 * 
	 * modelo.addColumn(""); modelo.addColumn(""); modelo.addColumn("");
	 * modelo.addColumn(""); modelo.addColumn("");
	 * 
	 * this.tbUsuarios.setModel(modelo); }
	 */

	//////////////////// CHAMANDO MÉTODO PARA PREENCHER A TABELA
	private void preencherTabela() {
		DAO<Usuario> daoU = new UsuarioDAO();
		UsuarioModel uModel = new UsuarioModel(daoU.listar());
		tbUsuarios.setModel(uModel);
	}

	//////////////////// METODO PARA BUSCAR USUARIO////////////////////
	private void buscarPaciente() {
		UsuarioDAO usuarioDAO = new UsuarioDAO();

		List<Usuario> usuarios;
		// BUSCAR PELO NOME
		if (!tfBuscar.getText().isEmpty()) {
			usuarios = usuarioDAO.BuscaNomeUsuario(tfBuscar.getText());
		} else {
			usuarios = usuarioDAO.listar();
		}

		preencherTabela();
	}
}
