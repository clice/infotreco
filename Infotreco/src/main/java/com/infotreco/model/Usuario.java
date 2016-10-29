package com.infotreco.model;


import java.util.Date;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;


public class Usuario{
    
    @Id //INDICA QUE É UMA CHAVE PRIMARIA
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    ////////////////////ATRIBUTOS DO USUARIO////////////////////
    private Long idUsuario;
    private String nomeUsuario;

    @Temporal(TemporalType.DATE)
    private Date dataNascimentoUsuario;
    private String enderecoUsuario;
    private String ufUsuario;
    private String telUsuario;
    private String cidadeUsuario;
    private String bairroUsuario;
    private String cepUsuario;
    private String cpfUsuario;
    private String sexoUsuario;
    private String loginUsuario;
    private String senhaUsuario;
    private String confirmaSenhaUsuario;

    public Usuario() {
        
    }
    
    ////////////////////METODOS DO USUARIO////////////////////
    ////////////////////GET E SET IDUSUARIO////////////////////
    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    ////////////////////GET E SET NOMEUSUARIO////////////////////
    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }
    
    ////////////////////GET E SET DATANASCIMENTOUSUARIO////////////////////
    public Date getDataNascimentoUsuario() {
        return dataNascimentoUsuario;
    }

    public void setDataNascimentoUsuario(Date dataNascimentoUsuario) {
        this.dataNascimentoUsuario = dataNascimentoUsuario;
    }
    
    ////////////////////GET E SET ENDERECOUSUARIO////////////////////
    public String getEnderecoUsuario() {
        return enderecoUsuario;
    }

    public void setEnderecoUsuario(String enderecoUsuario) {
        this.enderecoUsuario = enderecoUsuario;
    }
    
    ////////////////////GET E SET TELUSUARIO////////////////////
    public String getTelUsuario() {
        return telUsuario;
    }

    public void setTelUsuario(String telUsuario) {
        this.telUsuario = telUsuario;
    }
    
    ////////////////////GET E SET CIDADEUSUARIO////////////////////
    public String getCidadeUsuario() {
        return cidadeUsuario;
    }

    public void setCidadeUsuario(String cidadeUsuario) {
        this.cidadeUsuario = cidadeUsuario;
    }
    
    ////////////////////GET E SET BAIRROUSUARIO////////////////////
    public String getBairroUsuario() {
        return bairroUsuario;
    }

    public void setBairroUsuario(String bairroUsuario) {
        this.bairroUsuario = bairroUsuario;
    }
    
    ////////////////////GET E SET CEPUSUARIO////////////////////
    public String getCepUsuario() {
        return cepUsuario;
    }

    public void setCepUsuario(String cepUsuario) {
        this.cepUsuario = cepUsuario;
    }
    
    ////////////////////GET E SET CPFUSUARIO////////////////////
    public String getCpfUsuario() {
        return cpfUsuario;
    }

    public void setCpfUsuario(String cpfUsuario) {
        this.cpfUsuario = cpfUsuario;
    }
    
    ////////////////////GET E SET SEXOUSUARIO////////////////////
    public String getSexoUsuario() {
        return sexoUsuario;
    }

    public void setSexoUsuario(String sexoUsuario) {
        this.sexoUsuario = sexoUsuario;
    }
    
    ////////////////////GET E SET LOGINUSUARIO////////////////////
    public String getLoginUsuario() {
        return loginUsuario;
    }

    public void setLoginUsuario(String loginUsuario) {
        this.loginUsuario = loginUsuario;
    }
    
    ////////////////////GET E SET SENHAUSUARIO////////////////////
    public String getSenhaUsuario() {
        return senhaUsuario;
    }

    public void setSenhaUsuario(String senhaUsuario) {
        this.senhaUsuario = senhaUsuario;
    }
    
    ////////////////////GET E SET CONFIRMARSENHAUSUARIO////////////////////
    public String getConfirmaSenhaUsuario() {
        return confirmaSenhaUsuario;
    }

    public void setConfirmaSenhaUsuario(String confirmaSenhaUsuario) {
        this.confirmaSenhaUsuario = confirmaSenhaUsuario;
    }
    ////////////////////GET E SET UF USUARIO////////////////////

    public String getUfUsuario() {
        return ufUsuario;
    }

    public void setUfUsuario(String ufUsuario) {
        this.ufUsuario = ufUsuario;
    }
    
    
}
