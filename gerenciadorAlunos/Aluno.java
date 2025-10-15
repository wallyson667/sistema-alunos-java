package AVANCADO.her_stringBuilder;

public class Aluno extends Pessoa {

    private int matricula;

    public Aluno(String nome, int idade, int matricula) {
        super(nome, idade);
        this.matricula = matricula;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        if (matricula > 0) {
            this.matricula = matricula;
        } else {
            System.out.println("Matrícula deve ser um número positivo.");
        }
    }

    @Override
    public String exibirDados() {
        // Chamamos o método do Pai (super)
        String dadosPessoa = super.exibirDados();
        // Adicionar matricula
        return dadosPessoa + " | Matrícula: " + this.matricula;
    }
}