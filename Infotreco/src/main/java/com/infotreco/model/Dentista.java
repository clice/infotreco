package com.infotreco.model;


import java.util.Date;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;


public class Dentista {

   @Id //INDICA QUE É UMA CHAVE PRIMARIA
   @GeneratedValue(strategy = GenerationType.IDENTITY)

   ////////////////////ATRIBUTOS DO DENTISTA////////////////////
   private Long idDentista;
   private String nomeDentista;

   @Temporal(TemporalType.DATE)
   private Date dataNascimentoDentista;
   private String enderecoDentista;
   private String telDentista;
   private String ufDentista;
   private String cidadeDentista;
   private String bairroDentista;
   private String cepDentista;
   private String cpfDentista;
   private String sexoDentista;
   private String croDentista;
   private String estadoCRODentista;
   private String categoriaDentista;
   private String emailDentista;
   //private char senhaDentista;
   //private char confirmaSenhaDentista;
   private String estadoCivil;

//   @OneToMany(cascade = CascadeType.ALL, mappedBy = "dentista")
//   @JoinColumn(name = "idDentista")
//   private List<Paciente> pacientes;
   ////////////////////CONSTRUTOR DENTISTA////////////////////
   public Dentista() {

   }

   ////////////////////METODOS DO DENTISTA////////////////////
   ////////////////////GET E SET IDDENTISTA////////////////////
   public Long getIdDentista() {
       return idDentista;
   }

   public void setIdDentista(Long idDentista) {
       this.idDentista = idDentista;
   }

   ////////////////////GET E SET NOME DENTISTA////////////////////
   public String getNomeDentista() {
       return nomeDentista;
   }

   public void setNomeDentista(String nomeDentista) {
       this.nomeDentista = nomeDentista;
   }

   ////////////////////GET E SET DATANASCIMENTO DENTISTA////////////////////
   public Date getDataNascimentoDentista() {
       return dataNascimentoDentista;
   }

   public void setDataNascimentoDentista(Date dataNascimentoDentista) {
       this.dataNascimentoDentista = dataNascimentoDentista;
   }

   ////////////////////GET E SET ENDCLINICA DENTISTA////////////////////
   public String getEnderecoDentista() {
       return enderecoDentista;
   }

   public void setEnderecoDentista(String enderecoDentista) {
       this.enderecoDentista = enderecoDentista;
   }

   ////////////////////GET E SET TEL DENTISTA////////////////////
   public String getTelDentista() {
       return telDentista;
   }

   public void setTelDentista(String telDentista) {
       this.telDentista = telDentista;
   }

   ////////////////////GET E SET CIDADE DENTISTA////////////////////
   public String getCidadeDentista() {
       return cidadeDentista;
   }

   public void setCidadeDentista(String cidadeDentista) {
       this.cidadeDentista = cidadeDentista;
   }

   ////////////////////GET E SET BAIRRO DENTISTA////////////////////
   public String getBairroDentista() {
       return bairroDentista;
   }

   public void setBairroDentista(String bairroDentista) {
       this.bairroDentista = bairroDentista;
   }

   ////////////////////GET E SET CEP DENTISTA////////////////////
   public String getCepDentista() {
       return cepDentista;
   }

   public void setCepDentista(String cepDentista) {
       this.cepDentista = cepDentista;
   }

   ////////////////////GET E SET CPF DENTISTA////////////////////
   public void setCpfDentista(String cpfDentista) {
       this.cpfDentista = cpfDentista;
   }

   public String getCpfDentista() {
       return cpfDentista;
   }

   ////////////////////GET E SET SEXO DENTISTA////////////////////
   public String getSexoDentista() {
       return sexoDentista;
   }

   public void setSexoDentista(String sexoDentista) {
       this.sexoDentista = sexoDentista;
   }

   ////////////////////GET E SET CRO DENTISTA////////////////////
   public String getCroDentista() {
       return croDentista;
   }

   public void setCroDentista(String croDentista) {
       this.croDentista = croDentista;
   }

   ////////////////////GET E SET EMAIL DENTISTA////////////////////
   public String getEmailDentista() {
       return emailDentista;
   }

   public void setEmailDentista(String emailDentista) {
       this.emailDentista = emailDentista;
   }

   /*
   ////////////////////GET E SET SENHA DENTISTA////////////////////
   public char getSenhaDentista() {
       return senhaDentista;
   }

   public void setSenhaDentista(char senhaDentista) {
       this.senhaDentista = senhaDentista;
   }
    */
   ////////////////////GET E SET LIST DENTISTA////////////////////
//   public List<Paciente> getPaciente() {;
//       return pacientes;
//   }
//
//   public void setPaciente(List<Paciente> pacientes) {
//       this.pacientes = pacientes;
//   }
   ////////////////////GET E SET Estado Civil////////////////////
   public String getEstadoCivil() {
       return estadoCivil;
   }

   public void setEstadoCivil(String estadoCivil) {
       this.estadoCivil = estadoCivil;
   }

   ////////////////////GET E SET ESTADO CRO DENTISTA////////////////////
   public String getEstadoCRODentista() {
       return estadoCRODentista;
   }

   public void setEstadoCRODentista(String estadoCRODentista) {
       this.estadoCRODentista = estadoCRODentista;
   }

   ////////////////////GET E SET CATEGORIA DENTISTA////////////////////
   public String getCategoriaDentista() {
       return categoriaDentista;
   }

   public void setCategoriaDentista(String categoriaDentista) {
       this.categoriaDentista = categoriaDentista;
   }

   ////////////////////GET E SET CONFIRMA SENHA DENTISTA////////////////////
   /*public char getConfirmaSenhaDentista() {
       return confirmaSenhaDentista;
   }

   public void setConfirmaSenhaDentista(char confirmaSenhaDentista) {
       this.confirmaSenhaDentista = confirmaSenhaDentista;
   }    
    */
   ////////////////////GET E SET UF DENTISTA////////////////////
   public String getUfDentista() {
       return ufDentista;
   }

   public void setUfDentista(String ufDentista) {
       this.ufDentista = ufDentista;
   }

}
