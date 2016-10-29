package com.infotreco.repository;


import com.infotreco.model.Usuario;
import java.sql.*;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class UsuarioDAO {

    public EntityManager getEM() {
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("ProjetoClinica");
        return factory.createEntityManager();
    }



    ////////////////////MÉTODO PARA SALVAR OU ALTERAR AS INFORMAÇÕES DO USUARIO////////////////////
    public Usuario salvar(Usuario usuario) throws Exception {
        EntityManager em = getEM();

        try {
            em.getTransaction().begin();

            //CASO O ID AINDA SEJA VAZIO, CRIAR NOVO USUARIO
            if (usuario.getIdUsuario() == null) {
                em.persist(usuario); //PREPARA UM INSERT
            } //CASO NÃO SEJA, PREPARAR UPDATE
            else {
                em.merge(usuario); //PREPARA UM UPDATE
            }

            em.getTransaction().commit(); //COMETE A AÇÃO DE INSERT ou UPDATE
        } catch (Exception e) {
            em.getTransaction().rollback(); //DESFAZ A TRANSAÇÃO
        } finally {
            em.close(); //FECHA A CONEXÃO
        }

        return usuario;
    }

    ////////////////////METODO PARA REMOVER AS INFORMAÇÕES DO USUARIO////////////////////
    public void remove(Long id) throws Exception {
        EntityManager em = getEM();

        //ENCONTRAR USUARIO ESCOLHIDO A PARTIR DO ID
        Usuario usuario = em.find(Usuario.class, id);

        //REMOVER USUARIO ESCOLHIDO
        try {
            em.getTransaction().begin();
            em.remove(usuario);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    ////////////////////METODO PARA PEGAR O ID DO USUARIO////////////////////
    public Usuario listaUsuarioID(Long id) {
        EntityManager em = getEM();

        return em.find(Usuario.class, id);
    }

    ////////////////////METODO PARA LISTAR OS USUARIO SALVOS////////////////////
    public List<Usuario> listaUsuario() {
        EntityManager em = getEM();

        //LISTAR OS USUARIO JÁ CADASTRADOS NO BANCO 
        try {
            List Dentista = em.createQuery("SELECT u FROM Usuario u").getResultList();
            return Dentista;
        } finally {
            em.close();
        }
    }

    ////////////////////METODO PARA BUSCAR USUARIO POR NOME////////////////////
    public List<Usuario> BuscaNomeUsuario(String nome) {
        EntityManager em = getEM();

        //BUSCAR DENTISTAS PELO NOME INFORMADO
        try {
            List Usuario = em.createQuery("SELECT u FROM Usuario u WHERE u.nomeUsuario LIKE '%" + nome + "%' ORDER BY u.nomeUsuario").getResultList();
            return Usuario;
        } finally {
            em.close();
        }
    }
    
    ////////////////////METODO PARA LOGIN DO USUARIO////////////////////
    public List<Usuario> LoginUsuario(String login, String senha) {
        EntityManager em = getEM();

        //BUSCAR DENTISTAS PELO NOME INFORMADO
        try {
            List Usuario = em.createQuery("SELECT u FROM Usuario u WHERE u.loginUsuario LIKE '" + login + "' AND u.senhaUsuario LIKE '" + senha + "'").getResultList();
            return Usuario;
        } finally {
            em.close();
        }
    }
    
    /*
    public static void main(String[] args) {
        FabricaDeConexao fab = new FabricaDeConexao();
        fab.abrirConexao();
    }*/

    public void LoginUsuario(JTextField ctLoginUsuario, JPasswordField pwSenhaUsuario) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}

