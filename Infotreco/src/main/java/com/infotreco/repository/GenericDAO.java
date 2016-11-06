package com.infotreco.repository;

import java.util.List;


import javax.swing.JOptionPane;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

public abstract class GenericDAO<Generic> implements DAO<Generic> {

	private Class classe;
	private List usuario;

	public GenericDAO(Class classe) {
		this.classe = classe;
	}

	SessionFactory getSession() {
		return new Configuration().configure().buildSessionFactory();
	}

	//////////////////// SALVAR INFORMAÇÕES NO BANCO////////////////////
	public boolean salvar(Generic generic) {
		Session sessao = null;

		try {
			sessao = getSession().openSession();
			sessao.beginTransaction();

			sessao.save(generic);
			sessao.getTransaction().commit();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return false;
		} finally {
			sessao.close();
		}
		return true;
	}

	/////////// ALTERAR AS INFORMAÇÕES /////////////////
	public boolean alterar(Generic generic) {
		Session sessao = null;

		try {
			sessao = getSession().openSession();
			sessao.beginTransaction();

			sessao.update(generic);
			sessao.getTransaction().commit();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return false;
		} finally {
			sessao.close();
		}
		return true;
	}

	//////////////////// EXCLUIR INFORMAÇÕES DO BANCO////////////////////
	public boolean remover(Generic generic) {
		Session sessao = null;

		try {
			sessao = getSession().openSession();
			sessao.beginTransaction();

			sessao.delete(generic);
			sessao.getTransaction().commit();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return false;
		} finally {
			sessao.close();
		}
		return true;
	}

	//////////////////// LISTAR INFORMAÇÕES DO BANCO////////////////////
	public List<Generic> listar() {
		List<Generic> lista = null;
		Session sessao = null;

		try {
			sessao = getSession().openSession();
			lista = sessao.createCriteria(classe).list();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, e.getMessage());
			return null;
		}
		return lista;
	}

	//////////////////// SELECIONAR OBJETO////////////////////
	public List<Generic> selecionar(String campo, Object valor) {
		List<Generic> lista = null;
		Session sessao = null;

		try {
			sessao = getSession().openSession();
			lista = sessao.createCriteria(classe).add(Restrictions.eq(campo, valor)).list();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, e.getMessage());
			return null;
		} finally {
			sessao.close();
		}
		return lista;
	}

	/////////// BUSCAR AS INFORMAÇÕES /////////////////
	/*public void buscaInfo(Generic generic) {
		Session sessao = null;

		try {
			sessao = getSession().openSession();
			sessao.beginTransaction();

			sessao.createSQLQuery("SELECT * FROM USUARIO");
			sessao.getTransaction().commit();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		} finally {
			sessao.close();
		}
	}*/

	/////////////// BUSCA
	/*public List<Generic> BuscaNomeUsuario(String nome) {
		Session sessao = null;

		try {
			sessao = getSession().openSession();
			sessao.beginTransaction();

			String tfBuscar = null;
			
			sessao.createSQLQuery(
					"SELECT u FROM Usuario u WHERE u.nomeUsuario LIKE '%" + tfBuscar + "%' ORDER BY u.nomeUsuario");
			sessao.getTransaction().commit();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		} finally {
			sessao.close();
		}
		return usuario;
	}*/

}
