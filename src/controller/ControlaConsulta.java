package controller;

import model.Consulta;
import model.Medico;
import model.Usuario;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import connection.ConexaoMySQL;

public class ControlaConsulta {

    public void agendarConsulta(Usuario usuario, Scanner sc) {
        System.out.print("\nDigite o nome do médico (ou ENTER para buscar por especialidade): ");
        String nomeMedico = sc.nextLine().trim();

        Medico medicoEscolhido;

        if (nomeMedico.isEmpty()) {
            System.out.print("Digite a especialidade desejada: ");
            String especialidade = sc.nextLine().trim();
            medicoEscolhido = medicoRandomPorEspecialidade(especialidade);
            if (medicoEscolhido == null) {
                System.out.println("\nNenhum médico encontrado para essa especialidade.");
                return;
            }
            System.out.println("\nMédico selecionado aleatoriamente: \n");
            System.out.println(medicoEscolhido.toString());
        } else {
            medicoEscolhido = escolherMedico(nomeMedico, sc);
            if (medicoEscolhido == null) {
                System.out.println("\nMédico não encontrado.");
                return;
            }
        }

        Date dataConsulta = dataAleatoria();
        System.out.println("\nConsulta agendada para " + dataConsulta + " com o médico " + medicoEscolhido.getNomeCompleto() + ", na clinica " + medicoEscolhido.getClinica() + "\nEndereço: " + medicoEscolhido.getNomeRua()+ ", " + medicoEscolhido.getNmrEndereco() + "\nCidade: " + medicoEscolhido.getCidade());

        salvarConsulta(usuario.getId(), medicoEscolhido.getId(), dataConsulta);
        System.out.println("Consulta cadastrada com sucesso no sistema!");
    }

