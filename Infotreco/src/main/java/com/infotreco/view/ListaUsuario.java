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
import javax.swing.JOptionPane;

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
		setBounds(100, 100, 924, 570);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		//////////////////// BOTÕES
		JButton btAlterarUsuario = new JButton("Alterar Usuário");
		btAlterarUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				CadastroUsuario c = new CadastroUsuario();
				c.setVisible(true);
				c.setLocationRelativeTo(null);
				preencherTabela();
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
		btCadastrarUsuario
				.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/cadastrarnovo.png")));
		btCadastrarUsuario.setBounds(437, 479, 147, 33);
		contentPane.add(btCadastrarUsuario);

		JButton btBuscar = new JButton("Buscar");
		btBuscar.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/buscar.png")));
		btBuscar.setBounds(10, 33, 105, 33);
		contentPane.add(btBuscar);

		JButton btExcluirUsuario = new JButton("Excluir Usuário");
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
		btExcluirUsuario.setBounds(280, 479, 147, 33);
		contentPane.add(btExcluirUsuario);

		JButton btSair = new JButton("Sair");
		btSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btSair.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/sair.png")));
		btSair.setBounds(751, 479, 147, 33);
		contentPane.add(btSair);

		//////////////////// LABEL
		JLabel lbListaDeUsuarios = new JLabel("LISTA DE USUÁRIOS");
		lbListaDeUsuarios.setForeground(SystemColor.textHighlight);
		lbListaDeUsuarios.setFont(new Font("Tahoma", Font.BOLD, 16));
		lbListaDeUsuarios.setBounds(723, 13, 175, 20);
		contentPane.add(lbListaDeUsuarios);

		//////////////////// PAINEL
		JPanel panel = new JPanel();
		panel.setForeground(SystemColor.textHighlight);
		panel.setBackground(SystemColor.textHighlight);
		panel.setBounds(0, 82, 908, 10);
		contentPane.add(panel);

		//////////////////// TABELA
		tbUsuarios = new JTable();
		tbUsuarios.setFont(new Font("Tahoma", Font.PLAIN, 14));
		tbUsuarios.setBorder(new LineBorder(new Color(0, 0, 0), 2, true));
		tbUsuarios.setBounds(10, 93, 888, 375);
		contentPane.add(tbUsuarios);

		tfBuscar = new JTextField();
		tfBuscar.setBounds(125, 33, 333, 33);
		contentPane.add(tfBuscar);
		tfBuscar.setColumns(10);

		preencherTabela();
	}

	//////////////////// CHAMANDO MÉTODO PARA PREENCHER A TABELA
	private void preencherTabela() {
		DAO<Usuario> daoU = new UsuarioDAO();
		UsuarioModel uModel = new UsuarioModel(daoU.listar());
		tbUsuarios.setModel(uModel);
	}

}
