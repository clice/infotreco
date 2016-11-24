package com.infotreco.view;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.SystemColor;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.NumberFormatter;

import com.infotreco.model.Consulta;
import com.infotreco.model.Dentista;
import com.infotreco.model.Paciente;
import com.infotreco.repository.ConsultaDAO;
import com.infotreco.repository.DentistaDAO;
import com.infotreco.repository.PacienteDAO;
import com.infotreco.repository.UsuarioDAO;

import java.awt.Toolkit;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JFormattedTextField;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.awt.event.ActionEvent;
import com.toedter.calendar.JDateChooser;
import com.toedter.components.JLocaleChooser;
import com.toedter.components.JSpinField;
import com.toedter.calendar.JCalendar;

public class CadastroConsulta extends JFrame {

	private JTable tbUsuarios;

	UsuarioDAO usuarioDAO = new UsuarioDAO();

	private Consulta consulta;

	private JPanel contentPane;
	private JComboBox<String> cbPacienteConsulta;
	private JComboBox<String> cbDentistaConsulta;
	private JComboBox<String> cbProcedimentoConsulta;
	private JComboBox<String> cbStatusPagamentoConsulta;
	private JComboBox<String> cbFormaPagamentoConsulta;
	private JComboBox<String> cbParcelaConsulta;
	private JComboBox<Date> cbHorarioConsulta;
	private JDateChooser dtDataConsulta;
	private JTextField tfHorarioConsulta;
	private JTextField tfDataConsulta;
	private JFormattedTextField jftValorConsulta;

