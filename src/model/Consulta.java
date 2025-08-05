package model;

public class Consulta {
    private int id;
    private String data;
    private String horario;

    public Consulta() {

    }

    public Consulta(int id, String data, String horario) {
        this.id = id;
        this.data = data;
        this.horario = horario;
    }

    @Override
    public String toString() {
        return "\nConsulta\n" +
                "Id: " + id +
                "\nData: " + data +
                "\nHorário: '" + horario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }
}