    // Método para salvar consulta no banco
    private void salvarConsulta(int idUsuario, int idMedico, Date dataConsulta) {
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "INSERT INTO appbemmed.consulta (idUsuario, idMedico, dataConsulta) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idUsuario);
            stmt.setInt(2, idMedico);
            stmt.setDate(3, dataConsulta);
            stmt.execute();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Busca médico(s) pelo nome e deixa usuário escolher se houver mais de um
    public Medico escolherMedico(String nome, Scanner sc) {
        List<Medico> medicosEncontrados = new ArrayList<>();
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "SELECT * FROM appbemmed.medico WHERE nomeCompleto LIKE ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + nome + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Medico med = new Medico(
                        rs.getInt("id"),
                        rs.getString("nomeCompleto"),
                        rs.getString("dataNascimento"),
                        rs.getString("celular"),
                        rs.getString("email"),
                        rs.getString("especialidade"),
                        rs.getString("crm"),
                        rs.getString("clinica"),
                        rs.getString("cidade"),
                        rs.getString("nomeRua"),
                        rs.getString("bairro"),
                        rs.getString("nmrEndereco"),
                        rs.getString("planoSaude")
                );
                medicosEncontrados.add(med);
            }
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if (medicosEncontrados.isEmpty()) {
            return null;
        } else if (medicosEncontrados.size() == 1) {
            return medicosEncontrados.get(0);
        } else {
            System.out.println("\nForam encontrados vários médicos com esse nome:");
            for (Medico m : medicosEncontrados) {
                System.out.println("\nID: " + m.getId() + " - Nome: " + m.getNomeCompleto() + "\nData de Nascimento: " + formatarData(m.getDataNascimento()));
            }
            System.out.print("\nDigite o ID do médico desejado: ");
            int idEscolhido = Integer.parseInt(sc.nextLine());
            for (Medico m : medicosEncontrados) {
                if (m.getId() == idEscolhido) {
                    return m;
                }
            }
            System.out.println("ID inválido.");
            return null;
        }
    }

    public Medico medicoRandomPorEspecialidade(String especialidade) {
        List<Medico> medicos = new ArrayList<>();
        Connection conn = ConexaoMySQL.getInstance();
        try {
            String sql = "SELECT * FROM appbemmed.medico WHERE especialidade = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, especialidade);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Medico med = new Medico(
                        rs.getInt("id"),
                        rs.getString("nomeCompleto"),
                        rs.getString("dataNascimento"),
                        rs.getString("celular"),
                        rs.getString("email"),
                        rs.getString("especialidade"),
                        rs.getString("crm"),
                        rs.getString("clinica"),
                        rs.getString("cidade"),
                        rs.getString("nomeRua"),
                        rs.getString("bairro"),
                        rs.getString("nmrEndereco"),
                        rs.getString("planoSaude")
                );
                medicos.add(med);
            }
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if (medicos.isEmpty()) {
            return null;
        }

        Random random = new Random();
        return medicos.get(random.nextInt(medicos.size()));
    }

    public Date dataAleatoria() {
        Random random = new Random();
        int diasAdicionais = random.nextInt(30) + 1;
        LocalDate dataAleatoria = LocalDate.now().plusDays(diasAdicionais);
        return Date.valueOf(dataAleatoria);
    }

    private String formatarData(String dataString) {
        try {
            LocalDate data = LocalDate.parse(dataString);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            return data.format(formatter);
        } catch (Exception e) {
            return dataString;
        }
    }

    private void exibirHistoricoMedicoPorCRM(String crm) {
        Connection conn = ConexaoMySQL.getInstance();

        String sql = """
        SELECT c.dataConsulta, 
               u.nomeCompleto AS nomePaciente, u.email AS emailPaciente,
               m.nomeCompleto AS nomeMedico, m.crm AS crmMedico, m.especialidade
        FROM appbemmed.consulta c
        JOIN appbemmed.usuario u ON c.idUsuario = u.id
        JOIN appbemmed.medico m ON c.idMedico = m.id
        WHERE m.crm = ?
        ORDER BY c.dataConsulta DESC
        """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, crm);
            ResultSet rs = stmt.executeQuery();

            boolean encontrou = false;
            while (rs.next()) {
                encontrou = true;
                System.out.println("\n---------------------- CONSULTA ----------------------");
                System.out.println("Data: " + rs.getDate("dataConsulta"));
                System.out.println("Paciente: " + rs.getString("nomePaciente") + " | Email: " + rs.getString("emailPaciente"));
                System.out.println("\nMédico: " + rs.getString("nomeMedico") + " | CRM: " + rs.getString("crmMedico"));
                System.out.println("Especialidade: " + rs.getString("especialidade"));
            }

            if (!encontrou) {
                System.out.println("\nNenhuma consulta encontrada para esse CRM.");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar histórico do médico: " + e.getMessage());
        }
    }


    private void exibirHistoricoPacientePorEmail(String email) {
        Connection conn = ConexaoMySQL.getInstance();

        String sql = """
        SELECT c.dataConsulta, u.nomeCompleto AS nomePaciente, u.email AS emailPaciente, m.nomeCompleto AS nomeMedico, m.crm AS crmMedico, m.especialidade
        FROM appbemmed.consulta c
        JOIN appbemmed.usuario u ON c.idUsuario = u.id
        JOIN appbemmed.medico m ON c.idMedico = m.id
        WHERE u.email = ?
        ORDER BY c.dataConsulta DESC
        """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            boolean encontrou = false;
            while (rs.next()) {
                encontrou = true;
                System.out.println("\n---------------------- CONSULTA ----------------------");
                System.out.println("Data: " + rs.getDate("dataConsulta"));
                System.out.println("Paciente: " + rs.getString("nomePaciente") + " | Email: " + rs.getString("emailPaciente"));
                System.out.println("\nMédico: " + rs.getString("nomeMedico") + " | CRM: " + rs.getString("crmMedico"));
                System.out.println("Especialidade: " + rs.getString("especialidade"));
            }

            if (!encontrou) {
                System.out.println("\nNenhuma consulta encontrada para esse e-mail.");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar histórico do paciente: " + e.getMessage());
        }
    }




    public void gerarRelatorio(Scanner sc) {
        System.out.println("\n=========== RELATÓRIO DE CONSULTAS ===========");
        System.out.println("1 - Histórico de um médico (via CRM)");
        System.out.println("2 - Histórico de um paciente (via e-mail)");
        System.out.println("==============================================");
        System.out.print("\nEscolha uma opção: ");
        String opcao = sc.nextLine().trim();

        switch (opcao) {
            case "1":
                System.out.print("Digite o CRM do médico: ");
                String crm = sc.nextLine().trim();
                exibirHistoricoMedicoPorCRM(crm);
                break;

            case "2":
                System.out.print("Digite o e-mail do paciente: ");
                String email = sc.nextLine().trim();
                exibirHistoricoPacientePorEmail(email);
                break;

            default:
                System.out.println("\nOpção inválida.");
        }
    }



}
