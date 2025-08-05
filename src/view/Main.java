package view;

import controller.ControlaConsulta;
import controller.ControlaMedico;
import controller.ControlaUsuario;
import model.Medico;
import model.Usuario;
import java.util.InputMismatchException;

import java.time.format.DateTimeParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.text.ParseException;
import java.text.SimpleDateFormat;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ControlaUsuario controlaUsuario = new ControlaUsuario();
        ControlaMedico controlaMedico = new ControlaMedico();
        ControlaConsulta controlaConsulta = new ControlaConsulta();


            do {
            System.out.println(Menu.getMenuPrincipal());
            System.out.print("Digite uma Opção: ");
            String op = sc.nextLine();

            switch (op) {
                case "1":
                    System.out.println(Menu.getSubMenuCadastro());
                    System.out.print("Digite o tipo de cadastro que deseja fazer: ");
                    String cadastro = sc.nextLine();

                        switch (cadastro) {
                            case "1":
                                CadastrarUsuario(sc);
                                break;
                            case "2":
                                CadastrarMedico(sc);
                                break;
                            case "3":
                                System.out.print(Menu.getSubMenuAlterarCadastroPaciente());
                                System.out.print("Digite o campo que deseja alterar: ");
                                String alterar = sc.nextLine();
                                switch (alterar) {
                                    case "1":
                                        sc.nextLine();
                                        System.out.print("Digite seu ID: ");
                                        int id = sc.nextInt();
                                        sc.nextLine();
                                        System.out.print("Digite o novo nome: ");
                                        String nomeCompleto = sc.nextLine();
                                        Usuario usuario = new Usuario();
                                        usuario.setNomeCompleto(nomeCompleto);
                                        usuario.setId(id);
                                        controlaUsuario.atualizarNomeUsuario(usuario);
                                        continue;

                                    case "2":
                                        sc.nextLine();
                                        System.out.print("Digite seu ID: ");
                                        int id1 = sc.nextInt();
                                        sc.nextLine();
                                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                        String dataNasc;

                                        while (true) {
                                            try {
                                                System.out.print("Digite a nova data de nascimento (formato dd/MM/yyyy): ");
                                                dataNasc = sc.nextLine();
                                                LocalDate.parse(dataNasc, formatter);
                                                break;
                                            } catch (DateTimeParseException e) {
                                                System.out.println("Data inválida. Por favor, use o formato dd/MM/yyyy.");
                                            }
                                        }

                                        Usuario usuario1 = new Usuario();
                                        usuario1.setId(id1);
                                        usuario1.setDataNascimento(dataNasc);
                                        controlaUsuario.atualizarDataNascUsuario(usuario1);
                                        continue;


                                    case "3":
                                        sc.nextLine();
                                        System.out.print("Digite seu ID: ");
                                        int id2 = sc.nextInt();
                                        System.out.print("Digite o novo celular: ");
                                        sc.nextLine();
                                        String celular = sc.nextLine();
                                        Usuario usuario2 = new Usuario();
                                        usuario2.setId(id2);
                                        usuario2.setCelular(celular);
                                        controlaUsuario.atualizarCelularUsuario(usuario2);
                                        continue;

                                    case "4":
                                        sc.nextLine();
                                        System.out.print("Digite seu ID: ");
                                        int id3 = sc.nextInt();
                                        sc.nextLine();
                                        System.out.print("Digite o novo e-mail: ");
                                        String email = sc.nextLine();
                                        Usuario usuario3 = new Usuario();
                                        usuario3.setId(id3);
                                        usuario3.setEmail(email);
                                        controlaUsuario.atualizarEmailUsuario(usuario3);
                                        continue;

                                    case "5":
                                        sc.nextLine();
                                        continue;

                                    default:
                                        System.out.println("\nDigite uma entrada válida");
                                        break;

                                }
                            case "4":
                                System.out.print(Menu.getSubMenuAlterarCadastroMedico());
                                System.out.print("Digite o campo que deseja alterar: ");
                                String opcao = sc.nextLine();
                                switch (opcao) {
                                    case "1":
                                        System.out.print("Digite seu ID: ");
                                        int id = sc.nextInt();
                                        sc.nextLine();
                                        System.out.print("Digite o novo nome: ");
                                        String nomeCompleto = sc.nextLine();
                                        Medico med = new Medico();
                                        med.setNomeCompleto(nomeCompleto);
                                        med.setId(id);
                                        controlaMedico.atualizarNomeMedico(med);
                                        continue;
                                    case "2":
                                        System.out.print("Digite seu ID: ");
                                        int id2 = sc.nextInt();
                                        sc.nextLine();
                                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                        String dataNasc;

                                        while (true) {
                                            try {
                                                System.out.print("Digite a nova data de nascimento (formato dd/MM/yyyy): ");
                                                dataNasc = sc.nextLine();
                                                LocalDate.parse(dataNasc, formatter);
                                                break;
                                            } catch (DateTimeParseException e) {
                                                System.out.println("Data inválida. Por favor, use o formato dd/MM/yyyy.");
                                            }
                                        }

                                        Medico med2 = new Medico();
                                        med2.setId(id2);
                                        med2.setDataNascimento(dataNasc);
                                        controlaMedico.atualizarDataNascMedico(med2);
                                        continue;
                                    case "3":
                                        System.out.print("Digite seu ID: ");
                                        int id3 = sc.nextInt();
                                        sc.nextLine();
                                        System.out.print("Digite o novo número de celular: ");
                                        String celular = sc.nextLine();
                                        Medico med3 = new Medico();
                                        med3.setCelular(celular);
                                        med3.setId(id3);
                                        controlaMedico.atualizarCelularMedico(med3);
                                        continue;
                                    case "4":
                                        System.out.print("Digite seu ID: ");
                                        int id4 = sc.nextInt();
                                        sc.nextLine();
                                        System.out.print("Digite o novo e-mail: ");
                                        String email = sc.nextLine();
                                        Medico med4 = new Medico();
                                        med4.setEmail(email);
                                        med4.setId(id4);
                                        controlaMedico.atualizarEmailMedico(med4);
                                        continue;
                                    case "5":
                                        System.out.print("Digite seu ID: ");
                                        int id5 = sc.nextInt();
                                        sc.nextLine();
                                        System.out.print("Digite a nova especialidade: ");
                                        String especialidade = sc.nextLine();
                                        Medico med5 = new Medico();
                                        med5.setEspecialidade(especialidade);
                                        med5.setId(id5);
                                        controlaMedico.atualizarEspecialidadeMedico(med5);
                                        continue;
                                    case "6":
                                        System.out.print("Digite seu ID: ");
                                        int id6 = sc.nextInt();
                                        sc.nextLine();
                                        System.out.print("Digite o novo CRM: ");
                                        String crm = sc.nextLine();
                                        Medico med6 = new Medico();
                                        med6.setCrm(crm);
                                        med6.setId(id6);
                                        controlaMedico.atualizarCrmMedico(med6);
                                        continue;
                                    case "7":
                                        System.out.print("Digite seu ID: ");
                                        int id7 = sc.nextInt();
                                        sc.nextLine();
                                        System.out.print("Digite a nova clínica: ");
                                        String clinica = sc.nextLine();
                                        Medico med7 = new Medico();
                                        med7.setClinica(clinica);
                                        med7.setId(id7);
                                        controlaMedico.atualizarClinicaMedico(med7);
                                        continue;
                                    case "8":
                                        System.out.print("Digite seu ID: ");
                                        int id8 = sc.nextInt();
                                        sc.nextLine();
                                        System.out.print("Digite a nova cidade: ");
                                        String cidade = sc.nextLine();
                                        Medico med8 = new Medico();
                                        med8.setCidade(cidade);
                                        med8.setId(id8);
                                        controlaMedico.atualizarCidadeMedico(med8);
                                        continue;
                                    case "9":
                                        System.out.print("Digite seu ID: ");
                                        int id9 = sc.nextInt();
                                        sc.nextLine();
                                        System.out.print("Digite a nova rua: ");
                                        String rua = sc.nextLine();
                                        Medico med9 = new Medico();
                                        med9.setNomeRua(rua);
                                        med9.setId(id9);
                                        controlaMedico.atualizarRuaMedico(med9);
                                        continue;
                                    case "10":
                                        System.out.print("Digite seu ID: ");
                                        int id10 = sc.nextInt();
                                        sc.nextLine();
                                        System.out.print("Digite o novo bairro: ");
                                        String bairro = sc.nextLine();
                                        Medico med10 = new Medico();
                                        med10.setBairro(bairro);
                                        med10.setId(id10);
                                        controlaMedico.atualizarBairroMedico(med10);
                                        continue;
                                    case "11":
                                        System.out.print("Digite seu ID: ");
                                        int id11 = sc.nextInt();
                                        sc.nextLine();
                                        System.out.print("Digite o número do endereço: ");
                                        String nmrEndereco = sc.nextLine();
                                        Medico med11 = new Medico();
                                        med11.setNmrEndereco(nmrEndereco);
                                        med11.setId(id11);
                                        controlaMedico.atualizarNmrEnderecoMedico(med11);
                                        continue;
                                    case "12":
                                        System.out.print("Digite seu ID: ");
                                        int id12 = sc.nextInt();
                                        sc.nextLine();
                                        System.out.print("Digite se aceita plano de sáude: ");
                                        String planosaude = sc.nextLine();
                                        Medico med12 = new Medico();
                                        med12.setPlanoDeSaude(planosaude);
                                        med12.setId(id12);
                                        controlaMedico.atualizarPlanoSaudeMedico(med12);
                                        continue;
                                    case "13":
                                        continue;

                                    default:
                                        System.out.println("\nDigite uma entrada válida");
                                        break;
                                }

                            case "5":
                                System.out.println("\n------EXCLUSÃO DE DADOS-----");

                                try {
                                    System.out.print("\nDeseja fazer a exclusão do cadastro como Paciente ou como Médico?");
                                    System.out.print("\n\n1. Paciente"
                                            + "\n2. Médico\n");

                                    System.out.print("\nDigite a opção desejada: ");
                                    int exclusao = sc.nextInt();
                                    sc.nextLine();

                                    if (exclusao == 1) {
                                        try {
                                            System.out.print("\nDigite seu ID: ");
                                            int id5 = sc.nextInt();
                                            sc.nextLine();
                                            System.out.println();

                                            Usuario usuario = new Usuario();
                                            usuario.setId(id5);

                                            List<Usuario> lista = controlaUsuario.listarPorID(String.valueOf(id5));

                                            if (lista.isEmpty()) {
                                                System.out.println("Nenhum paciente encontrado com esse ID.");
                                            } else {
                                                for (Usuario list : lista) {
                                                    System.out.println("Paciente encontrado:\n");
                                                    System.out.println(list.toString());
                                                }

                                                System.out.print("\nDeseja realmente excluir este paciente? (s/N): ");
                                                String resposta = sc.nextLine();

                                                if (resposta.equalsIgnoreCase("s") || resposta.equalsIgnoreCase("sim")) {
                                                    controlaUsuario.removerUsuario(usuario);
                                                    System.out.println("\nPaciente removido com sucesso.");
                                                } else {
                                                    System.out.println("\nExclusão cancelada.");
                                                }
                                            }
                                        } catch (InputMismatchException e) {
                                            System.out.println("\nEntrada inválida! Por favor, digite um número inteiro para o ID.");
                                            sc.nextLine();
                                        } catch (Exception e) {
                                            System.out.println("\nErro ao tentar excluir paciente: " + e.getMessage());
                                        }

                                    } else if (exclusao == 2) {
                                        try {
                                            System.out.print("\nDigite seu ID: ");
                                            int id5 = sc.nextInt();
                                            sc.nextLine();
                                            System.out.println();

                                            Medico med = new Medico();
                                            med.setId(id5);

                                            List<Medico> lista = controlaMedico.listarPorID(String.valueOf(id5));

                                            if (lista.isEmpty()) {
                                                System.out.println("Nenhum médico encontrado com esse ID.");
                                            } else {
                                                for (Medico list : lista) {
                                                    System.out.println("Médico encontrado:\n");
                                                    System.out.println(list.toString());
                                                }

                                                System.out.print("\nDeseja realmente excluir este médico? (s/N): ");
                                                String resposta = sc.nextLine();

                                                if (resposta.equalsIgnoreCase("s") || resposta.equalsIgnoreCase("sim")) {
                                                    controlaMedico.removerMedico(med);
                                                    System.out.println("\nMédico removido com sucesso.");
                                                } else {
                                                    System.out.println("\nExclusão cancelada.");
                                                }
                                            }
                                        } catch (InputMismatchException e) {
                                            System.out.println("\nEntrada inválida! Por favor, digite um número inteiro para o ID.");
                                            sc.nextLine();
                                        } catch (Exception e) {
                                            System.out.println("\nErro ao tentar excluir médico: " + e.getMessage());
                                        }

                                    } else {
                                        System.out.println("\nDigite uma opção válida!");
                                    }

                                } catch (InputMismatchException e) {
                                    System.out.println("\nEntrada inválida! Por favor, digite apenas números nas opções.");
                                    sc.nextLine();
                                } catch (Exception e) {
                                    System.out.println("\nErro inesperado na exclusão de dados: " + e.getMessage());
                                }

                                continue;



                            case "6":
                                continue;

                            default:
                                System.out.println("\nDigite uma entrada válida");
                                break;

                        } break;

                case "2":
                    System.out.print("\n----------------MÉDICOS----------------");
                    List<Medico> lista = controlaMedico.listarTodos();
                    List<Medico> listaMed = new ArrayList();
                    for (Medico med : lista) {
                        System.out.printf("\n%s\n--------------------------------------", med.toString());
                        listaMed.add(med);
                    }
                    break;

                case "3":
                    System.out.print(Menu.getSubMenuBuscarMedico());
                    System.out.print("\nDigite uma opção: ");
                    String resposta = sc.nextLine();
                    switch (resposta){
                        case "1":
                            System.out.print("\nDigite o nome do Médico que deseja buscar: ");
                            String nome = sc.nextLine();
                            System.out.println();
                            List<Medico> lista1 = controlaMedico.listarPorParteDoNome(nome);
                            if (lista1.isEmpty()) {
                                System.out.println("Médico não encontrado.");
                            } else {
                                for (Medico med : lista1) {
                                    System.out.print("--------------------------------------");
                                    System.out.println("\n"+med.toString());
                                }
                                System.out.print("--------------------------------------\n");
                            } break;
                        case "2":
                            System.out.print("\nDigite a especialidade que deseja buscar: ");
                            String especialidade = sc.nextLine();
                            System.out.println();
                            List<Medico> listaesp = controlaMedico.listarPorEspecialidade(especialidade);
                            if (listaesp.isEmpty()) {
                                System.out.println("Médico não encontrado.");
                            } else {
                                for (Medico med2 : listaesp) {
                                    System.out.print("--------------------------------------");
                                    System.out.println("\n"+med2.toString());
                                }
                                System.out.print("--------------------------------------\n");
                            } break;
                        case "3":
                            System.out.print("\nDigite a clínica que deseja buscar: ");
                            String clinica = sc.nextLine();
                            System.out.println();
                            List<Medico> listaclin = controlaMedico.listarPorClinica(clinica);
                            if (listaclin.isEmpty()) {
                                System.out.println("Médico não encontrado.");
                            } else {
                                for (Medico med3 : listaclin) {
                                    System.out.print("--------------------------------------");
                                    System.out.println("\n"+med3.toString());
                                }
                                System.out.print("--------------------------------------\n");
                            } break;
                        case "4":
                            System.out.print("\nDigite o bairro que deseja buscar: ");
                            String bairro = sc.nextLine();
                            System.out.println();
                            List<Medico> listabairro = controlaMedico.listarPorBairro(bairro);
                            if (listabairro.isEmpty()) {
                                System.out.println("Médico não encontrado.");
                            } else {
                                for (Medico med4 : listabairro) {
                                    System.out.print("--------------------------------------");
                                    System.out.println("\n"+med4.toString());
                                }
                                System.out.print("--------------------------------------\n");
                            } break;

                        default:
                            System.out.println("\nDigite uma entrada válida");
                            break;
                    }
                    break;

                case "4":
                        System.out.println("\n--------AGENDAMENTO DE CONSULTA--------");
                    System.out.print("\nDigite o nome completo do paciente: ");
                    String nomePaciente = sc.nextLine();

                    Usuario usuario = controlaUsuario.buscarUsuarioPorNome(nomePaciente);

                    if (usuario != null) {
                        controlaConsulta.agendarConsulta(usuario, sc);
                    } else {
                        System.out.println("\nUsuário não encontrado. Certifique-se de que o paciente está cadastrado.");
                    }
                    break;

                case "5":
                    controlaConsulta.gerarRelatorio(sc);
                    break;

                case "6":
                        return;

                default:
                    System.out.println("\nDigite uma entrada válida");
                    break;

            }
                    } while (true);



    }
    public static void CadastrarMedico(Scanner sc) {
        ControlaMedico controlaMedico = new ControlaMedico();
        System.out.print("Nome completo: ");
        String nome = sc.nextLine();

        String dataNasc = null;
        boolean dataValida = false;
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        formato.setLenient(false);

        while (!dataValida) {
            System.out.print("Data de nascimento (dd/MM/yyyy): ");
            dataNasc = sc.nextLine();
            try {
                formato.parse(dataNasc);
                dataValida = true;
            } catch (ParseException e) {
                System.out.println("Data inválida, tente novamente no formato dd/MM/yyyy.");
            }
        }
        System.out.print("Celular: ");
        String celular = sc.nextLine();
        System.out.print("E-mail: ");
        String email = sc.nextLine();
        System.out.print("Especialidade: ");
        String especialidade = sc.nextLine();
        System.out.print("CRM: ");
        String crm = sc.nextLine();
        System.out.print("Clinica: ");
        String clinica = sc.nextLine();
        System.out.print("Cidade: ");
        String cidade = sc.nextLine();
        System.out.print("Rua/Avenida: ");
        String rua = sc.nextLine();
        System.out.print("Bairro: ");
        String bairro = sc.nextLine();
        System.out.print("Número: ");
        String nmrEndereco = sc.nextLine();
        System.out.print("Plano de Sáude: ");
        String aceitaPlano = sc.nextLine();
        Medico med = new Medico(nome, dataNasc, celular, email, especialidade, crm, clinica, cidade, rua, bairro, nmrEndereco, aceitaPlano);
        controlaMedico.adicionarMedico(med);
    }

    public static void CadastrarUsuario(Scanner sc) {
        ControlaUsuario controlaUsuario = new ControlaUsuario();

        System.out.print("Nome completo: ");
        String nome = sc.nextLine();

        String dataNasc = null;
        boolean dataValida = false;
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        formato.setLenient(false);

        while (!dataValida) {
            System.out.print("Data de nascimento (dd/MM/yyyy): ");
            dataNasc = sc.nextLine();
            try {
                formato.parse(dataNasc);
                dataValida = true;
            } catch (ParseException e) {
                System.out.println("Data inválida, tente novamente no formato dd/MM/yyyy.");
            }
        }
        System.out.print("Celular: ");
        String celular = sc.nextLine();
        System.out.print("E-mail: ");
        String email = sc.nextLine();

        Usuario usuario = new Usuario(nome, dataNasc, celular, email);
        controlaUsuario.adicionarUsuario(usuario);
    }



}