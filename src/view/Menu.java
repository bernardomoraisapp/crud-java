package view;

public class Menu {

    public static String getMenuPrincipal() {
        String menuPrincipal = """
                \n_________________MENU_________________
                1. Cadastro
                2. Listar Médicos
                3. Buscar Médicos
                4. Agendar Consulta
                5. Relatório de Consultas
                6. Fechar / Sair do programa
                ______________________________________
                """;

        return menuPrincipal;
    }


    public static String getSubMenuCadastro() {
        String SubMenuCadastro = """
                \n_______________CADASTRO_______________
                1. Cadastrar Paciente
                2. Cadastrar Médico
                3. Alterar Cadastro como Paciente
                4. Alterar Cadastro como Médico
                5. Excluir Cadastro
                6. Voltar
                ______________________________________
                """;
        return SubMenuCadastro;
    }

    public static String getSubMenuAlterarCadastroPaciente() {
        String SubMenuAlterarCadastroPaciente = """
                \n___________ALTERAR CADASTRO___________
                1. Alterar Nome
                2. Alterar Data de Nascimento
                3. Alterar Celular
                4. Alterar E-mail
                5. Voltar
                ______________________________________
                """;

        return SubMenuAlterarCadastroPaciente;
    }

    public static String getSubMenuAlterarCadastroMedico() {
        String SubMenuAlterarCadastroMedico = """
                \n___________ALTERAR CADASTRO___________
                01. Alterar Nome
                02. Alterar Data de Nascimento
                03. Alterar Celular
                04. Alterar E-mail
                05. Alterar Especialide
                06. Alterar CRM
                07. Alterar Clínica
                08. Alterar Cidade
                09. Alterar Rua
                10. Alterar Bairro
                11. Alterar Número do Endereço
                12. Alterar se Aceita Plano de Saúde
                13. Voltar
                ______________________________________
                """;

        return SubMenuAlterarCadastroMedico;
    }


    public static String getSubMenuBuscarMedico() {
        String SubMenuBuscarMedico = """
                \n------------BUSCAR MÉDICOS------------
                1. Buscar Médico por Nome
                2. Buscar Médico por Especialidade
                3. Buscar Médico por Clinica
                4. Buscar Médico por Bairro
                ______________________________________
                """;

        return SubMenuBuscarMedico;
    }

}
