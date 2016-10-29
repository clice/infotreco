package com.infotreco.repository;


import com.infotreco.model.Paciente;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;


public class PacienteDAO {

public EntityManager getEM() {
EntityManagerFactory factory = Persistence.createEntityManagerFactory("ProjetoClinica");
return factory.createEntityManager();
}

////////////////////MÉTODO PARA SALVAR OU ALTERAR AS INFORMAÇÕES DO PACIENTE////////////////////
public Paciente salvar(Paciente paciente) throws Exception {
EntityManager em = getEM();

try {
em.getTransaction().begin();

//CASO O ID AINDA SEJA VAZIO, CRIAR NOVO PACIENTE
if (paciente.getIdPaciente()== null) {
em.persist(paciente); //PREPARA UM INSERT
}
//CASO NÃO SEJA, PREPARAR UPDATE
else {
em.merge(paciente); //PREPARA UM UPDATE
}

em.getTransaction().commit(); //COMETE A AÇÃO DE INSERT ou UPDATE
} catch (Exception e) {
em.getTransaction().rollback(); //DESFAZ A TRANSAÇÃO
} finally {
em.close(); //FECHA A CONEXÃO
}

return paciente;
}

////////////////////METODO PARA REMOVER AS INFORMAÇÕES DO PACIENTE////////////////////
public void remove(Long id) throws Exception {
EntityManager em = getEM();

//ENCONTRAR PACIENTE ESCOLHIDO A PARTIR DO ID
Paciente paciente = em.find(Paciente.class, id);

//REMOVER PACIENTE ESCOLHIDO
try {
em.getTransaction().begin();
em.remove(paciente);
em.getTransaction().commit();
} finally {
em.close();
}
}

////////////////////METODO PARA PEGAR O ID DO PACIENTE////////////////////
public Paciente listaPacienteID(Long id) {
EntityManager em = getEM();
return em.find(Paciente.class, id);
}

////////////////////METODO PARA LISTAR OS PACIENTES SALVOS////////////////////
public List<Paciente> listaPacientes() {
EntityManager em = getEM();

//LISTAR OS PACIENTES JÁ CADASTRADOS NO BANCO 
try {
List Paciente = em.createQuery("SELECT p FROM Paciente p").getResultList();
return Paciente;
} finally {
em.close();
}
}

////////////////////METODO PARA BUSCAR PACIENTES POR NOME////////////////////
public List<Paciente> BuscaNomePacientes(String nome) {
EntityManager em = getEM();

//BUSCAR PACIENTE PELO NOME INFORMADO
try {
List Paciente = em.createQuery("SELECT p FROM Paciente p WHERE p.nomePaciente LIKE '%" + nome + "%' ORDER BY p.nomePaciente").getResultList();
return Paciente;
} finally {
em.close();
}
}

}
