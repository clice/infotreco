package com.infotreco.view;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import java.awt.Toolkit;

import com.infotreco.model.Consulta;
import com.infotreco.model.ConsultaModel;
import com.infotreco.model.Paciente;
import com.infotreco.model.PacienteModel;
import com.infotreco.model.Usuario;
import com.infotreco.model.UsuarioModel;
import com.infotreco.repository.ConsultaDAO;
import com.infotreco.repository.DAO;
import com.infotreco.repository.PacienteDAO;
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
import javax.swing.table.TableRowSorter;

import org.springframework.beans.factory.annotation.Autowired;

public class ListaConsulta extends JFrame {

	ConsultaDAO consultaDAO = new ConsultaDAO();

	private JTable tbConsultas;
	private JPanel contentPane;
	private JTextField tfBuscar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ListaConsulta frame = new ListaConsulta();
					frame.setVisible(true);
					frame.setResizable(false);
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
	public ListaConsulta() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(ListaConsulta.class.getResource("/com/infotreco/img/consulta12.png")));
		setTitle("Lista de Consultas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1019, 593);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

		//////////////////// BOTÕES ////////////////////

		//////////////////// ALTERAR ////////////////////
		JButton btAlterarConsulta = new JButton("Alterar Consulta");
		btAlterarConsulta.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btAlterarConsulta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int linhaSelecionada = tbConsultas.getSelectedRow();

				if (linhaSelecionada < 0) {
					JOptionPane.showMessageDialog(rootPane, "Selecione um registo!");
				} else {
					ConsultaModel cModel = (ConsultaModel) tbConsultas.getModel();
					Consulta consulta = (Consulta) cModel.getValueAt(linhaSelecionada);

					CadastroConsulta c = new CadastroConsulta(consulta);
					c.setVisible(true);
					c.setResizable(false);
					c.setLocationRelativeTo(null);

					preencherTabela();
				}
			}
		});
		contentPane.setLayout(null);
		btAlterarConsulta.setHorizontalAlignment(SwingConstants.LEFT);
		btAlterarConsulta.setIcon(new ImageIcon(ListaPaciente.class.getResource("/com/infotreco/img/alterar.png")));
		btAlterarConsulta.setBounds(688, 495, 147, 33);
		contentPane.add(btAlterarConsulta);

		//////////////////// CADASTRAR ///////////////////
		JButton btCadastrarConsulta = new JButton("Cadastrar Consulta");
		btCadastrarConsulta.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btCadastrarConsulta.setHorizontalAlignment(SwingConstants.LEFT);
		btCadastrarConsulta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CadastroConsulta c = new CadastroConsulta();
				c.setVisible(true);
				c.setLocationRelativeTo(null);
				c.setResizable(false);
			}
		});
		btCadastrarConsulta.setIcon(new ImageIcon(ListaPaciente.class.getResource("/com/infotreco/img/cadastrarnovo.png")));
		btCadastrarConsulta.setBounds(515, 495, 163, 33);
		contentPane.add(btCadastrarConsulta);

		//////////////////// BUSCAR ////////////////////
		JButton btBuscarConsulta = new JButton("Buscar");
		btBuscarConsulta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (tfBuscar.getText().equals("")) {
					preencherTabela();
					JOptionPane.showMessageDialog(rootPane, "Digite algo no campo!");
				} else {
					ConsultaDAO consultaDAO = new ConsultaDAO();
					ConsultaModel pModel = new ConsultaModel(
							consultaDAO.selecionar("nomePaciente", tfBuscar.getText()));
					tbConsultas.setModel(pModel);
				}
			}
		});
		btBuscarConsulta.setIcon(new ImageIcon(ListaPaciente.class.getResource("/com/infotreco/img/buscar.png")));
		btBuscarConsulta.setBounds(10, 33, 105, 33);
		contentPane.add(btBuscarConsulta);

		//////////////////// EXCLUIR ////////////////////
		JButton btExcluirConsulta = new JButton("Excluir Paciente");
		btExcluirConsulta.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btExcluirConsulta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int linhaSelecionada = tbConsultas.getSelectedRow();

				try {
					if (linhaSelecionada < 0) {
						JOptionPane.showMessageDialog(rootPane, "Selecione um registro!");
					} else {
						Object objeto = tbConsultas.getValueAt(linhaSelecionada, 0);
						ConsultaDAO consultaDAO = new ConsultaDAO();
						Consulta c = consultaDAO.selecionar("idConsulta", objeto).get(0);

						if (JOptionPane.showConfirmDialog(rootPane, "Deseja excluir?", "Excluir",
								JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
							consultaDAO.remover(c);
							JOptionPane.showMessageDialog(rootPane, "Consulta excluído com sucesso!");
							preencherTabela();
						}
					}
				} catch (Exception e) {
					JOptionPane.showMessageDialog(rootPane, "Erro na exclusão do registro");
				}
			}
		});
		btExcluirConsulta.setHorizontalAlignment(SwingConstants.LEFT);
		btExcluirConsulta.setIcon(new ImageIcon(ListaPaciente.class.getResource("/com/infotreco/img/excluir.png")));
		btExcluirConsulta.setBounds(356, 495, 147, 33);
		contentPane.add(btExcluirConsulta);

		//////////////////// SAIR ////////////////////
		JButton btSair = new JButton("Sair");
		btSair.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btSair.setIcon(new ImageIcon(ListaPaciente.class.getResource("/com/infotreco/img/sair.png")));
		btSair.setBounds(845, 495, 147, 33);
		contentPane.add(btSair);

		//////////////////// LABEL
		JLabel lbListaConsultas = new JLabel("LISTA DE CONSULTAS");
		lbListaConsultas.setForeground(SystemColor.textHighlight);
		lbListaConsultas.setFont(new Font("Tahoma", Font.BOLD, 16));
		lbListaConsultas.setBounds(801, 11, 191, 20);
		contentPane.add(lbListaConsultas);

		//////////////////// TEXT FIELDS
		tfBuscar = new JTextField();
		tfBuscar.setBounds(125, 33, 333, 33);
		contentPane.add(tfBuscar);
		tfBuscar.setColumns(10);

		//////////////////// PAINEL
		JPanel panel = new JPanel();
		panel.setForeground(SystemColor.textHighlight);
		panel.setBackground(SystemColor.textHighlight);
		panel.setBounds(0, 82, 1002, 10);
		contentPane.add(panel);

		//////////////////// TABELA
		tbConsultas = new JTable();
		tbConsultas.setBounds(1, 26, 748, 32);
		contentPane.add(tbConsultas);
		tbConsultas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		JScrollPane scrollPane = new JScrollPane(tbConsultas);
		scrollPane.setBounds(10, 101, 982, 383);
		contentPane.add(scrollPane);

		preencherTabela();
	}

	//////////////////// CHAMANDO MÉTODO PARA PREENCHER A TABELA
	private void preencherTabela() {
		DAO<Consulta> daoC = new ConsultaDAO();
		ConsultaModel cModel = new ConsultaModel(daoC.listar());
		tbConsultas.setModel(cModel);
		
		tbConsultas.setRowSorter(new TableRowSorter<>(cModel));
	}
	
}
