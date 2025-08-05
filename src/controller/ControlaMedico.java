package controller;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import connection.ConexaoMySQL;
import model.Medico;
import java.sql.Date;

public class ControlaMedico {

    private static final DateTimeFormatter BR = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private static Date toSqlDate(String texto) {
        LocalDate ld = LocalDate.parse(texto, BR);
        return Date.valueOf(ld);
    }


    public void adicionarMedico(Medico med) {
        String sql = "INSERT INTO appbemmed.medico " +
                "(nomeCompleto, dataNascimento, celular, email, especialidade, crm, clinica, cidade, nomeRua, bairro, nmrEndereco, planoSaude) " +
                "VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection conn = ConexaoMySQL.getInstance();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, med.getNomeCompleto());
            stmt.setDate  (2, toSqlDate(med.getDataNascimento()));  // ← agora é setDate
            stmt.setString(3, med.getCelular());
            stmt.setString(4, med.getEmail());
            stmt.setString(5, med.getEspecialidade());
            stmt.setString(6, med.getCrm());
            stmt.setString(7, med.getClinica());
            stmt.setString(8, med.getCidade());
            stmt.setString(9, med.getNomeRua());
            stmt.setString(10, med.getBairro());
            stmt.setString(11, med.getNmrEndereco());
            stmt.setString(12, med.getPlanoDeSaude());

            stmt.executeUpdate();
            //JOptionPane.showMessageDialog(null, "Médico adicionado com sucesso!");
            System.out.println("Médico adicionado com sucesso!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }




    public void atualizarNomeMedico(Medico med) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE appbemmed.medico SET nomeCompleto = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, med.getNomeCompleto());
            stmt.setInt(2, med.getId());
            stmt.execute();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } //JOptionPane.showMessageDialog(null, "Nome atualizado com sucesso!");
        System.out.println("Nome atualizado com sucesso!");
    }

    public void atualizarDataNascMedico(Medico med) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE appbemmed.medico SET dataNascimento = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate localDate = LocalDate.parse(med.getDataNascimento(), formatter);
            Date sqlDate = Date.valueOf(localDate);

            stmt.setDate(1, sqlDate);
            stmt.setInt(2, med.getId());

            stmt.execute();
            conn.close();
            //JOptionPane.showMessageDialog(null, "Data de nascimento atualizada com sucesso!");
            System.out.println("Data de nascimento atualizada com sucesso!");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar data de nascimento: " + e.getMessage(), e);
        } catch (DateTimeParseException e) {
            throw new RuntimeException("Formato de data inválido. Use dd/MM/yyyy.", e);
        }
    }


    public void atualizarCelularMedico(Medico med1) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE appbemmed.medico SET celular= ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, med1.getCelular());
            stmt.setInt(2, med1.getId());
            stmt.execute();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } //JOptionPane.showMessageDialog(null, "Celular atualizado com sucesso!");
        System.out.println("Celular atualizado com sucesso!");
    }

    public void atualizarEmailMedico(Medico med2) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE appbemmed.medico SET email = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, med2.getEmail());
            stmt.setInt(2, med2.getId());
            stmt.execute();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } //JOptionPane.showMessageDialog(null, "E-mail atualizado com sucesso!");
        System.out.println("Email atualizado com sucesso!");
    }

    public void atualizarEspecialidadeMedico(Medico med3) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE appbemmed.medico SET especialidade = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, med3.getEspecialidade());
            stmt.setInt(2, med3.getId());
            stmt.execute();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } //JOptionPane.showMessageDialog(null, "Especialidade atualizada com sucesso!");
        System.out.println("Especialidade atualizada com sucesso!");
    }

    public void atualizarCrmMedico(Medico med4) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE appbemmed.medico SET crm = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, med4.getCrm());
            stmt.setInt(2, med4.getId());
            stmt.execute();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } //JOptionPane.showMessageDialog(null, "CRM atualizado com sucesso!");
        System.out.println("CRM atualizado com sucesso!");
    }

    public void atualizarClinicaMedico(Medico med5) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE appbemmed.medico SET clinica = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, med5.getClinica());
            stmt.setInt(2, med5.getId());
            stmt.execute();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } //JOptionPane.showMessageDialog(null, "Clínica atualizada com sucesso!");
        System.out.println("Clínica atualizada com sucesso!");
    }

    public void atualizarCidadeMedico(Medico med) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE appbemmed.medico SET cidade = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, med.getCidade());
            stmt.setInt(2, med.getId());
            stmt.execute();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } //JOptionPane.showMessageDialog(null, "Cidade atualizada com sucesso!");
        System.out.println("Cidade atualizada com sucesso!");
    }

    public void atualizarRuaMedico(Medico med) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE appbemmed.medico SET nomeRua = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, med.getNomeRua());
            stmt.setInt(2, med.getId());
            stmt.execute();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } //JOptionPane.showMessageDialog(null, "Rua atualizada com sucesso!");
        System.out.println("Rua atualizada com sucesso!");
    }

    public void atualizarBairroMedico(Medico med) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE appbemmed.medico SET bairro = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, med.getBairro());
            stmt.setInt(2, med.getId());
            stmt.execute();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } //JOptionPane.showMessageDialog(null, "Bairro atualizado com sucesso!");
        System.out.println("Bairro atualizada com sucesso!");
    }

    public void atualizarNmrEnderecoMedico(Medico med) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE appbemmed.medico SET nmrEndereco = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, med.getNmrEndereco());
            stmt.setInt(2, med.getId());
            stmt.execute();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } //JOptionPane.showMessageDialog(null, "Número do endereço atualizado com sucesso!");
        System.out.println("Número do endereço atualizado com sucesso!");
    }

    public void atualizarPlanoSaudeMedico(Medico med) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE appbemmed.medico SET planoSaude = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, med.getPlanoDeSaude());
            stmt.setInt(2, med.getId());
            stmt.execute();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } //JOptionPane.showMessageDialog(null, "Plano de saúde atualizado com sucesso!");
        System.out.println("Plano de saúde atualizado com sucesso!");
    }

    public void removerMedico(Medico med) {
        Connection conn = ConexaoMySQL.getInstance();

        try {
            // Primeiro: Verificar quantas consultas o médico tem
            String sqlCountConsultas = "SELECT COUNT(*) FROM appbemmed.consulta WHERE idMedico = ?";
            PreparedStatement stmtCount = conn.prepareStatement(sqlCountConsultas);
            stmtCount.setInt(1, med.getId());
            ResultSet rs = stmtCount.executeQuery();

            int totalConsultas = 0;
            if (rs.next()) {
                totalConsultas = rs.getInt(1);
            }
            rs.close();
            stmtCount.close();

            // Exibir mensagem de confirmação
            String mensagem = "Este médico possui " + totalConsultas + " consultas registradas.\n"
                    + "Se você continuar, todas as consultas desse médico também serão apagadas permanentemente.\n\n"
                    + "Tem certeza que deseja continuar com a exclusão?";

            int confirmacao = JOptionPane.showConfirmDialog(null, mensagem, "Confirmação de Exclusão", JOptionPane.YES_NO_OPTION);

            if (confirmacao != JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(null, "Exclusão cancelada pelo usuário.");
                return;
            }

            conn.setAutoCommit(false); // Iniciar transação

            String sqlDeleteConsultas = "DELETE FROM appbemmed.consulta WHERE idMedico = ?";
            PreparedStatement stmtConsultas = conn.prepareStatement(sqlDeleteConsultas);
            stmtConsultas.setInt(1, med.getId());
            stmtConsultas.execute();
            stmtConsultas.close();

            String sqlDeleteMedico = "DELETE FROM appbemmed.medico WHERE id = ?";
            PreparedStatement stmtMedico = conn.prepareStatement(sqlDeleteMedico);
            stmtMedico.setInt(1, med.getId());
            stmtMedico.execute();
            stmtMedico.close();

            conn.commit(); // Confirma tudo

            JOptionPane.showMessageDialog(null, "Médico e todas as consultas relacionadas foram removidos com sucesso!");

        } catch (SQLException e) {
            try {
                conn.rollback();
                JOptionPane.showMessageDialog(null, "Erro ao excluir o médico. Operação cancelada.");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            throw new RuntimeException(e);
        } finally {
            try {
                conn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }



    public List<Medico> listarTodos(){
        Connection conn = ConexaoMySQL.getInstance();
        List<Medico> lista = new ArrayList<>();
        try {
            String sql = "SELECT * FROM appbemmed.medico ORDER BY nomeCompleto ASC";
            Statement stmt = conn.createStatement();
            ResultSet resultados = stmt.executeQuery(sql);
            while(resultados.next()) {
                int id = resultados.getInt("id");
                String nomeCompleto = resultados.getString("nomeCompleto");
                String dataNascimento = resultados.getString("dataNascimento");
                String celular = resultados.getString("celular");
                String email = resultados.getString("email");
                String crm = resultados.getString("crm");
                String clinica = resultados.getString("clinica");
                String especialidade = resultados.getString("especialidade");
                String cidade = resultados.getString("cidade");
                String nomeRua = resultados.getString("nomeRua");
                String bairro = resultados.getString("bairro");
                String nmrEndereco = resultados.getString("nmrEndereco");
                String planoSaude = resultados.getString("planoSaude");
                lista.add(new Medico(id, nomeCompleto, dataNascimento, celular, email, crm, clinica, especialidade, cidade, nomeRua, bairro, nmrEndereco, planoSaude));
            }
            stmt.close();
            conn.close();
        } catch (SQLException e) {

            throw new RuntimeException(e);

        }
        return lista;
    }

    public List<Medico> listarPorID(String pnome){
        Connection conn = ConexaoMySQL.getInstance();

        List<Medico> lista = new ArrayList<>();
        try {
            String sql = "SELECT * FROM appbemmed.medico WHERE id like ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + pnome + "%");
            ResultSet resultados = stmt.executeQuery();
            while(resultados.next()) {
                int id = resultados.getInt("id");
                String nomeCompleto = resultados.getString("nomeCompleto");
                String email = resultados.getString("email");
                String celular = resultados.getString("celular");
                String dataNascimento = resultados.getString("dataNascimento");
                String crm = resultados.getString("crm");
                String clinica = resultados.getString("clinica");
                String especialidade = resultados.getString("especialidade");
                String cidade = resultados.getString("cidade");
                String nomeRua = resultados.getString("nomeRua");
                String bairro = resultados.getString("bairro");
                String nmrEndereco = resultados.getString("nmrEndereco");
                String planoSaude = resultados.getString("planoSaude");
                lista.add(new Medico(id, nomeCompleto, dataNascimento, celular, email, crm, clinica, especialidade, cidade, nomeRua, bairro, nmrEndereco, planoSaude));
            }
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    public List<Medico> listarPorParteDoNome(String pnome){
        Connection conn = ConexaoMySQL.getInstance();

        List<Medico> lista = new ArrayList<>();
        try {
            String sql = "SELECT * FROM appbemmed.medico WHERE nomeCompleto like ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + pnome + "%");
            ResultSet resultados = stmt.executeQuery();
            while(resultados.next()) {
                int id = resultados.getInt("id");
                String nomeCompleto = resultados.getString("nomeCompleto");
                String dataNascimento = resultados.getString("dataNascimento");
                String celular = resultados.getString("celular");
                String email = resultados.getString("email");
                String crm = resultados.getString("crm");
                String clinica = resultados.getString("clinica");
                String especialidade = resultados.getString("especialidade");
                String cidade = resultados.getString("cidade");
                String nomeRua = resultados.getString("nomeRua");
                String bairro = resultados.getString("bairro");
                String nmrEndereco = resultados.getString("nmrEndereco");
                String planoSaude = resultados.getString("planoSaude");
                lista.add(new Medico(id, nomeCompleto, dataNascimento, celular, email, crm, clinica, especialidade, cidade, nomeRua, bairro, nmrEndereco, planoSaude));
            }
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    public List<Medico> listarPorEspecialidade(String pnome){
        Connection conn = ConexaoMySQL.getInstance();

        List<Medico> lista = new ArrayList<>();
        try {
            String sql = "SELECT * FROM appbemmed.medico WHERE especialidade like ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + pnome + "%");
            ResultSet resultados = stmt.executeQuery();
            while(resultados.next()) {
                int id = resultados.getInt("id");
                String nomeCompleto = resultados.getString("nomeCompleto");
                String dataNascimento = resultados.getString("dataNascimento");
                String celular = resultados.getString("celular");
                String email = resultados.getString("email");
                String crm = resultados.getString("crm");
                String clinica = resultados.getString("clinica");
                String especialidade = resultados.getString("especialidade");
                String cidade = resultados.getString("cidade");
                String nomeRua = resultados.getString("nomeRua");
                String bairro = resultados.getString("bairro");
                String nmrEndereco = resultados.getString("nmrEndereco");
                String planoSaude = resultados.getString("planoSaude");
                lista.add(new Medico(id, nomeCompleto, dataNascimento, celular, email, crm, clinica, especialidade, cidade, nomeRua, bairro, nmrEndereco, planoSaude));
            }
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    public List<Medico> listarPorClinica(String pnome){
        Connection conn = ConexaoMySQL.getInstance();

        List<Medico> lista = new ArrayList<>();
        try {
            String sql = "SELECT * FROM appbemmed.medico WHERE clinica like ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + pnome + "%");
            ResultSet resultados = stmt.executeQuery();
            while(resultados.next()) {
                int id = resultados.getInt("id");
                String nomeCompleto = resultados.getString("nomeCompleto");
                String dataNascimento = resultados.getString("dataNascimento");
                String celular = resultados.getString("celular");
                String email = resultados.getString("email");
                String crm = resultados.getString("crm");
                String clinica = resultados.getString("clinica");
                String especialidade = resultados.getString("especialidade");
                String cidade = resultados.getString("cidade");
                String nomeRua = resultados.getString("nomeRua");
                String bairro = resultados.getString("bairro");
                String nmrEndereco = resultados.getString("nmrEndereco");
                String planoSaude = resultados.getString("planoSaude");
                lista.add(new Medico(id, nomeCompleto, dataNascimento, celular, email, crm, clinica, especialidade, cidade, nomeRua, bairro, nmrEndereco, planoSaude));
            }
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    public List<Medico> listarPorBairro(String pnome){
        Connection conn = ConexaoMySQL.getInstance();

        List<Medico> lista = new ArrayList<>();
        try {
            String sql = "SELECT * FROM appbemmed.medico WHERE bairro like ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + pnome + "%");
            ResultSet resultados = stmt.executeQuery();
            while(resultados.next()) {
                int id = resultados.getInt("id");
                String nomeCompleto = resultados.getString("nomeCompleto");
                String dataNascimento = resultados.getString("dataNascimento");
                String celular = resultados.getString("celular");
                String email = resultados.getString("email");
                String crm = resultados.getString("crm");
                String clinica = resultados.getString("clinica");
                String especialidade = resultados.getString("especialidade");
                String cidade = resultados.getString("cidade");
                String nomeRua = resultados.getString("nomeRua");
                String bairro = resultados.getString("bairro");
                String nmrEndereco = resultados.getString("nmrEndereco");
                String planoSaude = resultados.getString("planoSaude");
                lista.add(new Medico(id, nomeCompleto, dataNascimento, celular, email, crm, clinica, especialidade, cidade, nomeRua, bairro, nmrEndereco, planoSaude));
            }
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    /*public void relatorio() {
        Connection conn = ConexaoMySQL.getInstance();
        List<Contato> lista = new ArrayList<>();
        try {
            String sql = "SELECT * FROM contato";
            Statement stmt = conn.createStatement();
            ResultSet resultados = stmt.executeQuery(sql);
            while(resultados.next()) {
                int id = resultados.getInt("id");
                String nome = resultados.getString("nome");
                String telefone = resultados.getString("telefone");
                String celular = resultados.getString("celular");
                String email = resultados.getString("email");
                lista.add(new Contato(id, nome, telefone, celular, email));
            }
            stmt.close();
            conn.close();
        } catch (SQLException e) {

            throw new RuntimeException(e);

        }
    }*/





}
