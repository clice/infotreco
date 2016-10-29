package com.infotreco.repository;


import com.infotreco.model.Consulta;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;


public class ConsultaDAO {
    
    public EntityManager getEM() {
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("ProjetoClinica");
        return factory.createEntityManager();
    }

    ////////////////////MÉTODO PARA SALVAR OU ALTERAR AS INFORMAÇÕES DO DENTISTA////////////////////
    public Consulta salvar(Consulta consulta) throws Exception {
        EntityManager em = getEM();

        try {
            em.getTransaction().begin();

            //CASO O ID AINDA SEJA VAZIO, CRIAR NOVO CONSULTA
            if (consulta.getIdConsulta() == null) {
                em.persist(consulta); //PREPARA UM INSERT
            }
            //CASO NÃO SEJA, PREPARAR UPDATE
            else {
                em.merge(consulta); //PREPARA UM UPDATE
            }
            
            em.getTransaction().commit(); //COMETE A AÇÃO DE INSERT ou UPDATE
        } catch (Exception e) {
            em.getTransaction().rollback(); //DESFAZ A TRANSAÇÃO
        } finally {
            em.close(); //FECHA A CONEXÃO
        }
        
        return consulta;
    }
    
    ////////////////////METODO PARA REMOVER AS INFORMAÇÕES DO CONSULTA////////////////////
    public void remove(Long id) throws Exception {
        EntityManager em = getEM();

        //ENCONTRAR DENTISTA ESCOLHIDO A PARTIR DO ID
         Consulta consulta = em.find(Consulta.class, id);

        //REMOVER DENTISTA ESCOLHIDO
        try {
            em.getTransaction().begin();
            em.remove(consulta);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
    
    ////////////////////METODO PARA PEGAR O ID DO DENTISTA////////////////////
    public Consulta listaConsultaID(Long id) {
        EntityManager em = getEM();
        return em.find(Consulta.class, id);
    }
    
    ////////////////////METODO PARA LISTAR OS DENTISTAS SALVOS////////////////////
    public List<Consulta> listaConsultas() {
        EntityManager em = getEM();

        //LISTAR OS DENTISTAS JÁ CADASTRADOS NO BANCO 
        try {
            List Consulta = em.createQuery("SELECT c FROM Consulta c").getResultList();
            return Consulta;
        } finally {
            em.close();
        }
    } 
    
    public List<Consulta> listaConsultasPaciente(String nome) {
        EntityManager em = getEM();

        //LISTAR OS DENTISTAS JÁ CADASTRADOS NO BANCO 
        try {
            List Consulta = em.createQuery("SELECT c FROM Consulta c Where c.nomePaciente like '%"+nome+"%' ORDER BY c.nomePaciente ").getResultList();
            return Consulta;
        } finally {
            em.close();
        }
    } 
    
    public List<Consulta> listaConsultasDentista(String nome) {
        EntityManager em = getEM();

        //LISTAR OS DENTISTAS JÁ CADASTRADOS NO BANCO 
        try {
            List Consulta = em.createQuery("SELECT c FROM Consulta c Where c.nomeDentista like '%"+nome+"%'ORDER BY c.nomeDentista").getResultList();
            return Consulta;
        } finally {
            em.close();
        }
    } 
    
    public List<Consulta> listaConsultasDatas(String nome) {
        EntityManager em = getEM();

        //LISTAR OS DENTISTAS JÁ CADASTRADOS NO BANCO 
        try {
            List Consulta = em.createQuery("SELECT c FROM Consulta c Where c.dataConsulta like '%"+nome+"%'ORDER BY c.dataConsulta").getResultList();
            return Consulta;
        } finally {
            em.close();
        }
    } 
    
}
