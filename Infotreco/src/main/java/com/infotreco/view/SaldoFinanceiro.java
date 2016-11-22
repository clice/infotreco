package com.infotreco.view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.infotreco.model.Consulta;
import com.infotreco.model.ConsultaModel;
import com.infotreco.model.SaldoModel;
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

public class SaldoFinanceiro extends JFrame {

	ConsultaDAO consultaDAO = new ConsultaDAO();

	private JTable tbConsultas;
	private JPanel contentPane;

	private JTextField tfValorTotal;
	private JTextField textField;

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
		setBounds(100, 100, 655, 451);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		tbConsultas = new JTable();
		tbConsultas.setBorder(new LineBorder(new Color(0, 0, 0)));
		tbConsultas.setBounds(10, 11, 619, 296);
		contentPane.add(tbConsultas);

		JButton btSair = new JButton("Sair");
		btSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btSair.setIcon(new ImageIcon(SaldoFinanceiro.class.getResource("/com/infotreco/img/sair.png")));
		btSair.setBounds(525, 368, 104, 34);
		contentPane.add(btSair);

		JButton btGerarPDF = new JButton("Gerar PDF");
		btGerarPDF.setIcon(new ImageIcon(SaldoFinanceiro.class.getResource("/com/infotreco/img/pdf-logo12.png")));
		btGerarPDF.setBounds(390, 368, 125, 34);
		contentPane.add(btGerarPDF);

		JLabel lbValorTotal = new JLabel("Valor Total:");
		lbValorTotal.setBounds(10, 318, 72, 14);
		contentPane.add(lbValorTotal);

		tfValorTotal = new JTextField();
		tfValorTotal.setBounds(80, 315, 109, 20);
		contentPane.add(tfValorTotal);
		tfValorTotal.setColumns(10);

		JLabel lbValorReceber = new JLabel("Valor a Receber:");
		lbValorReceber.setBounds(199, 318, 97, 14);
		contentPane.add(lbValorReceber);

		textField = new JTextField();
		textField.setBounds(295, 315, 109, 20);
		contentPane.add(textField);
		textField.setColumns(10);

		preencherTabela();
		somaTotal();
	}

	public void somaTotal() {
		
		double total = 0;
		String valor = "";
		int linhas = tbConsultas.getRowCount();
		
		for(int i = 0; i < linhas; i++){
		    valor = String.valueOf(tbConsultas.getValueAt(i, 2));
		    total = total + Double.parseDouble(valor);
		}
		tfValorTotal.setText("R$ " + total);
	}

	/////////////// CHAMANDO MÉTODO PARA PREENCHER A TABELA ///////////////////
	private void preencherTabela() {
		DAO<Consulta> daoC = new ConsultaDAO();
		SaldoModel sModel = new SaldoModel(daoC.listar());
		tbConsultas.setModel(sModel);
	}
}
