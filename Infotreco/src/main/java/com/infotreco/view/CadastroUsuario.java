package com.infotreco.view;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.SystemColor;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JButton;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import com.infotreco.model.Usuario;
import com.infotreco.repository.DAO;
import com.infotreco.repository.UsuarioDAO;

import javax.swing.JPasswordField;
import javax.swing.JFormattedTextField;
import javax.swing.ImageIcon;
import java.awt.Toolkit;

public class CadastroUsuario extends JDialog {

	private Usuario usuario;

	private JPanel contentPane;
	private JTextField tfBairroUsuario;
	private JTextField tfCEPUsuario;
	private JTextField tfCidadeUsuario;
	private JTextField tfCPFUsuario;
	private JTextField tfDataNascimentoUsuario;
	private JTextField tfEnderecoUsuario;
	private JTextField tfNomeUsuario;
	private JTextField tfLoginUsuario;
	private JTextField tfTelUsuario;
	private JComboBox<String> cbEstadoUsuario;
	private JComboBox<String> cbSexoUsuario;
	private JPasswordField pfSenhaUsuario;
	private JPasswordField pfConfirmaSenhaUsuario;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CadastroUsuario frame = new CadastroUsuario();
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
				.getImage(CadastroUsuario.class.getResource("/com/infotreco/img/cadastrar.png")));

		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		setBounds(100, 100, 739, 438);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		//////////////////// PAINEL PRINCIPAL////////////////////
		JPanel MainPanel = new JPanel();
		MainPanel.setLayout(null);
		MainPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		MainPanel.setBackground(SystemColor.controlHighlight);
		contentPane.add(MainPanel, BorderLayout.CENTER);

		//////////////////// PAINEL 1////////////////////
		JPanel Panel1 = new JPanel();
		Panel1.setLayout(null);
		Panel1.setBounds(10, 11, 690, 215);
		MainPanel.add(Panel1);

		//////////////////// LABELS////////////////////
		JLabel lbBairroUsuario = new JLabel("Bairro: *");
		lbBairroUsuario.setBounds(548, 103, 98, 31);
		Panel1.add(lbBairroUsuario);

		JLabel lbCEPUsuario = new JLabel("CEP: *");
		lbCEPUsuario.setBounds(10, 103, 98, 31);
		Panel1.add(lbCEPUsuario);

		JLabel lbCidadeUsuario = new JLabel("Cidade: *");
		lbCidadeUsuario.setBounds(370, 103, 98, 31);
		Panel1.add(lbCidadeUsuario);

		JLabel lbCPFUsuario = new JLabel("CPF: *");
		lbCPFUsuario.setBounds(186, 160, 98, 31);
		Panel1.add(lbCPFUsuario);

		JLabel lbDataNascimentoUsuario = new JLabel("Data de nascimento: *");
		lbDataNascimentoUsuario.setBounds(548, 48, 140, 31);
		Panel1.add(lbDataNascimentoUsuario);

		JLabel lbEnderecoUsuario = new JLabel("Endereço: *");
		lbEnderecoUsuario.setBounds(10, 48, 98, 31);
		Panel1.add(lbEnderecoUsuario);

		JLabel lbEstadoUsuario = new JLabel("Estado: *");
		lbEstadoUsuario.setBounds(186, 103, 98, 31);
		Panel1.add(lbEstadoUsuario);

		JLabel lbNomeUsuario = new JLabel("Nome: *");
		lbNomeUsuario.setBounds(10, 0, 98, 31);
		Panel1.add(lbNomeUsuario);

		JLabel lbSexoUsuario = new JLabel("Sexo: *");
		lbSexoUsuario.setBounds(370, 160, 98, 31);
		Panel1.add(lbSexoUsuario);

		JLabel lbTelUsuario = new JLabel("Telefone: *");
		lbTelUsuario.setBounds(10, 160, 98, 31);
		Panel1.add(lbTelUsuario);

		//////////////////// TEXT FIELDS, COMBO BOXES, ETC////////////////////
		tfBairroUsuario = new JTextField();
		tfBairroUsuario.setColumns(10);
		tfBairroUsuario.setBounds(548, 126, 134, 20);
		Panel1.add(tfBairroUsuario);

		tfCEPUsuario = new JFormattedTextField();
		try {
			javax.swing.text.MaskFormatter tf_CEPUsuario = new javax.swing.text.MaskFormatter("##.###-###");
			tfCEPUsuario = new javax.swing.JFormattedTextField(tf_CEPUsuario);
		} catch (Exception e) {
		}
		tfCEPUsuario.setBounds(10, 125, 134, 22);
		Panel1.add(tfCEPUsuario);

		tfCidadeUsuario = new JTextField();
		tfCidadeUsuario.setColumns(10);
		tfCidadeUsuario.setBounds(370, 126, 134, 20);
		Panel1.add(tfCidadeUsuario);

		tfCPFUsuario = new JTextField();
		try {
			javax.swing.text.MaskFormatter tf_CPFUsuario = new javax.swing.text.MaskFormatter("###.###.###-##");
			tfCPFUsuario = new javax.swing.JFormattedTextField(tf_CPFUsuario);
		} catch (Exception e) {
		}
		tfCPFUsuario.setBounds(186, 182, 134, 22);
		Panel1.add(tfCPFUsuario);

		tfDataNascimentoUsuario = new JFormattedTextField();
		try {
			javax.swing.text.MaskFormatter tf_dataNascimentoUsuario = new javax.swing.text.MaskFormatter("##/##/####");
			tfDataNascimentoUsuario = new javax.swing.JFormattedTextField(tf_dataNascimentoUsuario);
		} catch (Exception e) {
		}
		tfDataNascimentoUsuario.setBounds(548, 71, 134, 22);
		Panel1.add(tfDataNascimentoUsuario);

		tfEnderecoUsuario = new JTextField();
		tfEnderecoUsuario.setColumns(10);
		tfEnderecoUsuario.setBounds(10, 72, 494, 20);
		Panel1.add(tfEnderecoUsuario);

		cbEstadoUsuario = new JComboBox();
		cbEstadoUsuario.setModel(new DefaultComboBoxModel(new String[] { "Selecione", "Acre (AC)", "Alagoas (AL)",
				"Amapá (AP)", "Amazonas (AM)", "Bahia (BA)", "Ceará (CE)", "Distrito Federal (DF)",
				"Espírito Santo (ES)", "Goiás (GO)", "Maranhão (MA)", "Mato Grosso (MT)", "Mato Grosso do Sul (MS)",
				"Minas Gerais (MG)", "Pará (PA) ", "Paraíba (PB)", "Paraná (PR)", "Pernambuco (PE)", "Piauí (PI)",
				"Rio de Janeiro (RJ)", "Rio Grande do Norte (RN)", "Rio Grande do Sul (RS)", "Rondônia (RO)",
				"Roraima (RR)", "Santa Catarina (SC)", "São Paulo (SP)", "Sergipe (SE)", "Tocantins (TO)" }));
		cbEstadoUsuario.setBounds(186, 125, 135, 22);
		Panel1.add(cbEstadoUsuario);

		tfNomeUsuario = new JTextField();
		tfNomeUsuario.setColumns(10);
		tfNomeUsuario.setBounds(10, 23, 672, 20);
		Panel1.add(tfNomeUsuario);

		cbSexoUsuario = new JComboBox();
		cbSexoUsuario
				.setModel(new DefaultComboBoxModel(new String[] { "Selecione", "Feminino", "Masculino", "Outros" }));
		cbSexoUsuario.setToolTipText("");
		cbSexoUsuario.setBounds(370, 183, 134, 20);
		Panel1.add(cbSexoUsuario);

		tfTelUsuario = new JFormattedTextField();
		try {
			javax.swing.text.MaskFormatter tf_telUsuario = new javax.swing.text.MaskFormatter("(##)####-####");
			tfTelUsuario = new javax.swing.JFormattedTextField(tf_telUsuario);
		} catch (Exception e) {
		}
		tfTelUsuario.setBounds(10, 182, 134, 22);
		Panel1.add(tfTelUsuario);

		//////////////////// PAINEL 2////////////////////
		JPanel Panel2 = new JPanel();
		Panel2.setLayout(null);
		Panel2.setBounds(10, 240, 690, 69);
		MainPanel.add(Panel2);

		//////////////////// LABELS////////////////////
		JLabel lbConfirmaSenhaUsuario = new JLabel("Confirme a senha: *");
		lbConfirmaSenhaUsuario.setBounds(469, 11, 136, 14);
		Panel2.add(lbConfirmaSenhaUsuario);

		JLabel lbLoginUsuario = new JLabel("Login: *");
		lbLoginUsuario.setBounds(10, 11, 55, 14);
		Panel2.add(lbLoginUsuario);

		JLabel lbSenhaUsuario = new JLabel("Senha: *");
		lbSenhaUsuario.setBounds(240, 11, 55, 14);
		Panel2.add(lbSenhaUsuario);

		tfLoginUsuario = new JTextField();
		tfLoginUsuario.setColumns(10);
		tfLoginUsuario.setBounds(10, 27, 211, 20);
		Panel2.add(tfLoginUsuario);

		pfSenhaUsuario = new JPasswordField();
		pfSenhaUsuario.setBounds(240, 26, 212, 22);
		Panel2.add(pfSenhaUsuario);

		pfConfirmaSenhaUsuario = new JPasswordField();
		pfConfirmaSenhaUsuario.setBounds(469, 26, 212, 22);
		Panel2.add(pfConfirmaSenhaUsuario);

		//////////////////// BOTÕES////////////////////
		JButton btnSalvar = new JButton("Salvar");
		btnSalvar.setIcon(new ImageIcon(CadastroUsuario.class.getResource("/com/infotreco/img/salvar.png")));
		btnSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if (!tfNomeUsuario.getText().isEmpty()) {
					usuario.setNomeUsuario(tfNomeUsuario.getText());
					usuario.setCPFUsuario(tfCPFUsuario.getText().toString());
					usuario.setDataNascimentoUsuario(tfDataNascimentoUsuario.getText().toString());
					usuario.setEnderecoUsuario(tfEnderecoUsuario.getText());
					usuario.setEstadoUsuario((String) cbEstadoUsuario.getSelectedItem());
					usuario.setTelUsuario(tfTelUsuario.getText().toString());
					usuario.setCidadeUsuario(tfCidadeUsuario.getText());
					usuario.setBairroUsuario(tfBairroUsuario.getText());
					usuario.setCEPUsuario(tfCEPUsuario.getText().toString());
					usuario.setSexoUsuario((String) cbSexoUsuario.getSelectedItem());
					usuario.setLoginUsuario(tfLoginUsuario.getText());
					usuario.setSenhaUsuario(pfSenhaUsuario.getText());
					usuario.setConfirmaSenha(pfConfirmaSenhaUsuario.getText());

					UsuarioDAO usuarioDAO = new UsuarioDAO();

					if (usuario.getIdUsuario() == null) {
						if (pfSenhaUsuario.getText().equals(pfConfirmaSenhaUsuario.getText())) {
							if (usuarioDAO.salvar(usuario)) {
								tfNomeUsuario.setText(null);
								tfCPFUsuario.setText(null);
								tfDataNascimentoUsuario.setText(null);
								tfEnderecoUsuario.setText(null);
								cbEstadoUsuario.setSelectedItem(0);
								tfTelUsuario.setText(null);
								tfCidadeUsuario.setText(null);
								tfBairroUsuario.setText(null);
								tfCEPUsuario.setText(null);
								cbSexoUsuario.setSelectedItem(0);
								tfLoginUsuario.setText(null);
								pfSenhaUsuario.setText(null);
								pfConfirmaSenhaUsuario.setText(null);

								JOptionPane.showMessageDialog(null, "Usuário salvo com sucesso!", "Sucesso",
										JOptionPane.INFORMATION_MESSAGE);
							} else {
								JOptionPane.showMessageDialog(null, "Falha ao cadastrar o usuário!", "Falha",
										JOptionPane.ERROR_MESSAGE);
							}
						} else {
							JOptionPane.showMessageDialog(null, "Falha ao cadastrar o usuário! Senhas diferentes!",
									"Falha", JOptionPane.ERROR_MESSAGE);
						}
					} else {
						if (pfSenhaUsuario.getText().equals(pfConfirmaSenhaUsuario.getText())) {
							if (usuarioDAO.salvar(usuario)) {
								JOptionPane.showMessageDialog(null, "Dados alterados com sucesso!", "Sucesso",
										JOptionPane.INFORMATION_MESSAGE);
							} else {
								JOptionPane.showMessageDialog(null, "Falha ao alterar os dados do usuário!", "Falha",
										JOptionPane.ERROR_MESSAGE);
							}
						} else {
							JOptionPane.showMessageDialog(null, "Falha ao alterar os dados do usuário! Senhas diferentes!",
									"Falha", JOptionPane.ERROR_MESSAGE);
						}
					}
				} else {
					JOptionPane.showMessageDialog(null, "Informe o campo Nome!", "Falha", JOptionPane.ERROR_MESSAGE);
					tfNomeUsuario.requestFocus();
				}
			}
		});
		btnSalvar.setBounds(176, 332, 114, 37);
		MainPanel.add(btnSalvar);

		JButton btnSair = new JButton("Sair");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnSair.setIcon(new ImageIcon(CadastroUsuario.class.getResource("/com/infotreco/img/sair.png")));

		btnSair.setBounds(445, 332, 114, 37);
		MainPanel.add(btnSair);

		setModal(true);
	}

	public CadastroUsuario() {
		initComponents();
		setTitle("Cadastro de Usuário");

		this.usuario = new Usuario();
	}

	public CadastroUsuario(Usuario usuario) {
		initComponents();
		setTitle("Alterar Dados do Usuário");

		this.usuario = usuario;

		tfBairroUsuario.setText(usuario.getBairroUsuario());
		tfCEPUsuario.setText(usuario.getCEPUsuario());
		tfCidadeUsuario.setText(usuario.getCidadeUsuario());
		tfCPFUsuario.setText(usuario.getCPFUsuario());
		tfDataNascimentoUsuario.setText(usuario.getDataNascimentoUsuario());
		tfEnderecoUsuario.setText(usuario.getEnderecoUsuario());
		tfLoginUsuario.setText(usuario.getLoginUsuario());
		tfNomeUsuario.setText(usuario.getNomeUsuario());
		tfTelUsuario.setText(usuario.getTelUsuario());
		cbEstadoUsuario.setSelectedItem(usuario.getEstadoUsuario());
		cbSexoUsuario.setSelectedItem(usuario.getSexoUsuario());
		pfSenhaUsuario.setText(usuario.getSenhaUsuario());
		pfConfirmaSenhaUsuario.setText(usuario.getConfirmaSenha());
	}
}