	/**
	 * INICIA A APLICAÇÃO.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CadastroConsulta frame = new CadastroConsulta();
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
		setIconImage(Toolkit.getDefaultToolkit()
				.getImage(CadastroConsulta.class.getResource("/com/infotreco/img/consulta.png")));
		setTitle("Cadastro de Consultas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 777, 339);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		//////////////////// PAINEL PRINCIPAL////////////////////
		JPanel MainPanel = new JPanel();
		MainPanel.setLayout(null);
		MainPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		MainPanel.setBackground(SystemColor.controlHighlight);
		contentPane.add(MainPanel, BorderLayout.CENTER);

		//////////////////// PAINEL 1////////////////////
		JPanel panel = new JPanel();
		panel.setBackground(SystemColor.controlHighlight);
		panel.setLayout(null);
		panel.setBounds(10, 11, 747, 223);
		contentPane.add(panel);

		///////////////// LABELS ///////////////
		JLabel lbDataConsulta = new JLabel("Data da Consulta: *");
		lbDataConsulta.setBounds(118, 48, 140, 31);
		panel.add(lbDataConsulta);

		JLabel lbHorarioConsulta = new JLabel("Horário: *");
		lbHorarioConsulta.setBounds(10, 48, 98, 31);
		panel.add(lbHorarioConsulta);

		JLabel lblPaciente = new JLabel("Paciente: *");
		lblPaciente.setBounds(10, 0, 98, 31);
		panel.add(lblPaciente);

		JLabel lbDentistaConsulta = new JLabel("Dentista: *");
		lbDentistaConsulta.setBounds(312, 48, 98, 31);
		panel.add(lbDentistaConsulta);

		JLabel lbValorConsulta = new JLabel("Valor da Consulta: *");
		lbValorConsulta.setBounds(10, 113, 140, 31);
		panel.add(lbValorConsulta);

		JLabel lbProcedimento = new JLabel("Procedimento: *");
		lbProcedimento.setBounds(312, 113, 98, 31);
		panel.add(lbProcedimento);

		JLabel lbStatusPagamentoConsulta = new JLabel("Status do Pagamento: *");
		lbStatusPagamentoConsulta.setBounds(561, 169, 134, 31);
		panel.add(lbStatusPagamentoConsulta);

		JLabel lbFormaPagamentoConsulta = new JLabel("Forma de Pagamento: *");
		lbFormaPagamentoConsulta.setBounds(10, 169, 140, 31);
		panel.add(lbFormaPagamentoConsulta);

		//////////////////// TEXT FIELDS, COMBO BOXES, ETC ////////////////////
		cbDentistaConsulta = new JComboBox();
		cbDentistaConsulta.setBounds(312, 71, 425, 22);
		try {
			DentistaDAO dentistaDAO = new DentistaDAO();
			List<Dentista> dentista = dentistaDAO.listar();

			cbDentistaConsulta.addItem("Selecione o Dentista");
			for (Dentista dentistas : dentista) {
				cbDentistaConsulta.addItem(dentistas.getNomeDentista());
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Erro");
		}
		panel.add(cbDentistaConsulta);

		tfHorarioConsulta = new JTextField();
		try {
			javax.swing.text.MaskFormatter tf_HorarioConsulta = new javax.swing.text.MaskFormatter("##:##");
			tfHorarioConsulta = new javax.swing.JFormattedTextField(tf_HorarioConsulta);
		} catch (Exception e) {
		}
		tfHorarioConsulta.setColumns(10);
		tfHorarioConsulta.setBounds(10, 72, 86, 20);
		panel.add(tfHorarioConsulta);

		cbPacienteConsulta = new JComboBox();
		cbPacienteConsulta.setBounds(10, 25, 727, 22);
		try {
			PacienteDAO pacienteDAO = new PacienteDAO();
			List<Paciente> paciente = pacienteDAO.listar();

			cbPacienteConsulta.addItem("Selecione o Paciente");
			for (Paciente pacientes : paciente) {
				cbPacienteConsulta.addItem(pacientes.getNomePaciente());
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Erro");
		}
		panel.add(cbPacienteConsulta);

		cbProcedimentoConsulta = new JComboBox();
		cbProcedimentoConsulta.setBounds(312, 136, 425, 22);
		cbProcedimentoConsulta
				.setModel(new DefaultComboBoxModel(new String[] { "Selecione o Procedimento", "Limpeza" }));
		panel.add(cbProcedimentoConsulta);

		cbStatusPagamentoConsulta = new JComboBox();
		cbStatusPagamentoConsulta.setModel(new DefaultComboBoxModel(new String[] { "Selecione", "Pago", "À Receber" }));
		cbStatusPagamentoConsulta.setBounds(561, 192, 176, 22);
		panel.add(cbStatusPagamentoConsulta);

		cbFormaPagamentoConsulta = new JComboBox();
		cbFormaPagamentoConsulta.setModel(new DefaultComboBoxModel(
				new String[] { "Selecione", "Cartão de Crédito", "Cartão de Débito", "À Vista", "À Prazo" }));

		cbFormaPagamentoConsulta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				cbFormaPagamentoConsulta = (JComboBox) arg0.getSource();
				String item = (String) cbFormaPagamentoConsulta.getSelectedItem();
				if (item.equals("Cartão de Crédito")) {
					cbParcelaConsulta.setEnabled(true);
				} else {
					cbParcelaConsulta.setEnabled(false);
				}
			}
		});
		cbFormaPagamentoConsulta.setBounds(10, 192, 140, 22);
		panel.add(cbFormaPagamentoConsulta);

		jftValorConsulta = new JFormattedTextField();
		DecimalFormat decimal = new DecimalFormat("#,###,###.00");
		NumberFormatter numFormatter = new NumberFormatter(decimal);
		numFormatter.setFormat(decimal);
		numFormatter.setAllowsInvalid(false);
		DefaultFormatterFactory dfFactory = new DefaultFormatterFactory(numFormatter);
		jftValorConsulta.setFormatterFactory(dfFactory);
		jftValorConsulta.setBounds(10, 138, 98, 20);
		panel.add(jftValorConsulta);

		cbParcelaConsulta = new JComboBox();
		cbParcelaConsulta.setEnabled(false);
		cbParcelaConsulta.setModel(new DefaultComboBoxModel(new String[] { "1x", "2x", "4x", "6x", "12x" }));
		cbParcelaConsulta.setBounds(176, 193, 54, 20);
		panel.add(cbParcelaConsulta);

		cbHorarioConsulta = new JComboBox();
		cbHorarioConsulta.setBounds(139, 138, 54, 20);
		cbHorarioConsulta.setModel(new DefaultComboBoxModel(
				new String[] { "7:00", "7:30", "8:00", "8:30", "9:00", "9:30", "10:00", "10:30", "11:00", "11:30",
						"12:00", "12:30", "13:00", "13:30", "14:00", "14:30", "15:00", "15:30", "16:00", "16:30", }));
		panel.add(cbHorarioConsulta);

		dtDataConsulta = new JDateChooser();
		dtDataConsulta.setBounds(118, 72, 112, 22);
		panel.add(dtDataConsulta);

		//////////////////// BOTÕES////////////////////
		JButton btSalvar = new JButton("Salvar");
		btSalvar.setIcon(new ImageIcon(CadastroConsulta.class.getResource("/com/infotreco/img/salvar.png")));
		btSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if (cbPacienteConsulta.getSelectedItem().equals("Selecione o Paciente")
						|| jftValorConsulta.getText().equals("Selecione o valor")) {
					JOptionPane.showMessageDialog(rootPane, "Preencha os campos obrigatórios");
				} else {
					ConsultaDAO consultaDAO = new ConsultaDAO();
					
					String hora = (String) cbHorarioConsulta.getSelectedItem();
					
					consulta.setDataConsulta(dtDataConsulta.getDate());
					consulta.setHorarioConsulta(consultaDAO.tranformarStringParaHora(hora));
					//consulta.setHorarioConsulta(tfHorarioConsulta.getText());
					// consulta.setFormaPagamentoConsulta((String)
					consulta.setFormaPagamentoConsulta((String) cbFormaPagamentoConsulta.getSelectedItem());
					// consulta.setHorarioConsulta(tfHorarioConsulta.get);
					consulta.setNomeDentista((String) cbDentistaConsulta.getSelectedItem());
					consulta.setNomePaciente((String) cbPacienteConsulta.getSelectedItem());
					consulta.setProcedimentoConsulta((String) cbProcedimentoConsulta.getSelectedItem());
					consulta.setStatusPagamentoConsulta((String) cbStatusPagamentoConsulta.getSelectedItem());
					consulta.setValorConsulta(jftValorConsulta.getText());

					if (consulta.getIdConsulta() == null) {
						if (consultaDAO.salvar(consulta)) {
							consulta.setIdConsulta(null);
							dtDataConsulta.setDate(null);
							jftValorConsulta.setText(null);
							cbDentistaConsulta.setSelectedIndex(0);
							cbPacienteConsulta.setSelectedIndex(0);
							cbProcedimentoConsulta.setSelectedIndex(0);
							cbHorarioConsulta.setSelectedIndex(0);
							cbFormaPagamentoConsulta.setSelectedIndex(0);
							cbStatusPagamentoConsulta.setSelectedIndex(0);
							
							JOptionPane.showMessageDialog(null, "Consulta marcada com sucesso!", "Sucesso",
									JOptionPane.INFORMATION_MESSAGE);
						} else {
							JOptionPane.showMessageDialog(null, "Falha ao marcar a consulta!", "Falha",
									JOptionPane.ERROR_MESSAGE);
						}
					} else {
						if (consultaDAO.salvar(consulta)) {
							JOptionPane.showMessageDialog(null, "Consulta alterada com sucesso!", "Sucesso",
									JOptionPane.INFORMATION_MESSAGE);
						} else {
							JOptionPane.showMessageDialog(null, "Falha ao alterar os dados da consulta!", "Falha",
									JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			}
		});
		btSalvar.setBounds(207, 245, 114, 37);
		contentPane.add(btSalvar);

		JButton btSair = new JButton("Sair");
		btSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});
		btSair.setIcon(new ImageIcon(CadastroConsulta.class.getResource("/com/infotreco/img/sair.png")));
		btSair.setBounds(454, 245, 114, 37);
		contentPane.add(btSair);
	}

	public CadastroConsulta() {
		initComponents();
		setTitle("Cadastro de Consultas");

		this.consulta = new Consulta();
	}

	public CadastroConsulta(Consulta consulta) {
		initComponents();
		setTitle("Alterar Dados da Consulta");

		this.consulta = consulta;
		
		dtDataConsulta.setDate(consulta.getDataConsulta());
		// tfDataConsulta.setText(consulta.getDataConsulta());
		// tfHorarioConsulta.setText(consulta.getHorarioConsulta());
		jftValorConsulta.setText(consulta.getValorConsulta());
		cbDentistaConsulta.setSelectedItem(consulta.getNomeDentista());
		cbPacienteConsulta.setSelectedItem(consulta.getNomePaciente());
		cbProcedimentoConsulta.setSelectedItem(consulta.getProcedimentoConsulta());
	}

}
