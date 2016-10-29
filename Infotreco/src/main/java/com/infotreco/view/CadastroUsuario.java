package com.infotreco.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JLabel;
import java.awt.Color;
import java.awt.SystemColor;
import javax.swing.UIManager;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;

public class CadastroUsuario extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private final JLabel lblNewLabel = new JLabel("Nome: *");
	private JLabel lblNome;
	private JLabel lblCep;
	private JTextField textField_3;
	private JLabel lblDataDeNascimento;
	private JLabel lblEstado;
	private JTextField textField_4;
	private JLabel lblCidade;
	private JTextField textField_5;
	private JLabel lblBairro;
	private JTextField textField_6;
	private JLabel lblTelefone;
	private JComboBox comboBox_1;
	private JLabel lblSexo;
	private JTextField textField_7;
	private JLabel lblCpf;
	private JPanel panel;
	private JPanel panel_1;
	private JTextField textField_8;
	private JLabel lblLogin;
	private JTextField textField_9;
	private JLabel lblSenha;
	private JTextField textField_10;
	private JLabel lblConfirmeASenha;
	private JButton btnSalvar;
	private JButton btnNewButton;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			CadastroUsuario dialog = new CadastroUsuario();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public CadastroUsuario() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("D:\\Java\\Spring Projects\\maven.1477724156257\\Infotreco\\src\\imgs\\user12.png"));
		setBounds(100, 100, 726, 430);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(UIManager.getColor("Button.light"));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			textField_3 = new JTextField();
			textField_3.setColumns(10);
			textField_3.setBounds(483, 83, 160, 20);
			contentPanel.add(textField_3);
		}
		{
			lblDataDeNascimento = new JLabel("Data de nascimento: *");
			lblDataDeNascimento.setBounds(483, 59, 140, 31);
			contentPanel.add(lblDataDeNascimento);
		}
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Selecione", "Acre", "Alagoas", "Amapá ", "Amazonas\t ", "Bahia\t ", "Ceará\t ", "Distrito Federal\t ", "Espírito Santo\t ", "Goiás", "Maranhão\t ", "Mato Grosso", "Mato Grosso do Sul", "Minas Gerais", "Pará", "Paraíba\t ", "Paraná ", "Pernambuco ", "Piauí", "Rio de Janeiro", "Rio Grande do Norte", "Rio Grande do Sul", "Rondônia", "Roraima", "Santa Catarina ", "São Paulo", "Sergipe\t ", "Tocantins"}));
		comboBox.setToolTipText("");
		comboBox.setBounds(174, 133, 120, 20);
		contentPanel.add(comboBox);
		{
			lblEstado = new JLabel("Estado: *");
			lblEstado.setBounds(176, 110, 98, 31);
			contentPanel.add(lblEstado);
		}
		{
			textField_4 = new JTextField();
			textField_4.setColumns(10);
			textField_4.setBounds(321, 137, 166, 20);
			contentPanel.add(textField_4);
		}
		{
			lblCidade = new JLabel("Cidade: *");
			lblCidade.setBounds(321, 114, 98, 31);
			contentPanel.add(lblCidade);
		}
		{
			textField_5 = new JTextField();
			textField_5.setColumns(10);
			textField_5.setBounds(508, 137, 134, 20);
			contentPanel.add(textField_5);
		}
		{
			lblBairro = new JLabel("Bairro: *");
			lblBairro.setBounds(508, 114, 98, 31);
			contentPanel.add(lblBairro);
		}
		{
			comboBox_1 = new JComboBox();
			comboBox_1.setModel(new DefaultComboBoxModel(new String[] {"Selecione", "Masculino", "Feminino"}));
			comboBox_1.setToolTipText("");
			comboBox_1.setBounds(331, 194, 120, 20);
			contentPanel.add(comboBox_1);
		}
		{
			lblSexo = new JLabel("Sexo: *");
			lblSexo.setBounds(333, 171, 98, 31);
			contentPanel.add(lblSexo);
		}
		{
			textField_7 = new JTextField();
			textField_7.setColumns(10);
			textField_7.setBounds(174, 194, 134, 20);
			contentPanel.add(textField_7);
		}
		{
			lblCpf = new JLabel("CPF: *");
			lblCpf.setBounds(174, 171, 98, 31);
			contentPanel.add(lblCpf);
		}
		{
			panel = new JPanel();
			panel.setBounds(10, 240, 690, 69);
			contentPanel.add(panel);
			panel.setLayout(null);
			{
				textField_8 = new JTextField();
				textField_8.setBounds(10, 27, 211, 20);
				textField_8.setColumns(10);
				panel.add(textField_8);
			}
			{
				lblLogin = new JLabel("Login: *");
				lblLogin.setBounds(10, 11, 55, 14);
				panel.add(lblLogin);
			}
			{
				textField_9 = new JTextField();
				textField_9.setColumns(10);
				textField_9.setBounds(240, 27, 211, 20);
				panel.add(textField_9);
			}
			{
				lblSenha = new JLabel("Senha: *");
				lblSenha.setBounds(240, 11, 55, 14);
				panel.add(lblSenha);
			}
			{
				textField_10 = new JTextField();
				textField_10.setColumns(10);
				textField_10.setBounds(469, 27, 211, 20);
				panel.add(textField_10);
			}
			{
				lblConfirmeASenha = new JLabel("Confirme a senha: *");
				lblConfirmeASenha.setBounds(469, 11, 136, 14);
				panel.add(lblConfirmeASenha);
			}
		}
		{
			panel_1 = new JPanel();
			panel_1.setBounds(10, 11, 690, 215);
			contentPanel.add(panel_1);
			panel_1.setLayout(null);
			{
				textField_1 = new JTextField();
				textField_1.setBounds(10, 72, 436, 20);
				panel_1.add(textField_1);
				textField_1.setColumns(10);
			}
			{
				lblNome = new JLabel("Endereço: *");
				lblNome.setBounds(10, 48, 98, 31);
				panel_1.add(lblNome);
			}
			{
				textField = new JTextField();
				textField.setBounds(10, 23, 672, 20);
				panel_1.add(textField);
				textField.setColumns(10);
			}
			lblNewLabel.setBounds(10, 0, 98, 31);
			panel_1.add(lblNewLabel);
			{
				lblCep = new JLabel("CEP: *");
				lblCep.setBounds(10, 103, 98, 31);
				panel_1.add(lblCep);
			}
			{
				textField_2 = new JTextField();
				textField_2.setBounds(10, 126, 134, 20);
				panel_1.add(textField_2);
				textField_2.setColumns(10);
			}
			{
				textField_6 = new JTextField();
				textField_6.setBounds(10, 183, 134, 20);
				panel_1.add(textField_6);
				textField_6.setColumns(10);
			}
			{
				lblTelefone = new JLabel("Telefone: *");
				lblTelefone.setBounds(10, 160, 98, 31);
				panel_1.add(lblTelefone);
			}
		}
		{
			btnSalvar = new JButton("Salvar");
			btnSalvar.setIcon(new ImageIcon("D:\\Java\\Spring Projects\\maven.1477724156257\\Infotreco\\src\\imgs\\salvar.png"));
			btnSalvar.setBounds(148, 332, 114, 37);
			contentPanel.add(btnSalvar);
		}
		{
			
			btnNewButton = new JButton("Sair");
			btnNewButton.setIcon(new ImageIcon("D:\\Java\\Spring Projects\\maven.1477724156257\\Infotreco\\src\\imgs\\sair.png"));
			btnNewButton.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent arg0) {{
						System.exit(0);
					}
				}
			});
			btnNewButton.setBounds(426, 332, 114, 37);
			contentPanel.add(btnNewButton);
		}
	}
}
