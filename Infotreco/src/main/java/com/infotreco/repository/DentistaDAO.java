package com.infotreco.repository;

import com.infotreco.model.Dentista;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class DentistaDAO {

	public EntityManager getEM() {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("ProjetoClinica");
		return factory.createEntityManager();
	}

	//////////////////// MÉTODO PARA SALVAR OU ALTERAR AS INFORMAÇÕES DO
	//////////////////// DENTISTA////////////////////
	public Dentista salvar(Dentista dentista) throws Exception {
		EntityManager em = getEM();

		try {
			em.getTransaction().begin();

			// CASO O ID AINDA SEJA VAZIO, CRIAR NOVO DENTISTA
			if (dentista.getIdDentista() == null) {
				em.persist(dentista); // PREPARA UM INSERT
			}
			// CASO NÃO SEJA, PREPARAR UPDATE
			else {
				em.merge(dentista); // PREPARA UM UPDATE
			}

			em.getTransaction().commit(); // COMETE A AÇÃO DE INSERT ou UPDATE
		} catch (Exception e) {
			em.getTransaction().rollback(); // DESFAZ A TRANSAÇÃO
		} finally {
			em.close(); // FECHA A CONEXÃO
		}

		return dentista;
	}

	//////////////////// METODO PARA REMOVER AS INFORMAÇÕES DO
	//////////////////// DENTISTA////////////////////
	public void remove(Long id) throws Exception {
		EntityManager em = getEM();

		// ENCONTRAR DENTISTA ESCOLHIDO A PARTIR DO ID
		Dentista dentista = em.find(Dentista.class, id);

		// REMOVER DENTISTA ESCOLHIDO
		try {
			em.getTransaction().begin();
			em.remove(dentista);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}

	//////////////////// METODO PARA PEGAR O ID DO DENTISTA////////////////////
	public Dentista listaDentistaID(Long id) {
		EntityManager em = getEM();
		return em.find(Dentista.class, id);
	}

	//////////////////// METODO PARA LISTAR OS DENTISTAS
	//////////////////// SALVOS////////////////////
	public List<Dentista> listaDentistas() {
		EntityManager em = getEM();

		// LISTAR OS DENTISTAS JÁ CADASTRADOS NO BANCO
		try {
			List Dentista = em.createQuery("SELECT d FROM Dentista d").getResultList();
			return Dentista;
		} finally {
			em.close();
		}
	}

	//////////////////// METODO PARA BUSCAR PACIENTES POR
	//////////////////// NOME////////////////////
	public List<Dentista> BuscaNomeDentistas(String nome) {
		EntityManager em = getEM();

		// BUSCAR DENTISTAS PELO NOME INFORMADO
		try {
			List Dentista = em.createQuery(
					"SELECT d FROM Dentista d WHERE d.nomeDentista LIKE '%" + nome + "%' ORDER BY d.nomeDentista")
					.getResultList();
			return Dentista;
		} finally {
			em.close();
		}
	}

}
