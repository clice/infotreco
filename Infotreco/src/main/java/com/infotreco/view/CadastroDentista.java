package com.infotreco.view;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import com.infotreco.model.Dentista;
import com.infotreco.repository.DentistaDAO;

import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;

public class CadastroDentista extends JFrame {

	private Dentista dentista;

	private JPanel contentPane;
	private JTextField tfNomeDentista;
	private JTextField tfEnderecoDentista;
	private JTextField tfCepDentista;
	private JTextField tfCidadeDentista;
	private JTextField tfDataNascimentoDentista;
	private JTextField tfBairroDentista;
	private JTextField tfTelefoneDentista;
	private JTextField tfCpfDentista;
	private JTextField tfEmailDentista;
	private JTextField tfCRODentista;
	private JComboBox<String> cbCategoriaDentista;
 	private JComboBox<String> cbEstadoDentista;
	private JComboBox<String> cbEstadoCRODentista;
	private JComboBox<String> cbEstadoCivilDentista;
	private JComboBox<String> cbSexoDentista;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CadastroDentista frame = new CadastroDentista();
					frame.setVisible(true);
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
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 753, 392);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		//////////////////// PANEL 1 - DADOS PESSOAIS
		JPanel dadosPessoais = new JPanel();
		dadosPessoais.setBackground(SystemColor.controlHighlight);
		dadosPessoais.setBounds(10, 11, 729, 168);
		contentPane.add(dadosPessoais);
		dadosPessoais.setLayout(null);

		JLabel lbCategoriaDentista = new JLabel("Categoria: *");
		lbCategoriaDentista.setBounds(284, 118, 79, 14);
		dadosPessoais.add(lbCategoriaDentista);

		JLabel lblCpf = new JLabel("CPF: *");
		lblCpf.setBounds(10, 71, 46, 14);
		dadosPessoais.add(lblCpf);

		//////////////////// LABELS
		JLabel lbCRODentista = new JLabel("CRO: *");
		lbCRODentista.setBounds(10, 118, 46, 14);
		dadosPessoais.add(lbCRODentista);

		JLabel lblDadosPessoais = new JLabel("DADOS PESSOAIS");
		lblDadosPessoais.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblDadosPessoais.setForeground(Color.BLUE);
		lblDadosPessoais.setBounds(300, 11, 135, 14);
		dadosPessoais.add(lblDadosPessoais);

		JLabel lblDataDeNascimentoDentista = new JLabel("Data de Nascimento: *");
		lblDataDeNascimentoDentista.setBounds(577, 25, 142, 14);
		dadosPessoais.add(lblDataDeNascimentoDentista);

		JLabel lbEmailDentista = new JLabel("Email: *");
		lbEmailDentista.setBounds(422, 71, 46, 14);
		dadosPessoais.add(lbEmailDentista);

		JLabel lbEstadoCivilDentista = new JLabel("Estado Civil: *");
		lbEstadoCivilDentista.setBounds(284, 71, 79, 14);
		dadosPessoais.add(lbEstadoCivilDentista);

		JLabel lbEstadoCRODentista = new JLabel("Estado CRO: *");
		lbEstadoCRODentista.setBounds(129, 118, 79, 14);
		dadosPessoais.add(lbEstadoCRODentista);

		JLabel lblNome = new JLabel("Nome: *");
		lblNome.setBounds(10, 25, 79, 14);
		dadosPessoais.add(lblNome);

		JLabel lblSexo = new JLabel("Sexo: *");
		lblSexo.setBounds(129, 71, 58, 14);
		dadosPessoais.add(lblSexo);

		//////////////////// TEXT FIELDS, COMBO BOXES, ETC
		tfCpfDentista = new JTextField();
		try {
			javax.swing.text.MaskFormatter tf_CpfDentista = new javax.swing.text.MaskFormatter("###.###.###-##");
			tfCpfDentista = new javax.swing.JFormattedTextField(tf_CpfDentista);
		} catch (Exception e) {
		}
		
		cbCategoriaDentista = new JComboBox();
		cbCategoriaDentista.setModel(new DefaultComboBoxModel(new String[] {"Selecione", "Auxiliar de Prótese Dentária", "Auxiliar de Saúde Bucal", "Cirurgião-Dentista", "Técnico em Prótese Dentária", "Técnico em Saúde Bucal"}));
		cbCategoriaDentista.setBounds(284, 135, 164, 22);
		dadosPessoais.add(cbCategoriaDentista);
		tfCpfDentista.setBounds(10, 87, 109, 20);
		tfCpfDentista.setColumns(10);
		dadosPessoais.add(tfCpfDentista);

		tfCRODentista = new JTextField();
		tfCRODentista.setBounds(10, 136, 109, 20);
		tfCRODentista.setColumns(10);
		dadosPessoais.add(tfCRODentista);

		tfDataNascimentoDentista = new JTextField();
		try {
			javax.swing.text.MaskFormatter tf_DataNascimentoDentista = new javax.swing.text.MaskFormatter("##/##/####");
			tfDataNascimentoDentista = new javax.swing.JFormattedTextField(tf_DataNascimentoDentista);
		} catch (Exception e) {
		}
		tfDataNascimentoDentista.setBounds(577, 41, 142, 20);
		dadosPessoais.add(tfDataNascimentoDentista);
		
		tfEmailDentista = new JTextField();
		tfEmailDentista.setColumns(10);
		tfEmailDentista.setBounds(418, 87, 301, 20);
		dadosPessoais.add(tfEmailDentista);

		cbEstadoCRODentista = new JComboBox();
		cbEstadoCRODentista.setModel(new DefaultComboBoxModel(new String[] { "Selecione", "Acre (AC)", "Alagoas (AL)",
				"Amapá (AP)", "Amazonas (AM)", "Bahia (BA)", "Ceará (CE)", "Distrito Federal (DF)",
				"Espírito Santo (ES)", "Goiás (GO)", "Maranhão (MA)", "Mato Grosso (MT)", "Mato Grosso do Sul (MS)",
				"Minas Gerais (MG)", "Pará (PA)", "Paraíba (PB)", "Paraná (PR)", "Pernambuco (PE)", "Piauí (PI)",
				"Rio de Janeiro (RJ)", "Rio Grande do Norte (RN)", "Rio Grande do Sul (RS)", "Rondônia (RO)",
				"Roraima (RR)", "Santa Catarina (SC)", "São Paulo (SP)", "Sergipe (SE)", "Tocantins (TO)" }));
		cbEstadoCRODentista.setBounds(129, 136, 142, 20);
		dadosPessoais.add(cbEstadoCRODentista);

		cbEstadoCivilDentista = new JComboBox();
		cbEstadoCivilDentista
				.setModel(new DefaultComboBoxModel(new String[] { "Selecione", "Casado", "Solteiro", "Outros" }));
		cbEstadoCivilDentista.setBounds(284, 87, 124, 20);
		dadosPessoais.add(cbEstadoCivilDentista);

		tfNomeDentista = new JTextField();
		tfNomeDentista.setColumns(10);
		tfNomeDentista.setBounds(10, 40, 557, 20);
		dadosPessoais.add(tfNomeDentista);

		cbSexoDentista = new JComboBox();
		cbSexoDentista
				.setModel(new DefaultComboBoxModel(new String[] { "Selecione", "Masculino", "Feminino", "Outros" }));
		cbSexoDentista.setBounds(129, 87, 142, 20);
		dadosPessoais.add(cbSexoDentista);

		//////////////////// PANEL 2 - ENDEREÇO
		JPanel endereco = new JPanel();
		endereco.setBackground(SystemColor.controlHighlight);
		endereco.setBounds(10, 190, 729, 104);
		contentPane.add(endereco);
		endereco.setLayout(null);

		//////////////////// LABELS
		JLabel lblBairro = new JLabel("Bairro: *");
		lblBairro.setBounds(575, 8, 63, 14);
		endereco.add(lblBairro);

		JLabel lblCep = new JLabel("CEP: *");
		lblCep.setBounds(298, 55, 49, 14);
		endereco.add(lblCep);

		JLabel lblCidade = new JLabel("Cidade: *");
		lblCidade.setBounds(10, 55, 89, 14);
		endereco.add(lblCidade);

		JLabel lblEndereco = new JLabel("Endereço: *");
		lblEndereco.setBounds(10, 8, 89, 14);
		endereco.add(lblEndereco);

		JLabel lblEstado = new JLabel("Estado: *");
		lblEstado.setBounds(405, 55, 63, 14);
		endereco.add(lblEstado);

		JLabel lblTelefone = new JLabel("Telefone: *");
		lblTelefone.setBounds(575, 55, 69, 14);
		endereco.add(lblTelefone);

		//////////////////// TEXT FIELDS, COMBO BOXES, ETC
		tfEnderecoDentista = new JTextField();
		tfEnderecoDentista.setColumns(10);
		tfEnderecoDentista.setBounds(10, 24, 555, 20);
		endereco.add(tfEnderecoDentista);

		tfCidadeDentista = new JTextField();
		tfCidadeDentista.setColumns(10);
		tfCidadeDentista.setBounds(10, 70, 278, 20);
		endereco.add(tfCidadeDentista);

		tfBairroDentista = new JTextField();
		tfBairroDentista.setColumns(10);
		tfBairroDentista.setBounds(575, 24, 144, 20);
		endereco.add(tfBairroDentista);

		tfCepDentista = new JTextField();
		try {
			javax.swing.text.MaskFormatter tf_CepDentista = new javax.swing.text.MaskFormatter("##.###-###");
			tfCepDentista = new javax.swing.JFormattedTextField(tf_CepDentista);
		} catch (Exception e) {
		}
		tfCepDentista.setColumns(10);
		tfCepDentista.setBounds(298, 70, 97, 20);
		endereco.add(tfCepDentista);

		tfTelefoneDentista = new JTextField();
		try {
			javax.swing.text.MaskFormatter tf_TelefoneDentista = new javax.swing.text.MaskFormatter("(##)####-####");
			tfTelefoneDentista = new javax.swing.JFormattedTextField(tf_TelefoneDentista);
		} catch (Exception e) {

		}
		tfTelefoneDentista.setColumns(10);
		tfTelefoneDentista.setBounds(575, 70, 144, 20);
		endereco.add(tfTelefoneDentista);

		cbEstadoDentista = new JComboBox();
		cbEstadoDentista.setModel(new DefaultComboBoxModel(new String[] { "Selecione", "Acre (AC)", "Alagoas (AL)",
				"Amapá (AP)", "Amazonas (AM)", "Bahia (BA)", "Ceará (CE)", "Distrito Federal (DF)",
				"Espírito Santo (ES)", "Goiás (GO)", "Maranhão (MA)", "Mato Grosso (MT)", "Mato Grosso do Sul (MS)",
				"Minas Gerais (MG)", "Pará (PA)", "Paraíba (PB)", "Paraná (PR)", "Pernambuco (PE)", "Piauí (PI)",
				"Rio de Janeiro (RJ)", "Rio Grande do Norte (RN)", "Rio Grande do Sul (RS)", "Rondônia (RO)",
				"Roraima (RR)", "Santa Catarina (SC)", "São Paulo (SP)", "Sergipe (SE)", "Tocantins (TO)" }));
		cbEstadoDentista.setBounds(405, 70, 160, 20);
		endereco.add(cbEstadoDentista);

		//////////////////// BOTÕES
		JButton btSalvar = new JButton("Salvar");
		btSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if (!tfNomeDentista.getText().isEmpty()) {
					dentista.setTelDentista(tfBairroDentista.getText());
					dentista.setCEPDentista(tfCepDentista.getText());
					dentista.setCidadeDentista(tfCidadeDentista.getText());
					dentista.setCPFDentista(tfCpfDentista.getText());
					dentista.setCRODentista(tfCRODentista.getText());
					dentista.setDataNascimentoDentista(tfDataNascimentoDentista.getText());
					dentista.setEmailDentista(tfEmailDentista.getText());
					dentista.setEnderecoDentista(tfEnderecoDentista.getText());
					dentista.setEstadoCivilDentista((String) cbEstadoCivilDentista.getSelectedItem());
					dentista.setEstadoCRODentista((String) cbEstadoCRODentista.getSelectedItem());
					dentista.setEstadoDentista((String) cbEstadoDentista.getSelectedItem());
					dentista.setNomeDentista(tfNomeDentista.getText());
					dentista.setCategoriaDentista((String) cbCategoriaDentista.getSelectedItem());
					dentista.setSexoDentista((String) cbSexoDentista.getSelectedItem());
					dentista.setTelDentista(tfTelefoneDentista.getText());

					DentistaDAO dentistaDAO = new DentistaDAO();

					if (dentista.getIdDentista() == null) {
						if (dentistaDAO.salvar(dentista)) {
							tfBairroDentista.setText(null);
							tfCepDentista.setText(null);
							tfCidadeDentista.setText(null);
							tfCpfDentista.setText(null);
							tfCRODentista.setText(null);
							tfDataNascimentoDentista.setText(null);
							tfEmailDentista.setText(null);
							tfEnderecoDentista.setText(null);
							tfNomeDentista.setText(null);
							tfTelefoneDentista.setText(null);
							cbCategoriaDentista.setSelectedItem(0);
							cbEstadoCivilDentista.setSelectedItem(0);
							cbEstadoCRODentista.setSelectedItem(0);
							cbEstadoDentista.setSelectedItem(0);
							cbSexoDentista.setSelectedItem(0);

							JOptionPane.showMessageDialog(null, "Dentista salvo com sucesso!", "Sucesso",
									JOptionPane.INFORMATION_MESSAGE);
						} else {
							JOptionPane.showMessageDialog(null, "Falha ao cadastrar o dentista", "Falha",
									JOptionPane.ERROR_MESSAGE);
						}
					} else {
						if (dentistaDAO.salvar(dentista)) {
							JOptionPane.showMessageDialog(null, "Dados alterados com sucesso", "Sucesso",
									JOptionPane.INFORMATION_MESSAGE);
						} else {
							JOptionPane.showMessageDialog(null, "Falha ao alterar os dados do dentista!", "Falha",
									JOptionPane.ERROR_MESSAGE);
						}
					}
				} else {
					JOptionPane.showMessageDialog(null, "Informe o campo Nome!", "Falha", JOptionPane.ERROR_MESSAGE);
					tfNomeDentista.requestFocus();
				}
			}
		});
		btSalvar.setIcon(new ImageIcon(CadastroDentista.class.getResource("/com/infotreco/img/salvar.png")));
		btSalvar.setBounds(243, 305, 108, 33);
		contentPane.add(btSalvar);

		JButton btSair = new JButton("Sair");
		btSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btSair.setIcon(new ImageIcon(CadastroDentista.class.getResource("/com/infotreco/img/sair.png")));
		btSair.setBounds(404, 305, 108, 33);
		contentPane.add(btSair);
	}

	public CadastroDentista() {
		initComponents();
		setIconImage(Toolkit.getDefaultToolkit()
				.getImage(CadastroDentista.class.getResource("/com/infotreco/img/cadastrarnovo.png")));
		setTitle("Cadastro de Dentista");

		this.dentista = new Dentista();
	}

	public CadastroDentista(Dentista dentista) {
		initComponents();
		setIconImage(Toolkit.getDefaultToolkit()
				.getImage(CadastroDentista.class.getResource("/com/infotreco/img/cadastrarnovo.png")));
		setTitle("Alterar Cadastro de Dentista");

		this.dentista = dentista;

		tfBairroDentista.setText(dentista.getBairroDentista());
		tfCepDentista.setText(dentista.getCEPDentista());
		tfCidadeDentista.setText(dentista.getCidadeDentista());
		tfCpfDentista.setText(dentista.getCPFDentista());
		tfCRODentista.setText(dentista.getCRODentista());
		tfDataNascimentoDentista.setText(dentista.getDataNascimentoDentista());
		tfEmailDentista.setText(dentista.getEmailDentista());
		tfEnderecoDentista.setText(dentista.getEnderecoDentista());
		tfNomeDentista.setText(dentista.getNomeDentista());
		tfTelefoneDentista.setText(dentista.getTelDentista());
		cbCategoriaDentista.setSelectedItem(dentista.getCategoriaDentista());
		cbEstadoCivilDentista.setSelectedItem(dentista.getEstadoCivilDentista());
		cbEstadoCRODentista.setSelectedItem(dentista.getEstadoCRODentista());
		cbEstadoDentista.setSelectedItem(dentista.getEstadoDentista());
		cbSexoDentista.setSelectedItem(dentista.getSexoDentista());
	}
}