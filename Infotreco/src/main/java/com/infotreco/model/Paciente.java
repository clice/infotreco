package com.infotreco.model;



import java.util.Date;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;


public class Paciente {

@Id //INDICA QUE É UMA CHAVE PRIMARIA
@GeneratedValue(strategy = GenerationType.IDENTITY)

////////////////////ATRIBUTOS DO PACIENTE////////////////////
private Long idPaciente;
private String nomePaciente;

@Temporal(TemporalType.DATE)
private Date dataNascimentoPaciente;
private String numeroProntuario;
private String enderecoPaciente;
private String telPaciente;
private String ufPaciente;
private String cidadePaciente;
private String bairroPaciente;
private String cepPaciente;
private String cpfPaciente;
private String emailPaciente;
private String estadoCivilPaciente;
private String sexoPaciente;

// @ManyToOne(cascade = CascadeType.ALL)
//private Paciente paciente;

////////////////////CONSTRUTOR PACIENTE////////////////////
public Paciente() {

}

////////////////////METODOS DO DENTISTA////////////////////
////////////////////GET E SET PACIENTE////////////////////
/*public void setPaciente(Paciente paciente) {
this.paciente = paciente;
}

public Paciente getPaciente() {
return paciente;
}*/

////////////////////GET E SET IDPACIENTE////////////////////
public Long getIdPaciente() {
return idPaciente;
}

public void setIdPaciente(Long idPaciente) {
this.idPaciente = idPaciente;
}

////////////////////GET E SET NOMEPACIENTE////////////////////
public String getNomePaciente() {
return nomePaciente;
}

public void setNomePaciente(String nomePaciente) {
this.nomePaciente = nomePaciente;
}

////////////////////GET E SET DATANASCIMENTOPACIENTE////////////////////
public Date getDataNascimentoPaciente() {
return dataNascimentoPaciente;
}

public void setDataNascimentoPaciente(Date dataNascimentoPaciente) {
this.dataNascimentoPaciente = dataNascimentoPaciente;
}

////////////////////GET E SET ENDERECOPACIENTE////////////////////
public String getEnderecoPaciente() {
return enderecoPaciente;
}

public void setEnderecoPaciente(String enderecoPaciente) {
this.enderecoPaciente = enderecoPaciente;
}

////////////////////GET E SET TELPACIENTE////////////////////
public String getTelPaciente() {
return telPaciente;
}

public void setTelPaciente(String telPaciente) {
this.telPaciente = telPaciente;
}

////////////////////GET E SET UFPACIENTE////////////////////
public String getUfPaciente() {
return ufPaciente;
}

public void setUfPaciente(String ufPaciente) {
this.ufPaciente = ufPaciente;
}

////////////////////GET E SET CIDADEPACIENTE////////////////////
public String getCidadePaciente() {
return cidadePaciente;
}

public void setCidadePaciente(String cidadePaciente) {
this.cidadePaciente = cidadePaciente;
}

////////////////////GET E SET BAIRROPACIENTE////////////////////
public String getBairroPaciente() {
return bairroPaciente;
}

public void setBairroPaciente(String bairroPaciente) {
this.bairroPaciente = bairroPaciente;
}

////////////////////GET E SET CEPPACIENTE////////////////////
public String getCepPaciente() {
return cepPaciente;
}

public void setCepPaciente(String cepPaciente) {
this.cepPaciente = cepPaciente;
}

////////////////////GET E SET CPFPACIENTE////////////////////
public String getCpfPaciente() {
return cpfPaciente;
}

public void setCpfPaciente(String cpfPaciente) {
this.cpfPaciente = cpfPaciente;
}

////////////////////GET E SET EMAILPACIENTE////////////////////
public String getEmailPaciente() {
return emailPaciente;
}

public void setEmailPaciente(String emailPaciente) {
this.emailPaciente = emailPaciente;
}

////////////////////GET E SET NUMEROPRONTUARIO////////////////////
public String getNumeroProntuario() {
return numeroProntuario;
}

public void setNumeroProntuario(String numeroProntuario) {
this.numeroProntuario = numeroProntuario;
}
////////////////////GET E SET ESTADOCIVIL////////////////////

public String getEstadoCivilPaciente() {
return estadoCivilPaciente;
}

public void setEstadoCivilPaciente(String estadoCivilPaciente) {
this.estadoCivilPaciente = estadoCivilPaciente;
}
////////////////////GET E SET SEXOPACIENTE////////////////////
public String getSexoPaciente() {
return sexoPaciente;
}

public void setSexoPaciente(String sexoPaciente) {
this.sexoPaciente = sexoPaciente;
}

}
