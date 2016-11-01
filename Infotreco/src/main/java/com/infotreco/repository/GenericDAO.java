package com.infotreco.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class GenericDAO<Generic> implements DAO<Generic> {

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
