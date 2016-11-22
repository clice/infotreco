package com.infotreco.model;

import java.util.List;

import javax.swing.table.AbstractTableModel;

public class SaldoModel extends AbstractTableModel {
	
	public String[] colunas = { "Código", "Nome", "Telefone", "Endereço", "Data de Nascimento", "CPF" };
	
	private List<Consulta> consultas;

	public SaldoModel(List<Consulta> consultas) {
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

		switch (coluna) {
		case 0:
			return consulta.getNomePaciente();

		case 2:
			return consulta.getValorConsulta();
			
		case 3:
			return consulta.getStatusPagamentoConsulta();
			
		case 4:
			return consulta.getParcelaPagamentoConsulta();
			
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

		case 3:
			return colunas[3];

		case 4:
			return colunas[4];

		}

		return null;
	}

}
