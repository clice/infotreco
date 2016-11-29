package com.infotreco.view;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import java.awt.Toolkit;

import com.infotreco.model.HistoricoConsultasModel;
import com.infotreco.model.Paciente;
import com.infotreco.model.PacienteModel;
import com.infotreco.repository.ConsultaDAO;
import com.infotreco.repository.DAO;
import com.infotreco.repository.PacienteDAO;
import com.infotreco.view.CadastroPaciente;

import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.SystemColor;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ListaPaciente extends JFrame {

	PacienteDAO pacienteDAO = new PacienteDAO();

	private JPanel contentPane;
	private JTable tbPacientes;
	private JTextField tfBuscar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ListaPaciente frame = new ListaPaciente();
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
	public ListaPaciente() {
		setTitle("Lista de Pacientes");
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(ListaPaciente.class.getResource("/com/infotreco/img/user.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1018, 577);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		//////////////////// BOTÕES ////////////////////

		/////////////////// PERFIL ////////////////////

		JButton btnVerPerfil = new JButton("Ver Perfil");
		btnVerPerfil.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int linhaSelecionada = tbPacientes.getSelectedRow();

				try {
					if (linhaSelecionada < 0) {
						JOptionPane.showMessageDialog(rootPane, "Selecione um registro!");
					} else {
						PacienteModel pModel = (PacienteModel) tbPacientes.getModel();
						
						
						ConsultaDAO consultaDAO = new ConsultaDAO();
						String nomePaciente = tbPacientes.getColumnName(1);

						Paciente paciente = (Paciente) pModel.getValueAt(linhaSelecionada);
						
						HistoricoConsultasModel hModel = new HistoricoConsultasModel(
						consultaDAO.selecionar("nomePaciente", nomePaciente));

						PerfilPaciente pp = new PerfilPaciente(paciente);
						pp.setVisible(true);
						pp.setLocationRelativeTo(null);
					}
				} catch (Exception e) {
				}
			}
		});
		btnVerPerfil.setIcon(new ImageIcon(ListaPaciente.class.getResource("/com/infotreco/img/user.png")));
		btnVerPerfil.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btnVerPerfil.setBounds(10, 495, 147, 33);
		contentPane.add(btnVerPerfil);

		//////////////////// ALTERAR ////////////////////
		JButton btAlterarPaciente = new JButton("Alterar Paciente");
		btAlterarPaciente.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btAlterarPaciente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int linhaSelecionada = tbPacientes.getSelectedRow();

				if (linhaSelecionada < 0) {
					JOptionPane.showMessageDialog(rootPane, "Selecione um registo!");
				} else {
					PacienteModel pModel = (PacienteModel) tbPacientes.getModel();
					Paciente paciente = (Paciente) pModel.getValueAt(linhaSelecionada);

					CadastroPaciente c = new CadastroPaciente(paciente);
					c.setVisible(true);

					preencherTabela();
				}
			}
		});
		btAlterarPaciente.setHorizontalAlignment(SwingConstants.LEFT);
		btAlterarPaciente.setIcon(new ImageIcon(ListaPaciente.class.getResource("/com/infotreco/img/alterar.png")));
		btAlterarPaciente.setBounds(688, 495, 147, 33);
		contentPane.add(btAlterarPaciente);

		//////////////////// CADASTRAR ///////////////////
		JButton btCadastrarPaciente = new JButton("Cadastrar Paciente");
		btCadastrarPaciente.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btCadastrarPaciente.setHorizontalAlignment(SwingConstants.LEFT);
		btCadastrarPaciente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CadastroPaciente c = new CadastroPaciente();
				c.setVisible(true);
				c.setLocationRelativeTo(null);
			}
		});
		btCadastrarPaciente
				.setIcon(new ImageIcon(ListaPaciente.class.getResource("/com/infotreco/img/cadastrarnovo.png")));
		btCadastrarPaciente.setBounds(515, 495, 163, 33);
		contentPane.add(btCadastrarPaciente);

		//////////////////// BUSCAR ////////////////////
		JButton btBuscar = new JButton("Buscar");
		btBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (tfBuscar.getText().equals("")) {
					preencherTabela();
					JOptionPane.showMessageDialog(rootPane, "Digite algo no campo!");
				} else {
					PacienteDAO pacienteDAO = new PacienteDAO();
					PacienteModel pModel = new PacienteModel(
							pacienteDAO.selecionar("nomePaciente", tfBuscar.getText()));
					tbPacientes.setModel(pModel);
				}
			}
		});
		btBuscar.setIcon(new ImageIcon(ListaPaciente.class.getResource("/com/infotreco/img/buscar.png")));
		btBuscar.setBounds(10, 33, 105, 33);
		contentPane.add(btBuscar);

		//////////////////// EXCLUIR ////////////////////
		JButton btExcluirPaciente = new JButton("Excluir Paciente");
		btExcluirPaciente.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btExcluirPaciente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int linhaSelecionada = tbPacientes.getSelectedRow();

				try {
					if (linhaSelecionada < 0) {
						JOptionPane.showMessageDialog(rootPane, "Selecione um registro!");
					} else {
						Object objeto = tbPacientes.getValueAt(linhaSelecionada, 0);
						PacienteDAO pacienteDAO = new PacienteDAO();
						Paciente p = pacienteDAO.selecionar("idPaciente", objeto).get(0);

						if (JOptionPane.showConfirmDialog(rootPane, "Deseja excluir?", "Excluir",
								JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
							pacienteDAO.remover(p);
							JOptionPane.showMessageDialog(rootPane, "Paciente excluído com sucesso!");
							preencherTabela();
						}
					}
				} catch (Exception e) {
					JOptionPane.showMessageDialog(rootPane, "Erro na exclusão do registro");
				}
			}
		});
		btExcluirPaciente.setHorizontalAlignment(SwingConstants.LEFT);
		btExcluirPaciente.setIcon(new ImageIcon(ListaPaciente.class.getResource("/com/infotreco/img/excluir.png")));
		btExcluirPaciente.setBounds(356, 495, 147, 33);
		contentPane.add(btExcluirPaciente);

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
		JLabel lbListaPacientes = new JLabel("LISTA DE PACIENTES");
		lbListaPacientes.setForeground(SystemColor.textHighlight);
		lbListaPacientes.setFont(new Font("Tahoma", Font.BOLD, 16));
		lbListaPacientes.setBounds(817, 11, 175, 20);
		contentPane.add(lbListaPacientes);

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
		tbPacientes = new JTable();
		tbPacientes.setBounds(1, 30, 980, 260);
		contentPane.add(tbPacientes);
		tbPacientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		JScrollPane scrollPane = new JScrollPane(tbPacientes);
		scrollPane.setBounds(10, 103, 982, 343);
		contentPane.add(scrollPane);

		preencherTabela();
	}

	//////////////////// CHAMANDO MÉTODO PARA PREENCHER A TABELA
	private void preencherTabela() {
		DAO<Paciente> daoP = new PacienteDAO();
		PacienteModel pModel = new PacienteModel(daoP.listar());
		tbPacientes.setModel(pModel);
	}
}
