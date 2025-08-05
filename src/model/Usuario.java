package model;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Usuario {
    private int id;
    private String nomeCompleto;
    private String dataNascimento;
    private String celular;
    private String email;

    public Usuario() {

    }

    public Usuario(String nomeCompleto, String dataNascimento, String celular, String email) {
        this.nomeCompleto = nomeCompleto;
        this.dataNascimento = dataNascimento;
        this.celular = celular;
        this.email = email;
    }

    public Usuario(String nomeCompleto, int id, String dataNascimento, String celular, String email) {
        this.nomeCompleto = nomeCompleto;
        this.id = id;
        this.dataNascimento = dataNascimento;
        this.celular = celular;
        this.email = email;
    }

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
                "Data de Nascimento: " + formatarDataParaExibir(dataNascimento) + "\n" +                "Celular: " + celular + '\n' +
                "E-mail: " + email;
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

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
}
