package com.infotreco.model;


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;


@Entity
public class Consulta {

    @Id //INDICA QUE É UMA CHAVE PRIMARIA
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    ////////////////////ATRIBUTOS DA CONSULTA////////////////////
    private Long idConsulta;

    private String dataConsulta;
    private String horaConsulta;
    private String nomePaciente;
    private String nomeDentista;

    ////////////////////CONSTRUTOR CONSULTA////////////////////
    public Consulta() {

    }
    
    ////////////////////METODOS DO CONSULTA////////////////////
    ////////////////////GET E SET DATA DA CONSULTA////////////////////
    public String getDataConsulta() {
        return dataConsulta;
    }

    public void setDataConsulta(String dataConsulta) {
        this.dataConsulta = dataConsulta;
    }
    
    ////////////////////GET E SET HORA DA CONSULTA////////////////////
    public String getHoraConsulta() {
        return horaConsulta;
    }

    public void setHoraConsuta(String horaConsulta) {
        this.horaConsulta = horaConsulta;
    }
    
    ////////////////////GET E SET NOME DO PACIENTE////////////////////
    public String getNomePaciente() {
        return nomePaciente;
    }

    public void setNomePaciente(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    ////////////////////GET E SET NOME DO DENTISTA////////////////////
    public String getNomeDentista() {
        return nomeDentista;
    }

    public void setNomeDentista(String nomeDentista) {
        this.nomeDentista = nomeDentista;
    }

    ////////////////////GET E SET IDCONSULTA////////////////////
    public Long getIdConsulta() {
        return idConsulta;
    }

    public void setIdConsulta(Long idConsulta) {
        this.idConsulta = idConsulta;
    }

}
