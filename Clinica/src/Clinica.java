import java.util.ArrayList;
import java.util.HashMap;

public class Clinica {
    private ArrayList<Paciente> pacientes = new ArrayList<>();
    private ArrayList<Medico> medicos = new ArrayList<>();
    private HashMap<Integer, Consulta> consultas = new HashMap<>();

    public void cadastrarPaciente(Paciente paciente){
        pacientes.add(paciente);
    }

    public void cadastrarMedico(Medico medico) {
        medicos.add(medico);
    }

    public void agendarConsulta(Consulta consulta){ 
        consultas.put(consulta.getId(), consulta);
    }

    public void listarPacientes() {
        for(Paciente p: pacientes){
            System.out.println("\nId: " + p.getId() + " | Nome paciente: " + p.getNome() + "| Telefone: " + p.getTelefone());
        }
    }

    public void listarMedicos() {
        for(Medico m: medicos){
            System.out.println("\nId: " + m.getId() + " | Nome médico: " + m.getNome() + "| Especialidade: " + m.getEspecialidade());
        }
    }

    public void listarConsultas() {
        for(Consulta c: consultas.values()){
            System.out.println("\nId: " + c.getId() + "| Data: " + c.getData() + "| Paciente: "+ c.getPaciente()  + " | médico: " + c.getMedico());
        }
    }

    public ArrayList<Paciente> getPacientes() {
        return pacientes;
    }

    public ArrayList<Medico> getMedicos() {
        return medicos;
    }
    
}

