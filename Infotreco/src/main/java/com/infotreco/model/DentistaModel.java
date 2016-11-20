package com.infotreco.model;

import java.util.List;
import com.infotreco.model.Dentista;
import javax.swing.table.AbstractTableModel;

public class DentistaModel extends AbstractTableModel {

	public String[] colunas = { "Código", "Nome", "Categoria", "Telefone" };

	public List<Dentista> dentistas;

	public DentistaModel(List<Dentista> dentistas) {
		this.dentistas = dentistas;
	}

	@Override
	public int getColumnCount() {
		return colunas.length;
	}

	@Override
	public int getRowCount() {
		return dentistas.size();
	}

	@Override
	public Object getValueAt(int linha, int coluna) {
		Dentista dentista = dentistas.get(linha);

		switch (coluna) {
		case 0:
			return dentista.getIdDentista();
			
		case 1: 
			return dentista.getNomeDentista();
			
		case 2: 
			return dentista.getCategoriaDentista();
			
		case 3: 
			return dentista.getTelDentista();
		}

		return null;
	}

	public Object getValueAt(int linha) {
		return dentistas.get(linha);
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
		}
		
		return null;
	}

}
