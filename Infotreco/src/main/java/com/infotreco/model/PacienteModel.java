package com.infotreco.model;

import java.util.List;
import com.infotreco.model.Paciente;
import com.infotreco.repository.PacienteDAO;

import javax.swing.table.AbstractTableModel;

public class PacienteModel extends AbstractTableModel {

	public String[] colunas = { "Código", "Nome", "Telefone", "Endereço", "Data de Nascimento", "CPF" };
	
	public List<Paciente> pacientes;

	public PacienteModel(List<Paciente> pacientes) {
		this.pacientes = pacientes;
	}

	@Override
	public int getColumnCount() {
		return colunas.length;
	}

	@Override
	public int getRowCount() {
		return pacientes.size();
	}

	@Override
	public Object getValueAt(int linha, int coluna) {
		Paciente paciente = pacientes.get(linha);
		
		PacienteDAO pacienteDAO = new PacienteDAO();

		switch (coluna) {
		case 0:
			return paciente.getIdPaciente();

		case 1:
			return paciente.getNomePaciente();
			
		case 2:
			return paciente.getTelPaciente();
			
		case 3:
			return paciente.getEnderecoPaciente();
			
		case 4:
			return pacienteDAO.transformarDataParaString(paciente.getDataNascimentoPaciente());
			
		case 5:
			return paciente.getCPFPaciente();
		}

		return null;
	}

	public Object getValueAt(int linha) {
		return pacientes.get(linha);
	}

	@Override
	public String getColumnName(int coluna) {
		switch(coluna) {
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
		}
		
		return null;
	}

}
