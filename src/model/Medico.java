package model;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Medico {
    private int id;
    private String nomeCompleto;
    private String dataNascimento;
    private String celular;
    private String email;
    private String especialidade;
    private String crm;
    private String clinica;
    private String cidade;
    private String nomeRua;
    private String bairro;
    private String nmrEndereco;
    private String planoDeSaude;


    public String formatarDataParaExibir(String dataDoBanco) {
        try {
            SimpleDateFormat formatoBanco = new SimpleDateFormat("yyyy-MM-dd");
            Date data = formatoBanco.parse(dataDoBanco);

            SimpleDateFormat formatoExibicao = new SimpleDateFormat("dd/MM/yyyy");
            return formatoExibicao.format(data);
        } catch (ParseException e) {
            e.printStackTrace();
            return dataDoBanco;
        }
    }
    @Override
    public String toString() {
        return "Nome: " + nomeCompleto + "\n" +
                "ID: " + id + "\n"+
                "Data de Nascimento: " + formatarDataParaExibir(dataNascimento) + '\n' +
                "Celular: " + celular + '\n' +
                "E-mail: " + email + '\n' +
                "CRM: " + crm + '\n' +
                "Clinica: " + clinica + '\n' +
                "Especialidade: " + especialidade + '\n' +
                "Cidade: " + cidade + '\n' +
                nomeRua + ", " + nmrEndereco + '\n' +
                "Bairro: " + bairro + '\n' +
                "Aceita Plano de Sáude? " + planoDeSaude;
    }

    public Medico() {

    }

    public Medico(int id, String nomeCompleto, String dataNascimento, String Celular, String email, String especialidade, String crm, String clinica, String cidade, String nomeRua, String bairro, String nmrEndereco, String planoDeSaude) {
        this.id = id;
        this.nomeCompleto = nomeCompleto;
        this.dataNascimento = dataNascimento;
        this.celular = Celular;
        this.email = email;
        this.especialidade = especialidade;
        this.crm = crm;
        this.clinica = clinica;
        this.cidade = cidade;
        this.nomeRua = nomeRua;
        this.bairro = bairro;
        this.nmrEndereco = nmrEndereco;
        this.planoDeSaude = planoDeSaude;
    }

    public Medico(String nomeCompleto, String dataNascimento, String Celular, String email, String especialidade, String crm, String clinica, String cidade, String nomeRua, String bairro, String nmrEndereco, String planoDeSaude) {
        this.nomeCompleto = nomeCompleto;
        this.dataNascimento = dataNascimento;
        this.celular = Celular;
        this.email = email;
        this.especialidade = especialidade;
        this.crm = crm;
        this.clinica = clinica;
        this.cidade = cidade;
        this.nomeRua = nomeRua;
        this.bairro = bairro;
        this.nmrEndereco = nmrEndereco;
        this.planoDeSaude = planoDeSaude;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getClinica() {
        return clinica;
    }

    public void setClinica(String clinica) {
        this.clinica = clinica;
    }

    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String logradouro) {
        this.cidade = logradouro;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getNomeRua() {
        return nomeRua;
    }

    public void setNomeRua(String nomeRua) {
        this.nomeRua = nomeRua;
    }

    public String getNmrEndereco() {
        return nmrEndereco;
    }

    public void setNmrEndereco(String nmrEndereco) {
        this.nmrEndereco = nmrEndereco;
    }

    public String getPlanoDeSaude() {
        return planoDeSaude;
    }

    public void setPlanoDeSaude(String planoDeSaude) {
        this.planoDeSaude = planoDeSaude;
    }
}
