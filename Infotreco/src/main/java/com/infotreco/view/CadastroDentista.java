package com.infotreco.view;

import java.awt.EventQueue;

import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import com.infotreco.model.Dentista;
import com.infotreco.model.Paciente;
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
	private JTextField tfDataDeNascimentoDentista;
	private JTextField tfBairroDentista;
	private JTextField tfTelefoneDentista;
	private JTextField tfCpfDentista;
	private JTextField tfEmailDentista;
	private JTextField tfCRODentista;
	private JComboBox<String> cbEstadoDentista;
	private JComboBox<String> cbEstadoCRODentista;
	private JComboBox<String> cbEstadoCivilDentista;
	private JComboBox<String> cbSexoDentista;
	private JComboBox<String> cbCategoriaDentista;


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CadastroDentista frame = new CadastroDentista();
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
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 763, 379);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		///////////////////// PANEL ////////////

		JPanel dadosPessoais = new JPanel();
		dadosPessoais.setBackground(SystemColor.controlHighlight);
		dadosPessoais.setBounds(10, 11, 729, 168);
		contentPane.add(dadosPessoais);
		dadosPessoais.setLayout(null);
		
		JPanel endereco = new JPanel();
		endereco.setBackground(SystemColor.controlHighlight);
		endereco.setBounds(10, 190, 729, 104);
		contentPane.add(endereco);
		endereco.setLayout(null);

		//////////////////// TEXT FIELDS, COMBO BOXES, ETC

		

		tfCpfDentista = new JTextField();
		try {
			javax.swing.text.MaskFormatter tf_CpfDentista = new javax.swing.text.MaskFormatter("###.###.###-##");
			tfCpfDentista = new javax.swing.JFormattedTextField(tf_CpfDentista);
		} catch (Exception e) {
		}
		tfCpfDentista.setBounds(10, 87, 109, 20);
		dadosPessoais.add(tfCpfDentista);

		tfNomeDentista = new JTextField();
		tfNomeDentista.setBounds(10, 40, 557, 20);
		dadosPessoais.add(tfNomeDentista);
		tfNomeDentista.setColumns(10);

		tfDataDeNascimentoDentista = new JTextField();
		try {
			javax.swing.text.MaskFormatter tf_DataDeNascimentoDentista = new javax.swing.text.MaskFormatter(
					"##/##/####");
			tfDataDeNascimentoDentista = new javax.swing.JFormattedTextField(tf_DataDeNascimentoDentista);
		} catch (Exception e) {
		}
		tfDataDeNascimentoDentista.setBounds(577, 41, 142, 20);
		dadosPessoais.add(tfDataDeNascimentoDentista);

		cbSexoDentista = new JComboBox();
		cbSexoDentista.setBounds(129, 87, 142, 20);
		dadosPessoais.add(cbSexoDentista);
		cbSexoDentista.setModel(new DefaultComboBoxModel(new String[] { "Selecione", "Masculino", "Feminino", "Outros" }));

		
		cbEstadoCivilDentista = new JComboBox();
		cbEstadoCivilDentista.setBounds(284, 87, 124, 20);
		dadosPessoais.add(cbEstadoCivilDentista);
		cbEstadoCivilDentista
				.setModel(new DefaultComboBoxModel(new String[] { "Selecione", "Casado", "Solteiro", "Outros" }));

		tfEmailDentista = new JTextField();
		tfEmailDentista.setBounds(418, 87, 301, 20);
		dadosPessoais.add(tfEmailDentista);
		tfEmailDentista.setColumns(10);

		tfCRODentista = new JTextField();
		tfCRODentista.setBounds(10, 136, 109, 20);
		dadosPessoais.add(tfCRODentista);
		tfCRODentista.setColumns(10);

		cbEstadoCRODentista = new JComboBox();
		cbEstadoCRODentista.setBounds(129, 136, 142, 20);
		dadosPessoais.add(cbEstadoCRODentista);
		cbEstadoCRODentista.setModel(new DefaultComboBoxModel(new String[] { "Selecione", "Acre (AC)", "Alagoas (AL)",
				"Amapá (AP)", "Amazonas (AM)", "Bahia (BA)", "Ceará (CE)", "Distrito Federal (DF)",
				"Espírito Santo (ES)", "Goiás (GO)", "Maranhão (MA)", "Mato Grosso (MT)", "Mato Grosso do Sul (MS)",
				"Minas Gerais (MG)", "Pará (PA) ", "Paraíba (PB)", "Paraná (PR)", "Pernambuco (PE)", "Piauí (PI)",
				"Rio de Janeiro (RJ)", "Rio Grande do Norte (RN)", "Rio Grande do Sul (RS)", "Rondônia (RO)",
				"Roraima (RR)", "Santa Catarina (SC)", "São Paulo (SP)", "Sergipe (SE)", "Tocantins (TO)" }));

		
		tfEnderecoDentista = new JTextField();
		tfEnderecoDentista.setBounds(10, 24, 555, 20);
		endereco.add(tfEnderecoDentista);
		tfEnderecoDentista.setColumns(10);

		tfCidadeDentista = new JTextField();
		tfCidadeDentista.setBounds(10, 70, 278, 20);
		endereco.add(tfCidadeDentista);
		tfCidadeDentista.setColumns(10);

		tfBairroDentista = new JTextField();
		tfBairroDentista.setBounds(575, 24, 144, 20);
		endereco.add(tfBairroDentista);
		tfBairroDentista.setColumns(10);
		
		tfCepDentista = new JTextField();
		try {
			javax.swing.text.MaskFormatter tf_CepDentista = new javax.swing.text.MaskFormatter("#####-###");
			tfCepDentista = new javax.swing.JFormattedTextField(tf_CepDentista);
		} catch (Exception e) {
		}
		tfCepDentista.setBounds(298, 70, 97, 20);
		endereco.add(tfCepDentista);
		tfCepDentista.setColumns(10);
				
		tfTelefoneDentista = new JTextField();
		try {
			javax.swing.text.MaskFormatter tf_TelefoneDentista = new javax.swing.text.MaskFormatter("(##)#####-####");
			tfTelefoneDentista = new javax.swing.JFormattedTextField(tf_TelefoneDentista);
		} catch (Exception e) {
		}
		
		tfTelefoneDentista.setBounds(575, 70, 144, 20);
		endereco.add(tfTelefoneDentista);
		
		cbEstadoDentista = new JComboBox();
		cbEstadoDentista.setBounds(405, 70, 160, 20);
		endereco.add(cbEstadoDentista);
		cbEstadoDentista.setModel(new DefaultComboBoxModel(new String[] { "Selecione", "Acre (AC)", "Alagoas (AL)",
				"Amapá (AP)", "Amazonas (AM)", "Bahia (BA)", "Ceará (CE)", "Distrito Federal (DF)",
				"Espírito Santo (ES)", "Goiás (GO)", "Maranhão (MA)", "Mato Grosso (MT)", "Mato Grosso do Sul (MS)",
				"Minas Gerais (MG)", "Pará (PA) ", "Paraíba (PB)", "Paraná (PR)", "Pernambuco (PE)", "Piauí (PI)",
				"Rio de Janeiro (RJ)", "Rio Grande do Norte (RN)", "Rio Grande do Sul (RS)", "Rondônia (RO)",
				"Roraima (RR)", "Santa Catarina (SC)", "São Paulo (SP)", "Sergipe (SE)", "Tocantins (TO)" }));

	
		//////////////////// BOTÕES ////////////
		JButton btSair = new JButton("Sair");
		btSair.setBounds(404, 305, 108, 33);
		contentPane.add(btSair);
		btSair.setIcon(new ImageIcon(CadastroPaciente.class.getResource("/com/infotreco/img/sair.png")));
		btSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});
		
		
		JButton btSalvar = new JButton("Salvar");
		btSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if (!tfNomeDentista.getText().isEmpty()) {
					dentista.setNomeDentista(tfNomeDentista.getText());
					dentista.setBairroDentista(tfBairroDentista.getText());
					dentista.setCepDentista(tfCepDentista.getText());
					dentista.setCidadeDentista(tfCidadeDentista.getText());
					dentista.setCpfDentista(tfCpfDentista.getText());
					dentista.setDataNascimentoDentista(tfDataDeNascimentoDentista.getText());
					dentista.setEnderecoDentista(tfEnderecoDentista.getText());
					dentista.setEstadoDentista((String) cbEstadoDentista.getSelectedItem());
					dentista.setSexoDentista((String) cbSexoDentista.getSelectedItem());
					dentista.setTelDentista(tfTelefoneDentista.getText());
					dentista.setCroDentista(tfCRODentista.getText());
					dentista.setEstadoCRODentista((String) cbEstadoCRODentista.getSelectedItem());
					dentista.setCategoriaDentista((String) cbCategoriaDentista.getSelectedItem());
					dentista.setEstadoCivilDentista((String) cbEstadoCivilDentista.getSelectedItem());
					dentista.setEmailDentista(tfEmailDentista.getText());

					DentistaDAO dentistaDAO = new DentistaDAO();

					if (dentista.getIdDentista() == null) {
						if (dentistaDAO.salvar(dentista)) {
							tfNomeDentista.setText(null);
							tfBairroDentista.setText(null);
							tfCepDentista.setText(null);
							tfCidadeDentista.setText(null);
							tfCpfDentista.setText(null);
							tfDataDeNascimentoDentista.setText(null);
							tfEnderecoDentista.setText(null);
							tfTelefoneDentista.setText(null);
							tfCRODentista.setText(null);
							tfEmailDentista.setText(null);
							cbSexoDentista.setSelectedItem(0);
							cbEstadoCRODentista.setSelectedItem(0);
							cbEstadoDentista.setSelectedItem(0);
							cbCategoriaDentista.setSelectedItem(0);
							cbEstadoCivilDentista.setSelectedItem(0);
							

							JOptionPane.showMessageDialog(null, "Dentista salvo com sucesso!", "Sucesso",
									JOptionPane.INFORMATION_MESSAGE);
						} else {
							JOptionPane.showMessageDialog(null, "Falha ao cadastrar o dentista!", "Falha",
									JOptionPane.ERROR_MESSAGE);
						}
					} else {
						if (dentistaDAO.salvar(dentista)) {
							JOptionPane.showMessageDialog(null, "Dados alterados com sucesso!", "Sucesso",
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
		btSalvar.setIcon(new ImageIcon(CadastroPaciente.class.getResource("/com/infotreco/img/salvar.png")));
		btSalvar.setBounds(243, 305, 108, 33);
		contentPane.add(btSalvar);

		//////////////////// LABELS ///////////

		JLabel lbCRODentista = new JLabel("CRO: *");
		lbCRODentista.setBounds(10, 118, 46, 14);
		dadosPessoais.add(lbCRODentista);

		JLabel lbEstadoCRODentista = new JLabel("Estado CRO: *");
		lbEstadoCRODentista.setBounds(129, 118, 79, 14);
		dadosPessoais.add(lbEstadoCRODentista);

		JLabel lbCategoriaDentista = new JLabel("Categoria: *");
		lbCategoriaDentista.setBounds(284, 118, 79, 14);
		dadosPessoais.add(lbCategoriaDentista);
		
		JLabel lblEndereco = new JLabel("Endereço: *");
		lblEndereco.setBounds(10, 8, 89, 14);
		endereco.add(lblEndereco);

		JLabel lblCpf = new JLabel("CPF: *");
		lblCpf.setBounds(10, 71, 46, 14);
		dadosPessoais.add(lblCpf);

		JLabel lblDataDeNascimentoDentista = new JLabel("Data de Nascimento: *");
		lblDataDeNascimentoDentista.setBounds(577, 25, 142, 14);
		dadosPessoais.add(lblDataDeNascimentoDentista);

		JLabel lblNome = new JLabel("Nome: *");
		lblNome.setBounds(10, 25, 79, 14);
		dadosPessoais.add(lblNome);

		JLabel lblSexo = new JLabel("Sexo: *");
		lblSexo.setBounds(129, 71, 58, 14);
		dadosPessoais.add(lblSexo);

		JLabel lblDadosPessoais = new JLabel("DADOS PESSOAIS");
		lblDadosPessoais.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblDadosPessoais.setForeground(Color.BLUE);
		lblDadosPessoais.setBounds(300, 11, 135, 14);
		dadosPessoais.add(lblDadosPessoais);

		JLabel lbEstadoCivilDentista = new JLabel("Estado Civil: *");
		lbEstadoCivilDentista.setBounds(284, 71, 79, 14);
		dadosPessoais.add(lbEstadoCivilDentista);

		JLabel lbEmailDentista = new JLabel("Email: *");
		lbEmailDentista.setBounds(422, 71, 46, 14);
		dadosPessoais.add(lbEmailDentista);
		
		cbCategoriaDentista = new JComboBox();
		cbCategoriaDentista.setModel(new DefaultComboBoxModel(new String[] { "Selecione", "Auxiliar de Prótese Dentária", "Auxiliar de Saúde Bucal", "Cirurgião-Dentista", "Técnico em Prótese Dentária", "Técnico em Saúde Bucal" }));
		cbCategoriaDentista.setBounds(284, 136, 200, 20);
		dadosPessoais.add(cbCategoriaDentista);

		JLabel lblBairro = new JLabel("Bairro: *");
		lblBairro.setBounds(575, 8, 63, 14);
		endereco.add(lblBairro);

		JLabel lblCep = new JLabel("CEP: *");
		lblCep.setBounds(298, 55, 49, 14);
		endereco.add(lblCep);

		JLabel lblCidade = new JLabel("Cidade: *");
		lblCidade.setBounds(10, 55, 89, 14);
		endereco.add(lblCidade);

		JLabel lblEstado = new JLabel("Estado: *");
		lblEstado.setBounds(405, 55, 63, 14);
		endereco.add(lblEstado);

		JLabel lblTelefone = new JLabel("Telefone: *");
		lblTelefone.setBounds(575, 55, 69, 14);
		endereco.add(lblTelefone);

	}

	public CadastroDentista() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(CadastroDentista.class.getResource("/com/infotreco/img/cadastrarnovo.png")));
		initComponents();
		setTitle("Cadastro de Dentistas");
		
		this.dentista = new Dentista();
	}

	public CadastroDentista(Dentista dentista) {
		initComponents();
		setTitle("Alterar Dados do Paciente");
		setIconImage(Toolkit.getDefaultToolkit().getImage(CadastroDentista.class.getResource("/com/infotreco/img/cadastrarnovo.png")));
		
		this.dentista = dentista;
		
		tfBairroDentista.setText(dentista.getBairroDentista());
		tfCepDentista.setText(dentista.getCepDentista());
		tfCidadeDentista.setText(dentista.getCidadeDentista());
		tfCpfDentista.setText(dentista.getCpfDentista());
		tfCRODentista.setText(dentista.getCroDentista());
		tfDataDeNascimentoDentista.setText(dentista.getDataNascimentoDentista());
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