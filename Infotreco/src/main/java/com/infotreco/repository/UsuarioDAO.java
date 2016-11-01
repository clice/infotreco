package com.infotreco.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.mapping.List;
import org.hibernate.sql.ordering.antlr.Factory;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;
 

import com.infotreco.model.Usuario;

public class UsuarioDAO extends GenericDAO<Usuario> {
	   
	     /*   private EntityManagerFactory factory = Persistence
	                    .createEntityManagerFactory("usuarios");
	        private EntityManager em = factory.createEntityManager();
	   
	        public Usuario getUsuario(String nomeUsuario, String senha) {
	   
	              try {
	                    Usuario usuario = (Usuario) em
	                               .createQuery(
	                                           "SELECT u from Usuario u where u.nomeUsuario = :name and u.senha = :senha")
	                               .setParameter("name", nomeUsuario)
	                               .setParameter("senha", senha).getSingleResult();
	   
	                    return usuario;
	              } catch (NoResultException e) {
	                    return null;
	              }
	        }
	   
	      public boolean inserirUsuario(Usuario usuario) {
	              try {
	                    em.persist(usuario);
	                    return true;
	              } catch (Exception e) {
	                    e.printStackTrace();
	                    return false;
	              }
	        }
	        
	        public boolean deletarUsuario(Usuario usuario) {
	              try {
	                    em.remove(usuario);
	                    return true;
	              } catch (Exception e) {
	                    e.printStackTrace();
	                    return false;
	              }
	        }
	   
	  }
	
	
}
	
	/*public Usuario LoginUsuario(Usuario usuario) throws Exception {
		Usuario us = null;

		try {
			session = HibernateUtil.getSessionFactory().openSession();
			String hql = "FROM Usuario WHERE nombre = '" + usuario.getNombre()
					+ "' and clave = '" + usuario.getClave() + "'";
			Query query = session.createQuery(hql);

			if (!query.list().isEmpty()) {
				us = (Usuario) query.list().get(0);
			}

		} catch (Exception e) {
			throw e;
		}

		return us;
	}
	
	/*public Usuario LoginUsuario(String login, String senha){
		//Inicia Conexao
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		session.beginTransaction();
		//Puxa os Dados do Banco
		Usuario s = (Usuario)session.load(Usuario.class,login);
		s.setLogin(senha);
		s.setSenha(login);
		//Fecha Conexao
		session.beginTransaction().commit();
		//Retorna os Dados
		return s;
		};
	
	
	/*public UsuarioDAO get(String tfLoginUsuario) {

		UsuarioDAO us = null;
	    SessionFactory sf = null;
	    Session session1 = null;
	    try {
	        sf = new Configuration().configure("/hibernate.cfg.xml").buildSessionFactory();
	        session1 = sf.openSession();
	        Transaction tx = session1.beginTransaction();

	        us = (UsuarioDAO) session1.get(UsuarioDAO.class, tfLoginUsuario); // line 64
	        tx.commit();
	        session1.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        sf.close();
	    }
	    return us;
*/
	/*public void login() {
		/*Session session = null;

		try {
			session = getSession().openSession();
			session.beginTransaction();
			session.getTransaction().commit();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return false;
		} finally {
			session.close();
		}
		return true;*/
	
	/*

	
	 SessionFactory getSession() { return new
	 Configuration().configure().buildSessionFactory(); }
	 

	//////////////////// METODO PARA LOGIN DO USUARIO////////////////////
	
	  public boolean LoginUsuario(Usuario usuario) { Session session = null;
	  
	  try {
	  
	  }
	  return true; }
	 
	  Session sess = factory.openSession();
	  Transaction tx;
	  
	  try {
	      tx = sess.beginTransaction();
	      //do some work
	      ...
	      tx.commit();
	  }
	  catch (Exception e) {
	      if (tx!=null) tx.rollback();
	      throw e;
	  }
	  finally {
	      sess.close();
	  }
*/

	/*
	 
	 //BUSCAR DENTISTAS PELO NOME INFORMADO try { List Usuario =
	  em.createQuery("SELECT u FROM Usuario u WHERE u.loginUsuario LIKE '" +
	  login + "' AND u.senhaUsuario LIKE '" + senha + "'").getResultList();
	  return Usuario; } finally { em.close(); } }
	 

	
	  public boolean salvar(Generic generic) { Session session = null; * try {
	  session = getSession().openSession(); session.beginTransaction();
	  session.save(generic); session.getTransaction().commit(); } catch
	  (Exception e) { System.out.println(e.getMessage()); return false; }
	  finally { session.close(); } return true; }
	 
*/
}
