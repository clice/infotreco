package com.infotreco.view;

import java.awt.EventQueue;
import java.awt.SystemColor;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.infotreco.model.Paciente;
import com.infotreco.repository.PacienteDAO;

import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFormattedTextField;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CadastroPaciente extends JDialog {

	private Paciente paciente;

	private JPanel contentPane;
	private JTextField tfNomePaciente;
	private JTextField tfEnderecoPaciente;
	private JTextField tfCepPaciente;
	private JTextField tfCidadePaciente;
	private JTextField tfDataDeNascimento;
	private JTextField tfBairroPaciente;
	private JTextField tfTelefonePaciente;
	private JTextField tfCpfPaciente;
	private JComboBox<String> cbEstadoPaciente;
	private JComboBox<String> cbSexoPaciente;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CadastroPaciente frame = new CadastroPaciente();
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
				.getImage(CadastroPaciente.class.getResource("/com/infotreco/img/paciente12.png")));
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 823, 332);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		//////////////////// PAINEL //////////
		JPanel panel = new JPanel();
		panel.setBounds(10, 11, 793, 229);
		panel.setBackground(SystemColor.controlHighlight);
		contentPane.add(panel);
		panel.setLayout(null);

		//////////////////// LABELS ///////////
		JLabel lblBairro = new JLabel("Bairro: *");
		lblBairro.setBounds(504, 120, 46, 14);
		panel.add(lblBairro);

		JLabel lblCep = new JLabel("CEP: *");
		lblCep.setBounds(10, 120, 46, 14);
		panel.add(lblCep);

		JLabel lblCidade = new JLabel("Cidade: *");
		lblCidade.setBounds(330, 120, 64, 14);
		panel.add(lblCidade);

		JLabel lblCpf = new JLabel("CPF: *");
		lblCpf.setBounds(168, 171, 46, 14);
		panel.add(lblCpf);

		JLabel lblDataDeNascimentoPaciente = new JLabel("Data de Nascimento: *");
		lblDataDeNascimentoPaciente.setBounds(648, 64, 135, 14);
		panel.add(lblDataDeNascimentoPaciente);

		JLabel lblEndereo = new JLabel("Endereço: *");
		lblEndereo.setBounds(10, 64, 79, 14);
		panel.add(lblEndereo);

		JLabel lblEstado = new JLabel("Estado: *");
		lblEstado.setBounds(168, 120, 71, 14);
		panel.add(lblEstado);

		JLabel lblNome = new JLabel("Nome: *");
		lblNome.setBounds(10, 11, 79, 20);
		panel.add(lblNome);

		JLabel lblSexo = new JLabel("Sexo: *");
		lblSexo.setBounds(330, 171, 46, 14);
		panel.add(lblSexo);

		JLabel lblTelefone = new JLabel("Telefone: *");
		lblTelefone.setBounds(10, 165, 104, 26);
		panel.add(lblTelefone);

		//////////////////// TEXT FIELDS, COMBO BOXES, ETC
		tfBairroPaciente = new JTextField();
		tfBairroPaciente.setBounds(504, 134, 160, 20);
		panel.add(tfBairroPaciente);
		tfBairroPaciente.setColumns(10);

		tfCepPaciente = new JFormattedTextField();
		try {
			javax.swing.text.MaskFormatter tf_CepPaciente = new javax.swing.text.MaskFormatter("##.###-###");
			tfCepPaciente = new javax.swing.JFormattedTextField(tf_CepPaciente);
		} catch (Exception e) {
		}
		tfCepPaciente.setBounds(10, 134, 135, 20);
		panel.add(tfCepPaciente);

		tfCidadePaciente = new JTextField();
		tfCidadePaciente.setBounds(329, 134, 160, 20);
		panel.add(tfCidadePaciente);
		tfCidadePaciente.setColumns(10);

		tfCpfPaciente = new JTextField();
		try {
			javax.swing.text.MaskFormatter tf_CPFPaciente = new javax.swing.text.MaskFormatter("###.###.###-##");
			tfCpfPaciente = new javax.swing.JFormattedTextField(tf_CPFPaciente);
		} catch (Exception e) {
		}
		tfCpfPaciente.setBounds(168, 190, 135, 20);
		panel.add(tfCpfPaciente);

		tfEnderecoPaciente = new JTextField();
		tfEnderecoPaciente.setBounds(10, 89, 593, 20);
		panel.add(tfEnderecoPaciente);
		tfEnderecoPaciente.setColumns(10);

		cbEstadoPaciente = new JComboBox();
		cbEstadoPaciente.setBounds(168, 134, 135, 20);
		panel.add(cbEstadoPaciente);
		cbEstadoPaciente.setModel(new DefaultComboBoxModel(new String[] { "Selecione", "Acre (AC)", "Alagoas (AL)",
				"Amapá (AP)", "Amazonas (AM)", "Bahia (BA)", "Ceará (CE)", "Distrito Federal (DF)",
				"Espírito Santo (ES)", "Goiás (GO)", "Maranhão (MA)", "Mato Grosso (MT)", "Mato Grosso do Sul (MS)",
				"Minas Gerais (MG)", "Pará (PA) ", "Paraíba (PB)", "Paraná (PR)", "Pernambuco (PE)", "Piauí (PI)",
				"Rio de Janeiro (RJ)", "Rio Grande do Norte (RN)", "Rio Grande do Sul (RS)", "Rondônia (RO)",
				"Roraima (RR)", "Santa Catarina (SC)", "São Paulo (SP)", "Sergipe (SE)", "Tocantins (TO)" }));

		tfNomePaciente = new JTextField();
		tfNomePaciente.setBounds(10, 33, 773, 20);
		panel.add(tfNomePaciente);
		tfNomePaciente.setColumns(10);

		tfDataDeNascimento = new JTextField();
		try {
			javax.swing.text.MaskFormatter tf_dataNascimentoPaciente = new javax.swing.text.MaskFormatter("##/##/####");
			tfDataDeNascimento = new javax.swing.JFormattedTextField(tf_dataNascimentoPaciente);
		} catch (Exception e) {
		}
		tfDataDeNascimento.setBounds(648, 89, 135, 20);
		panel.add(tfDataDeNascimento);

		cbSexoPaciente = new JComboBox();
		cbSexoPaciente.setBounds(330, 190, 165, 20);
		panel.add(cbSexoPaciente);
		cbSexoPaciente
				.setModel(new DefaultComboBoxModel(new String[] { "Selecione", "Masculino", "Feminino", "Outros" }));

		tfTelefonePaciente = new JTextField();
		try {
			javax.swing.text.MaskFormatter tf_telPaciente = new javax.swing.text.MaskFormatter("(##)####-####");
			tfTelefonePaciente = new javax.swing.JFormattedTextField(tf_telPaciente);
		} catch (Exception e) {
		}
		tfTelefonePaciente.setBounds(10, 190, 135, 20);
		panel.add(tfTelefonePaciente);

		//////////////////// BOTÕES ////////////
		JButton btSair = new JButton("Sair");
		btSair.setIcon(new ImageIcon(CadastroPaciente.class.getResource("/com/infotreco/img/sair.png")));
		btSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});
		btSair.setBounds(459, 251, 145, 33);
		contentPane.add(btSair);

		JButton btSalvar = new JButton("Salvar");
		btSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if (!tfNomePaciente.getText().isEmpty()) {
					paciente.setNomePaciente(tfNomePaciente.getText());
					paciente.setBairroPaciente(tfBairroPaciente.getText());
					paciente.setCEPPaciente(tfCepPaciente.getText());
					paciente.setCidadePaciente(tfCidadePaciente.getText());
					paciente.setCPFPaciente(tfCpfPaciente.getText());
					paciente.setDataNascimentoPaciente(tfDataDeNascimento.getText());
					paciente.setEnderecoPaciente(tfEnderecoPaciente.getText());
					paciente.setEstadoPaciente((String) cbEstadoPaciente.getSelectedItem());
					paciente.setSexoPaciente((String) cbSexoPaciente.getSelectedItem());
					paciente.setTelPaciente(tfTelefonePaciente.getText());

					PacienteDAO pacienteDAO = new PacienteDAO();

					if (paciente.getIdPaciente() == null) {
						if (pacienteDAO.salvar(paciente)) {
							paciente.setIdPaciente(null);
							tfNomePaciente.setText(null);
							tfBairroPaciente.setText(null);
							tfCepPaciente.setText(null);
							tfCidadePaciente.setText(null);
							tfCpfPaciente.setText(null);
							tfDataDeNascimento.setText(null);
							tfEnderecoPaciente.setText(null);
							tfTelefonePaciente.setText(null);
							cbEstadoPaciente.setSelectedIndex(0);
							cbSexoPaciente.setSelectedIndex(0);

							JOptionPane.showMessageDialog(null, "Paciente salvo com sucesso!", "Sucesso",
									JOptionPane.INFORMATION_MESSAGE);
						} else {
							JOptionPane.showMessageDialog(null, "Falha ao cadastrar o paciente!", "Falha",
									JOptionPane.ERROR_MESSAGE);
						}
					} else {
						if (pacienteDAO.salvar(paciente)) {
							JOptionPane.showMessageDialog(null, "Dados alterados com sucesso!", "Sucesso",
									JOptionPane.INFORMATION_MESSAGE);
						} else {
							JOptionPane.showMessageDialog(null, "Falha ao alterar os dados do paciente!", "Falha",
									JOptionPane.ERROR_MESSAGE);
						}
					}

				} else {
					JOptionPane.showMessageDialog(null, "Informe o campo Nome!", "Falha", JOptionPane.ERROR_MESSAGE);
					tfNomePaciente.requestFocus();
				}
			}

		});
		btSalvar.setIcon(new ImageIcon(CadastroPaciente.class.getResource("/com/infotreco/img/salvar.png")));
		btSalvar.setBounds(224, 251, 145, 33);
		contentPane.add(btSalvar);
	}

	public CadastroPaciente() {
		initComponents();
		setTitle("Cadastro de Paciente");
		
		this.paciente = new Paciente();
	}

	public CadastroPaciente(Paciente paciente) {
		initComponents();
		setTitle("Alterar Dados do Paciente");
		
		this.paciente = paciente;
		
		tfBairroPaciente.setText(paciente.getBairroPaciente());
		tfCepPaciente.setText(paciente.getCEPPaciente());
		tfCidadePaciente.setText(paciente.getCidadePaciente());
		tfCpfPaciente.setText(paciente.getCPFPaciente());
		tfDataDeNascimento.setText(paciente.getDataNascimentoPaciente());
		tfEnderecoPaciente.setText(paciente.getEnderecoPaciente());
		tfNomePaciente.setText(paciente.getNomePaciente());
		tfTelefonePaciente.setText(paciente.getTelPaciente());
		cbEstadoPaciente.setSelectedItem(paciente.getEstadoPaciente());
		cbSexoPaciente.setSelectedItem(paciente.getSexoPaciente());
	}
}
