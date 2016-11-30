package com.infotreco.view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.infotreco.model.Consulta;
import com.infotreco.model.ConsultaModel;
import com.infotreco.model.HistoricoConsultasModel;
import com.infotreco.model.Paciente;
import com.infotreco.model.SaldoTotalModel;
import com.infotreco.model.SaldoReceberModel;
import com.infotreco.repository.ConsultaDAO;
import com.infotreco.repository.DAO;
import com.infotreco.repository.GenericDAO;

import java.awt.Toolkit;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.border.LineBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import java.awt.Component;
import javax.swing.ListSelectionModel;

public class SaldoFinanceiro extends JFrame {

	ConsultaDAO consultaDAO = new ConsultaDAO();

	private JTable tbSaldoTotal;
	private JPanel contentPane;
	private JTable tbSaldoReceber;
	private JLabel lbValorTotal2;
	private JLabel lbValorReceber2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SaldoFinanceiro frame = new SaldoFinanceiro();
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
	 * 
	 */
	public SaldoFinanceiro() {
		setTitle("Saldo");
		setIconImage(Toolkit.getDefaultToolkit()
				.getImage(SaldoFinanceiro.class.getResource("/com/infotreco/img/financeiro.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 805, 432);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		//////////////////// LABELS ////////////////////
		JLabel lbValorTotal1 = new JLabel("Valor Total:");
		lbValorTotal1.setBounds(10, 318, 72, 14);
		contentPane.add(lbValorTotal1);

		JLabel lbValorReceber1 = new JLabel("Valor a Receber:");
		lbValorReceber1.setBounds(406, 318, 104, 14);
		contentPane.add(lbValorReceber1);

		lbValorTotal2 = new JLabel();
		lbValorTotal2.setBounds(84, 318, 109, 14);
		contentPane.add(lbValorTotal2);

		lbValorReceber2 = new JLabel();
		lbValorReceber2.setBounds(507, 318, 104, 14);
		contentPane.add(lbValorReceber2);

		//////////////////// TABLES ////////////////////
		tbSaldoTotal = new JTable();
		tbSaldoTotal.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tbSaldoTotal.setBorder(new LineBorder(new Color(0, 0, 0)));
		tbSaldoTotal.setBounds(10, 11, 295, 296);
		contentPane.add(tbSaldoTotal);

		JScrollPane Colunas = new JScrollPane(tbSaldoTotal);
		Colunas.setBounds(10, 11, 375, 296);
		contentPane.add(Colunas);

		tbSaldoReceber = new JTable();
		tbSaldoReceber.setBorder(new LineBorder(new Color(0, 0, 0)));
		tbSaldoReceber.setBounds(1, 1, 173, 16);
		contentPane.add(tbSaldoReceber);
		
		JScrollPane Colunas2 = new JScrollPane(tbSaldoReceber);
		Colunas2.setBounds(406, 11, 375, 296);
		contentPane.add(Colunas2);

		//////////////////// BOTÕES ////////////////////
		JButton btSair = new JButton("Sair");
		btSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btSair.setIcon(new ImageIcon(SaldoFinanceiro.class.getResource("/com/infotreco/img/sair.png")));
		btSair.setBounds(677, 348, 104, 34);
		contentPane.add(btSair);

		SaldoTotal();
		SaldoReceber();
		somaTotal();
		somaReceber();
	}

	/////////////// MÉTODO PARA CALCULAR O TOTAL RECEBIDO ///////////////////
	public void somaTotal() {
		double total = 0;
		String valor = "";
		int linhas = tbSaldoTotal.getRowCount();
		ConsultaDAO cDAO = new ConsultaDAO();

		for (int i = 0; i < linhas; i++) {
			valor = String.valueOf(tbSaldoTotal.getValueAt(i, 1));
			total = total + Double.parseDouble(valor);
		}
		lbValorTotal2.setText(cDAO.formatarDoubleParaDinheiro(total));
	}

	/////////////// MÉTODO PARA CALCULAR O TOTAL A RECEBER ///////////////////
	public void somaReceber() {
		double total = 0;
		String valor = "";
		int linhas = tbSaldoReceber.getRowCount();
		ConsultaDAO cDAO = new ConsultaDAO();

		for (int i = 0; i < linhas; i++) {
			valor = String.valueOf(tbSaldoReceber.getValueAt(i, 1));
			total = total + Double.parseDouble(valor);
		}
		lbValorReceber2.setText(cDAO.formatarDoubleParaDinheiro(total));
	}

	/////////////// CHAMANDO MÉTODO PARA PREENCHER A TABELA ///////////////////
	private void SaldoTotal() {
		DAO<Consulta> daoC = new ConsultaDAO();
		SaldoTotalModel sModel = new SaldoTotalModel(daoC.listar());
		tbSaldoTotal.setModel(sModel);
	}

	/////////////// CHAMANDO MÉTODO PARA PREENCHER A TABELA ///////////////////
	private void SaldoReceber() {
		ConsultaDAO consultaDAO = new ConsultaDAO();

		SaldoReceberModel sModel = new SaldoReceberModel(consultaDAO.selecionar("statusPagamentoConsulta", false));

		tbSaldoReceber.setModel(sModel);
	}
}
