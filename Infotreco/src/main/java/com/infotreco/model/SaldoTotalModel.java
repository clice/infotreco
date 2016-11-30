package com.infotreco.model;

import java.util.List;

import javax.swing.table.AbstractTableModel;

import com.infotreco.repository.ConsultaDAO;

public class SaldoTotalModel extends AbstractTableModel {
	
	public String[] colunas = { "Nome", "Valor", "Forma de Pagamento"};
	
	private List<Consulta> consultas;

	public SaldoTotalModel(List<Consulta> consultas) {
		this.consultas = consultas;
	}

	@Override
	public int getRowCount() {
		return consultas.size();
	}

	@Override
	public int getColumnCount() {
		return colunas.length;
	}

	@Override
	public Object getValueAt(int linha, int coluna) {
		Consulta consulta = consultas.get(linha);
		
		ConsultaDAO consultaDAO = new ConsultaDAO();

		switch (coluna) {
		case 0:
			return consulta.getNomePaciente();

		case 1:
			return consulta.getValorConsulta();
			
		case 2:
			return consulta.getFormaPagamentoConsulta();
			
		}

		return null;
	}

	public Object getValueAt(int linha) {
		return consultas.get(linha);
	}

	@Override
	public String getColumnName(int coluna) {
		switch (coluna) {
		case 0:
			return colunas[0];

		case 1:
			return colunas[1];

		case 2:
			return colunas[2];

		}

		return null;
	}

}
