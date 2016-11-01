package com.infotreco.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public abstract class GenericDAO<Generic> implements DAO<Generic> {
	
	private Class classe;
	
	public GenericDAO(Class classe){
		this.classe = classe;
	}
	
	public List<Generic> listar(){
		List<Generic> lista = null;
		Session sessao = null;
		try{
			sessao = getSession().openSession();
			lista = sessao.createCriteria(classe).list();
		} catch (Exception e) {
			// TODO: handle exception
		}
		return lista;
	}

	SessionFactory getSession() {
		return new Configuration().configure().buildSessionFactory();
	}

	public boolean salvar(Generic generic) {
		Session session = null;

		try {
			session = getSession().openSession();
			session.beginTransaction();
			session.save(generic);
			session.getTransaction().commit();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return false;
		} finally {
			session.close();
		}
		return true;
	}

}
