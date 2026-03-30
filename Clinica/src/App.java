import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Clinica cl = new Clinica();

        int opcao;

        do {
            System.out.println("-=- Clínica médica -=-");
            System.out.println("->1<- Cadastrar Paciente");
            System.out.println("->2<- Cadastrar Médico");
            System.out.println("->3<- Agendar Consultas");
            System.out.println("->4<- Listar Paciente");
            System.out.println("->5<- Listar Medicos");
            System.out.println("->6<- Listar Consultas");
            System.out.println("->0<- Fechar Console");

            System.err.print("Digite sua opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\nCadastro paciente:");
                    System.out.print("ID: ");
                    int idP = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String nomeP = sc.nextLine();
                    

                    System.out.print("Idade: ");
                    int idadeP = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Telefone: ");
                    String telefoneP = sc.nextLine();

                    Paciente paciente = new Paciente(idP, nomeP, idadeP, telefoneP);
                    cl.cadastrarPaciente(paciente);
                    break;

                case 2:
                    System.out.println("\nCadastro médico:");
                    System.out.print("ID: ");
                    int idM = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Especialidade: ");
                    String especialidadeM = sc.nextLine();

                    System.out.print("Nome: ");
                    String nomeM = sc.nextLine();

                    System.out.print("Idade: ");
                    int idadeM = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Telefone: ");
                    String telefoneM = sc.nextLine();

                    Medico medico = new Medico(idM, especialidadeM, nomeM, idadeM, telefoneM);
                    cl.cadastrarMedico(medico);
                    break;

                case 3:
                    System.out.println("\nAgendamento:");
                    System.out.print("ID consulta: ");
                    int idC = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Data da consulta: ");
                    String dataC = sc.nextLine();

                    System.out.print("ID paciente: ");
                    int buscarPaciente = sc.nextInt();

                    System.out.print("ID médico: ");
                    int buscarMedico = sc.nextInt();

                    Paciente pacienteC = null;
                    Medico medicoC = null;

                    for(Paciente p: cl.getPacientes()) {
                        if (p.getId() == buscarPaciente){
                            pacienteC = p;
                        }
                    }

                    for(Medico m: cl.getMedicos()) {
                        if (m.getId() == buscarMedico) { 
                            medicoC = m;
                        }
                    }

                    if (pacienteC != null && medicoC != null) {
                        Consulta consulta = new Consulta(idC, dataC, pacienteC, medicoC);
                        cl.agendarConsulta(consulta);

                    } else {
                        System.out.println("Erro! Paciente ou Médico não existe.");
                    }
                    break;

                case 4:
                    cl.listarPacientes();
                    break;

                case 5:
                    cl.listarMedicos();
                    break;

                case 6:
                    cl.listarConsultas();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Número invalido. Tente novamente");
                    break;

    
            }

            

        } while(opcao != 0);
        sc.close();
    }
}
