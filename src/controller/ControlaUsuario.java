package controller;

import connection.ConexaoMySQL;
import model.Medico;
import model.Usuario;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.sql.Date;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class ControlaUsuario {

    private static final DateTimeFormatter BR = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private static Date toSqlDate(String texto) {
        LocalDate ld = LocalDate.parse(texto, BR);
        return Date.valueOf(ld);
    }

    public void adicionarUsuario(Usuario usuario) {
        String sql = "INSERT INTO appbemmed.usuario (nomeCompleto, dataNascimento, celular, email) VALUES (?,?,?,?)";

        try (Connection conn = ConexaoMySQL.getInstance();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNomeCompleto());
            stmt.setDate  (2, toSqlDate(usuario.getDataNascimento())); // ← agora é setDate
            stmt.setString(3, usuario.getCelular());
            stmt.setString(4, usuario.getEmail());

            stmt.executeUpdate();
            //JOptionPane.showMessageDialog(null, "Usuário adicionado com sucesso!");
            System.out.println("Paciente adicionado com sucesso!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public void atualizarNomeUsuario(Usuario usuario) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE appbemmed.usuario SET nomeCompleto = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, usuario.getNomeCompleto());
            stmt.setInt(2, usuario.getId());
            stmt.execute();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } //JOptionPane.showMessageDialog(null, "Nome atualizado com sucesso!");
        System.out.println("Nome atualizado com sucesso!");
    }


    public void atualizarDataNascUsuario(Usuario usuario) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE appbemmed.usuario SET dataNascimento = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate localDate = LocalDate.parse(usuario.getDataNascimento(), formatter);
            Date sqlDate = Date.valueOf(localDate);

            stmt.setDate(1, sqlDate);
            stmt.setInt(2, usuario.getId());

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


    public void atualizarCelularUsuario(Usuario usuario1) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE appbemmed.usuario SET celular= ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, usuario1.getCelular());
            stmt.setInt(2, usuario1.getId());
            stmt.execute();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } //JOptionPane.showMessageDialog(null, "Celular atualizado com sucesso!");
        System.out.println("Celular atualizado com sucesso!");
    }

    public void atualizarEmailUsuario(Usuario usuario2) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "UPDATE appbemmed.usuario SET email = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, usuario2.getEmail());
            stmt.setInt(2, usuario2.getId());
            stmt.execute();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } //JOptionPane.showMessageDialog(null, "E-mail atualizado com sucesso!");
        System.out.println("E-mail atualizado com sucesso!");
    }

    public List<Usuario> listarPorID(String pnome){
        Connection conn = ConexaoMySQL.getInstance();

        List<Usuario> lista = new ArrayList<>();
        try {
            String sql = "SELECT * FROM appbemmed.usuario WHERE id like ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + pnome + "%");
            ResultSet resultados = stmt.executeQuery();
            while(resultados.next()) {
                String nomeCompleto = resultados.getString("nomeCompleto");
                int id = resultados.getInt("id");
                String dataNascimento = resultados.getString("dataNascimento");
                String celular = resultados.getString("celular");
                String email = resultados.getString("email");

                lista.add(new Usuario(nomeCompleto, id, dataNascimento, celular, email));
            }
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    public void removerUsuario(Usuario usuario) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "DELETE FROM appbemmed.usuario where id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, usuario.getId());
            stmt.execute();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException("O Paciente não pode ser excluido, pois o mesmo tem consulta registrada.");
        }
        //JOptionPane.showMessageDialog(null, "Remoção realizada com sucesso!");
        System.out.println("Remoção realizada com sucesso!");
    }

    public Usuario buscarUsuarioPorNome(String nome) {
        Usuario usuario = null;

        String sql = "SELECT * FROM appbemmed.usuario WHERE nomeCompleto = ?";

        try (Connection conn = ConexaoMySQL.getInstance();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNomeCompleto(rs.getString("nomeCompleto"));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar usuário: " + e.getMessage());
        }

        return usuario;
    }

}
