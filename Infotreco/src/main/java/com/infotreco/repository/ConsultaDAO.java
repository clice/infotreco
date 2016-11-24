package com.infotreco.repository;

import java.util.Date;
import java.util.List;

import javax.swing.JOptionPane;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;

import com.infotreco.model.Consulta;

public class ConsultaDAO extends GenericDAO<Consulta> {

	public ConsultaDAO() {
		super(Consulta.class);
	}

	public boolean salvar(Consulta c) {
		if (c.getIdConsulta() == null) {
			return super.salvar(c);
		} else {
			return super.alterar(c);
		}
	}

	public List<Consulta> verificarConsulta(Date data, Date hora) {
		List<Consulta> lista = null;
		Session sessao = null;
		
		try {
			sessao = getSession().openSession();
			lista = sessao.createCriteria(Consulta.class).add(Restrictions.eq("dataConsulta", data)).
					add(Restrictions.eq("horaConsulta", hora)).list();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, e.getMessage());
			return null;
		} finally {
			sessao.close();
		}
		
		return lista;
	}

}
