package com.infotreco.view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.infotreco.model.Consulta;
import com.infotreco.model.ConsultaModel;
import com.infotreco.model.SaldoTotalModel;
import com.infotreco.model.GerarPDF;
import com.infotreco.model.SaldoReceberModel;
import com.infotreco.repository.ConsultaDAO;
import com.infotreco.repository.DAO;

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

	private JTextField tfValorTotal;
	private JTextField tfValorReceber;
	private JTable tbSaldoReceber;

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

		JButton btSair = new JButton("Sair");
		btSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});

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

		btSair.setIcon(new ImageIcon(SaldoFinanceiro.class.getResource("/com/infotreco/img/sair.png")));
		btSair.setBounds(675, 346, 104, 34);
		contentPane.add(btSair);

		JButton btGerarPDF = new JButton("Gerar PDF");
		btGerarPDF.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				GerarPDF geraPDF = new GerarPDF();
				geraPDF.GeraPDF();
			}
		});
		btGerarPDF.setIcon(new ImageIcon(SaldoFinanceiro.class.getResource("/com/infotreco/img/pdf-logo12.png")));
		btGerarPDF.setBounds(540, 346, 125, 34);
		contentPane.add(btGerarPDF);

		tfValorTotal = new JTextField();
		tfValorTotal.setBounds(80, 315, 109, 20);
		contentPane.add(tfValorTotal);
		tfValorTotal.setColumns(10);

		tfValorReceber = new JTextField();
		tfValorReceber.setBounds(670, 315, 109, 20);
		contentPane.add(tfValorReceber);
		tfValorReceber.setColumns(10);

		JLabel lbValorTotal = new JLabel("Valor Total:");
		lbValorTotal.setBounds(10, 318, 72, 14);
		contentPane.add(lbValorTotal);

		JLabel lbValorReceber = new JLabel("Valor a Receber:");
		lbValorReceber.setBounds(567, 318, 104, 14);
		contentPane.add(lbValorReceber);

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

		for (int i = 0; i < linhas; i++) {
			valor = String.valueOf(tbSaldoTotal.getValueAt(i, 1));
			total = total + Double.parseDouble(valor);
		}
		tfValorTotal.setText("R$ " + total);
	}

	/////////////// MÉTODO PARA CALCULAR O TOTAL A RECEBER ///////////////////
	public void somaReceber() {

		double total = 0;
		String valor = "";
		int linhas = tbSaldoReceber.getRowCount();

		for (int i = 0; i < linhas; i++) {
			valor = String.valueOf(tbSaldoReceber.getValueAt(i, 1));
			total = total + Double.parseDouble(valor);
		}
		tfValorReceber.setText("R$ " + total);
	}

	/////////////// CHAMANDO MÉTODO PARA PREENCHER A TABELA ///////////////////
	private void SaldoTotal() {
		DAO<Consulta> daoC = new ConsultaDAO();
		SaldoTotalModel sModel = new SaldoTotalModel(daoC.listar());
		tbSaldoTotal.setModel(sModel);
	}

	/////////////// CHAMANDO MÉTODO PARA PREENCHER A TABELA ///////////////////
	private void SaldoReceber() {
		DAO<Consulta> daoC = new ConsultaDAO();
		SaldoReceberModel sModel = new SaldoReceberModel(daoC.listar());
		tbSaldoReceber.setModel(sModel);
	}
}
