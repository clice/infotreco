package com.infotreco.model;

import java.util.List;
import com.infotreco.model.Consulta;
import com.infotreco.repository.ConsultaDAO;

import javax.swing.table.AbstractTableModel;

public class ConsultaModel extends AbstractTableModel {

	public String[] colunas = { "Código", "Paciente", "Horário", "Data", "Dentista", "Procedimento", "Valor" };

	public List<Consulta> consultas;

	public ConsultaModel(List<Consulta> consultas) {
		this.consultas = consultas;
	}

	@Override
	public int getColumnCount() {
		return colunas.length;
	}

	@Override
	public int getRowCount() {
		return consultas.size();
	}

	@Override
	public Object getValueAt(int linha, int coluna) {
		Consulta consulta = consultas.get(linha);
		
		ConsultaDAO consultaDAO = new ConsultaDAO();

		switch (coluna) {
		case 0:
			return consulta.getIdConsulta();

		case 1:
			return consulta.getNomePaciente();

		case 2:
			return consulta.getHorarioConsulta();

		case 3:
			return consultaDAO.transformarDataParaString(consulta.getDataConsulta());

		case 4:
			return consulta.getNomeDentista();

		case 5:
			return consulta.getProcedimentoConsulta();

		case 6:
			return consultaDAO.formatarDoubleParaDinheiro(consulta.getValorConsulta());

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

		case 5:
			return colunas[5];
			
		case 6:
			return colunas[6];
		}

		return null;
	}

}
