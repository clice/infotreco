package com.infotreco.view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.table.TableRowSorter;

import java.awt.Toolkit;

import com.infotreco.model.Dentista;
import com.infotreco.repository.DAO;
import com.infotreco.model.DentistaModel;
import com.infotreco.repository.DentistaDAO;
import com.infotreco.view.CadastroDentista;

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

public class ListaDentista extends JFrame {

	DentistaDAO dentistaDAO = new DentistaDAO();

	private JPanel contentPane;
	private JTable tbDentistas;
	private JTextField tfBuscar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ListaDentista frame = new ListaDentista();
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
	public ListaDentista() {
		setTitle("Lista de Dentistas");
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(ListaDentista.class.getResource("/com/infotreco/img/user.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1018, 577);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		//////////////////// BOTÕES ////////////////////

		//////////////////// ALTERAR ////////////////////
		JButton btAlterarDentista = new JButton("Alterar Dentista");
		btAlterarDentista.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btAlterarDentista.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int linhaSelecionada = tbDentistas.getSelectedRow();
				
				if (linhaSelecionada < 0) {
					JOptionPane.showMessageDialog(rootPane, "Selecione um registro!");
				} else {
					DentistaModel dModel = (DentistaModel) tbDentistas.getModel();
					Dentista dentista = (Dentista) dModel.getValueAt(linhaSelecionada);
					
					CadastroDentista c = new CadastroDentista(dentista);
					c.setVisible(true);
					
					preencherTabela();
				}
			}
		});
		btAlterarDentista.setHorizontalAlignment(SwingConstants.LEFT);
		btAlterarDentista.setIcon(new ImageIcon(ListaDentista.class.getResource("/com/infotreco/img/alterar.png")));
		btAlterarDentista.setBounds(688, 495, 147, 33);
		contentPane.add(btAlterarDentista);

		//////////////////// CADASTRAR ///////////////////
		JButton btCadastrarDentista = new JButton("Cadastrar Dentista");
		btCadastrarDentista.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btCadastrarDentista.setHorizontalAlignment(SwingConstants.LEFT);
		btCadastrarDentista.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CadastroDentista c = new CadastroDentista();
				c.setVisible(true);
				c.setLocationRelativeTo(null);
			}
		});
		btCadastrarDentista
				.setIcon(new ImageIcon(ListaPaciente.class.getResource("/com/infotreco/img/cadastrarnovo.png")));
		btCadastrarDentista.setBounds(515, 495, 163, 33);
		contentPane.add(btCadastrarDentista);

		//////////////////// BUSCAR ////////////////////
		JButton btBuscar = new JButton("Buscar");
		btBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (tfBuscar.getText().equals("")) {
					preencherTabela();
					JOptionPane.showMessageDialog(rootPane, "Digite algo no campo!");
				} else {
					DentistaDAO dentistaDAO = new DentistaDAO();
					DentistaModel dModel = new DentistaModel(dentistaDAO.selecionar("nomeDentista", tfBuscar.getText()));
					tbDentistas.setModel(dModel);
				}
			}
		});
		btBuscar.setIcon(new ImageIcon(ListaDentista.class.getResource("/com/infotreco/img/buscar.png")));
		btBuscar.setBounds(10, 33, 105, 33);
		contentPane.add(btBuscar);
		
		//////////////////// EXCLUIR ////////////////////
		JButton btExcluirDentista = new JButton("Excluir Dentista");
		btExcluirDentista.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btExcluirDentista.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int linhaSelecionada = tbDentistas.getSelectedRow();

				try {
					if (linhaSelecionada < 0) {
						JOptionPane.showMessageDialog(rootPane, "Selecione um registro!");
					} else {
						Object objeto = tbDentistas.getValueAt(linhaSelecionada, 0);
						DentistaDAO dentistaDAO = new DentistaDAO();
						Dentista d = dentistaDAO.selecionar("idDentista", objeto).get(0);

						if (JOptionPane.showConfirmDialog(rootPane, "Deseja excluir?", "Excluir",
								JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
							dentistaDAO.remover(d);
							JOptionPane.showMessageDialog(rootPane, "Dentista excluído com sucesso!");
							preencherTabela();
						}
					}
				} catch (Exception e) {
					JOptionPane.showMessageDialog(rootPane, "Erro na exclusão do registro");
				}
			}
		});
		btExcluirDentista.setHorizontalAlignment(SwingConstants.LEFT);
		btExcluirDentista
				.setIcon(new ImageIcon(ListaPaciente.class.getResource("/com/infotreco/img/excluir.png")));
		btExcluirDentista.setBounds(356, 495, 147, 33);
		contentPane.add(btExcluirDentista);
		
		//////////////////// SAIR ////////////////////
		JButton btSair = new JButton("Sair");
		btSair.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btSair.setIcon(new ImageIcon(ListaDentista.class.getResource("/com/infotreco/img/sair.png")));
		btSair.setBounds(845, 495, 147, 33);
		contentPane.add(btSair);
		
		//////////////////// LABEL	
		JLabel lbListaDentistas = new JLabel("LISTA DE DENTISTAS");
		lbListaDentistas.setForeground(SystemColor.textHighlight);
		lbListaDentistas.setFont(new Font("Tahoma", Font.BOLD, 16));
		lbListaDentistas.setBounds(802, 11, 190, 20);
		contentPane.add(lbListaDentistas);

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
		tbDentistas = new JTable();
		tbDentistas.setBounds(1, 30, 980, 260);
		contentPane.add(tbDentistas);
		tbDentistas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		JScrollPane scrollPane = new JScrollPane(tbDentistas);
		scrollPane.setBounds(10, 103, 982, 343);
		contentPane.add(scrollPane);

		preencherTabela();
	}

	//////////////////// CHAMANDO MÉTODO PARA PREENCHER A TABELA
	public void preencherTabela() {
		DAO<Dentista> daoD = new DentistaDAO();
		DentistaModel dModel = new DentistaModel(daoD.listar());
		tbDentistas.setModel(dModel);
		
		tbDentistas.setRowSorter(new TableRowSorter<>(dModel));
	}

}
