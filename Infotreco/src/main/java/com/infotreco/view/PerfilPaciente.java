package com.infotreco.view;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import java.awt.Toolkit;

import com.infotreco.model.Paciente;
import com.infotreco.model.PacienteModel;
import com.infotreco.repository.DAO;
import com.infotreco.repository.PacienteDAO;

import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;

import com.infotreco.model.Consulta;
import com.infotreco.model.HistoricoConsultasModel;
import com.infotreco.repository.ConsultaDAO;

import java.awt.Font;

public class PerfilPaciente extends JFrame {

	private JPanel contentPane;
	private JTable tbHistoricoConsultas;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PerfilPaciente frame = new PerfilPaciente();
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
	public void initComponents() {
		setTitle("Perfil do Paciente");
		setIconImage(Toolkit.getDefaultToolkit()
				.getImage(PerfilPaciente.class.getResource("/com/infotreco/img/userFormLogin.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 811, 518);

		//////////////////// PAINEL////////////////////
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		//////////////////// BOTÕES////////////////////
		JButton btSair = new JButton("Sair");
		btSair.setIcon(new ImageIcon(PerfilPaciente.class.getResource("/com/infotreco/img/sair.png")));
		btSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btSair.setBounds(664, 431, 121, 37);
		contentPane.add(btSair);

		//////////////////// TABLE////////////////////
		tbHistoricoConsultas = new JTable();
		tbHistoricoConsultas.setBounds(12, 397, 621, 171);
		contentPane.add(tbHistoricoConsultas);
		tbHistoricoConsultas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		
		JScrollPane scrollPane = new JScrollPane(tbHistoricoConsultas);
		scrollPane.setBounds(10, 224, 775, 187);
		contentPane.add(scrollPane);
	}
	
	public PerfilPaciente() {
		initComponents();
	}

	public PerfilPaciente(Paciente paciente) {
		initComponents();
		
		PacienteDAO pacienteDAO = new PacienteDAO();
		
		//////////////////// LABELS////////////////////
		JLabel lbHistoricoConsultas = new JLabel("Histórico de consultas:");
		lbHistoricoConsultas.setFont(new Font("Tahoma", Font.BOLD, 15));
		lbHistoricoConsultas.setBounds(10, 193, 182, 19);
		contentPane.add(lbHistoricoConsultas);

		JLabel lbPerfilPaciente = new JLabel("");
		lbPerfilPaciente.setVerticalAlignment(SwingConstants.TOP);
		lbPerfilPaciente.setIcon(new ImageIcon(PerfilPaciente.class.getResource("/com/infotreco/img/perfil.png")));
		lbPerfilPaciente.setBounds(10, 11, 135, 155);
		contentPane.add(lbPerfilPaciente);

		JLabel lblBairro = new JLabel("Bairro: " + paciente.getBairroPaciente());
		lblBairro.setBounds(398, 115, 205, 16);
		contentPane.add(lblBairro);

		JLabel lblCidade = new JLabel("Cidade: " + paciente.getCidadePaciente());
		lblCidade.setBounds(175, 115, 211, 16);
		contentPane.add(lblCidade);

		JLabel lblDataDeNascimento = new JLabel(
				"Data de Nascimento: " + pacienteDAO.transformarDataParaString(paciente.getDataNascimentoPaciente()));
		lblDataDeNascimento.setBounds(175, 150, 231, 16);
		contentPane.add(lblDataDeNascimento);

		JLabel lbEnderecoPaciente = new JLabel("Endereço: " + paciente.getEnderecoPaciente());
		lbEnderecoPaciente.setBounds(175, 57, 443, 16);
		contentPane.add(lbEnderecoPaciente);

		JLabel lblEstado = new JLabel("Estado: " + paciente.getEstadoPaciente());
		lblEstado.setBounds(175, 86, 245, 16);
		contentPane.add(lblEstado);

		JLabel lbNomePaciente = new JLabel("Nome: " + paciente.getNomePaciente());
		lbNomePaciente.setBounds(175, 28, 443, 16);
		contentPane.add(lbNomePaciente);

		preencherTabela(paciente);
	}

	//////////////////// CHAMANDO MÉTODO PARA PREENCHER A TABELA
	private void preencherTabela(Paciente paciente) {
		ConsultaDAO consultaDAO = new ConsultaDAO();
		String nomePaciente = paciente.getNomePaciente();

		HistoricoConsultasModel hModel = new HistoricoConsultasModel(
				consultaDAO.selecionar("nomePaciente", nomePaciente));
		tbHistoricoConsultas.setModel(hModel);
	}

}