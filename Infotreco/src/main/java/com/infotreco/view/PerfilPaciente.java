package com.infotreco.view;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Toolkit;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.border.LineBorder;

import com.infotreco.model.Consulta;
import com.infotreco.model.ConsultaModel;
import com.infotreco.repository.ConsultaDAO;
import com.infotreco.repository.DAO;

import java.awt.Color;
import javax.swing.JTextField;
import java.awt.Font;

public class PerfilPaciente extends JFrame {

	private JPanel contentPane;
	private JTable tbHistoricoConsulta;
	private JTextField tfNomePaciente;
	private JTextField tfDatanascimentoPaciente;
	private JTextField textField_2;
	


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
	public PerfilPaciente() {
		setTitle("Perfil do Paciente");
		setIconImage(Toolkit.getDefaultToolkit()
				.getImage(PerfilPaciente.class.getResource("/com/infotreco/img/userFormLogin.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 663, 507);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		tbHistoricoConsulta = new JTable();
		tbHistoricoConsulta.setBorder(new LineBorder(new Color(0, 0, 0)));
		tbHistoricoConsulta.setBounds(10, 217, 627, 188);
		contentPane.add(tbHistoricoConsulta);

		JButton btSair = new JButton("Sair");
		btSair.setIcon(new ImageIcon(PerfilPaciente.class.getResource("/com/infotreco/img/sair.png")));
		btSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btSair.setBounds(517, 424, 121, 37);
		contentPane.add(btSair);

		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel.setIcon(new ImageIcon(PerfilPaciente.class.getResource("/com/infotreco/img/perfil.png")));
		lblNewLabel.setBounds(10, 11, 135, 155);
		contentPane.add(lblNewLabel);

		tfNomePaciente = new JTextField();
		tfNomePaciente.setBounds(155, 11, 483, 28);
		contentPane.add(tfNomePaciente);
		tfNomePaciente.setColumns(10);

		JLabel lblNewLabel_1 = new JLabel("Histórico de consultas:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1.setBounds(10, 193, 182, 19);
		contentPane.add(lblNewLabel_1);

		tfDatanascimentoPaciente = new JTextField();
		tfDatanascimentoPaciente.setBounds(155, 50, 135, 28);
		contentPane.add(tfDatanascimentoPaciente);
		tfDatanascimentoPaciente.setColumns(10);

		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(300, 50, 135, 28);
		contentPane.add(textField_2);
	}

	//////////////////// CHAMANDO MÉTODO PARA PREENCHER A TABELA
	private void preencherTabela() {
		DAO<Consulta> daoC = new ConsultaDAO();
		ConsultaModel cModel = new ConsultaModel(daoC.listar());
		tbHistoricoConsulta.setModel(cModel);
	}
}
