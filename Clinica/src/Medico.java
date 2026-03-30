public class Medico extends Pessoa{
    private int id;
    private String especialidade;

    public Medico (int id, String especialidade, String nome, int idade, String telefone){
        super(nome, idade, telefone);
        this.id = id;
        this.especialidade = especialidade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public String toString() {
        return getNome();
    }
}
