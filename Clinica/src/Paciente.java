public class Paciente extends Pessoa{
    private int id;


    public Paciente (int id, String nome, int idade, String telefone) {
        super(nome, idade, telefone);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return getNome();
    }
}


