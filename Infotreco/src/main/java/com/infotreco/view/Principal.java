package com.infotreco.view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import javax.swing.JLabel;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Toolkit;
import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.JMenuItem;
import javax.swing.ImageIcon;
import javax.swing.JPopupMenu;
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.Dimension;

public class Principal extends JFrame {

	private JPanel contentPane;
	private final Action action = new SwingAction();

	/**
	 * INICIA A APLICAÇÃO.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Principal frame = new Principal();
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
	public Principal() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(Principal.class.getResource("/com/infotreco/img/icon.png")));
		setTitle("CLÍNICA ODONTOLÓGICA");
		setExtendedState(MAXIMIZED_BOTH);

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(300, 300, 450, 300);

		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		JMenu mnCadastrar = new JMenu("Cadastrar");
		mnCadastrar.setIcon(new ImageIcon(Principal.class.getResource("/com/infotreco/img/cadastrar.png")));
		menuBar.add(mnCadastrar);

		JMenuItem mntmCadastrarConsulta = new JMenuItem("Consulta");
		mntmCadastrarConsulta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				CadastroConsulta cadastroConsulta = new CadastroConsulta();
				cadastroConsulta.setLocationRelativeTo(null);
				cadastroConsulta.setVisible(true);
			}
		});
		mntmCadastrarConsulta.setIcon(new ImageIcon(Principal.class.getResource("/com/infotreco/img/consulta12.png")));
		mnCadastrar.add(mntmCadastrarConsulta);

		JMenuItem mntmCadastrarDentista = new JMenuItem("Dentista");
		mntmCadastrarDentista.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				CadastroDentista cadastroDentista = new CadastroDentista();
				cadastroDentista.setLocationRelativeTo(null);
				cadastroDentista.setVisible(true);
			}
		});
		mntmCadastrarDentista.setIcon(new ImageIcon(Principal.class.getResource("/com/infotreco/img/dentista12.png")));
		mnCadastrar.add(mntmCadastrarDentista);

		JMenuItem mntmCadastrarPaciente = new JMenuItem("Paciente");
		mntmCadastrarPaciente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				CadastroPaciente cadastroPaciente = new CadastroPaciente();
				cadastroPaciente.setLocationRelativeTo(null);
				cadastroPaciente.setVisible(true);
				cadastroPaciente.setResizable(false);
			}
		});
		mntmCadastrarPaciente.setIcon(new ImageIcon(Principal.class.getResource("/com/infotreco/img/paciente12.png")));
		mnCadastrar.add(mntmCadastrarPaciente);

		JMenuItem mntmCadastrarUsuario = new JMenuItem("Usuário");
		mntmCadastrarUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				CadastroUsuario cadastroUsuario = new CadastroUsuario();
				cadastroUsuario.setLocationRelativeTo(null);
				cadastroUsuario.setVisible(true);
				cadastroUsuario.setResizable(false);
			}
		});
		mntmCadastrarUsuario.setIcon(new ImageIcon(Principal.class.getResource("/com/infotreco/img/user12.png")));
		mnCadastrar.add(mntmCadastrarUsuario);

		JMenu mnListar = new JMenu("Listar");
		mnListar.setIcon(new ImageIcon(Principal.class.getResource("/com/infotreco/img/List-12.png")));
		menuBar.add(mnListar);

		JMenuItem mntmConsultas = new JMenuItem("Consultas");
		mntmConsultas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				ListaConsulta listaConsulta = new ListaConsulta();
				listaConsulta.setLocationRelativeTo(null);
				listaConsulta.setVisible(true);
				listaConsulta.setResizable(false);
			}
		});
		mntmConsultas.setIcon(new ImageIcon(Principal.class.getResource("/com/infotreco/img/consulta12.png")));
		mnListar.add(mntmConsultas);

		JMenuItem mntmDentistas = new JMenuItem("Dentistas");
		mntmDentistas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ListaDentista listaDentista = new ListaDentista();
				listaDentista.setLocationRelativeTo(null);
				listaDentista.setVisible(true);
				listaDentista.setResizable(false);
			}
		});
		mntmDentistas.setIcon(new ImageIcon(Principal.class.getResource("/com/infotreco/img/dentista12.png")));
		mnListar.add(mntmDentistas);

		JMenuItem mntmPacientes = new JMenuItem("Pacientes");
		mntmPacientes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				ListaPaciente listaPacientes = new ListaPaciente();
				listaPacientes.setLocationRelativeTo(null);
				listaPacientes.setVisible(true);
				listaPacientes.setResizable(false);
			}
		});
		mntmPacientes.setIcon(new ImageIcon(Principal.class.getResource("/com/infotreco/img/paciente12.png")));
		mnListar.add(mntmPacientes);

		JMenuItem mntmUsuarios = new JMenuItem("Usuários");
		mntmUsuarios.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				ListaUsuario listaUsuarios = new ListaUsuario();
				listaUsuarios.setLocationRelativeTo(null);
				listaUsuarios.setVisible(true);
				listaUsuarios.setResizable(false);
			}
		});
		mntmUsuarios.setIcon(new ImageIcon(Principal.class.getResource("/com/infotreco/img/user12.png")));
		mnListar.add(mntmUsuarios);

		JMenu mnFinanceiro = new JMenu("Financeiro");
		mnFinanceiro.setIcon(new ImageIcon(Principal.class.getResource("/com/infotreco/img/financeiro12.png")));
		menuBar.add(mnFinanceiro);
		
		JMenuItem mntmSaldo = new JMenuItem("Saldo");
		mntmSaldo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				SaldoFinanceiro saldoFinanceiro = new SaldoFinanceiro();
				saldoFinanceiro.setLocationRelativeTo(null);
				saldoFinanceiro.setVisible(true);
				saldoFinanceiro.setResizable(false);
			}
		});
		mntmSaldo.setIcon(new ImageIcon(Principal.class.getResource("/com/infotreco/img/financeiro12.png")));
		mnFinanceiro.add(mntmSaldo);

		JMenu mnSair = new JMenu("Sair");
		mnSair.setIcon(new ImageIcon(Principal.class.getResource("/com/infotreco/img/sair12.png")));
		menuBar.add(mnSair);

		JMenuItem mntmSairDoSistema = mnSair.add(action);
		mntmSairDoSistema.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				this.fechar();
			}

			private void fechar() {
				if (javax.swing.JOptionPane.showConfirmDialog(null, "Deseja fechar o sistema?", "ATENÇÃO ",
						javax.swing.JOptionPane.YES_NO_OPTION) == 0) {
					System.exit(0);
				}
			}
		});
		mntmSairDoSistema.setIcon(new ImageIcon(Principal.class.getResource("/com/infotreco/img/sair12.png")));
		mntmSairDoSistema.setText("Sair do Sistema");

		contentPane = new JPanel();
		contentPane.setAlignmentY(Component.BOTTOM_ALIGNMENT);
		contentPane.setAlignmentX(Component.RIGHT_ALIGNMENT);
		contentPane.setMaximumSize(new Dimension(50000, 50000));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		setBounds(300, 300, 450, 300);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(Principal.class.getResource("/com/infotreco/img/logo.png")));
		lblNewLabel.setBounds(10, 11, 1354, 671);
		contentPane.add(lblNewLabel);

	}

	private class SwingAction extends AbstractAction {
		public SwingAction() {
			putValue(NAME, "SwingAction");
			putValue(SHORT_DESCRIPTION, "Some short description");
		}

		public void actionPerformed(ActionEvent e) {
		}
	}

	private static void addPopup(Component component, final JPopupMenu popup) {
		component.addMouseListener(new MouseAdapter() {
			public void mousePressed(MouseEvent e) {
				if (e.isPopupTrigger()) {
					showMenu(e);
				}
			}

			public void mouseReleased(MouseEvent e) {
				if (e.isPopupTrigger()) {
					showMenu(e);
				}
			}

			private void showMenu(MouseEvent e) {
				popup.show(e.getComponent(), e.getX(), e.getY());
			}
		});
	}
}
