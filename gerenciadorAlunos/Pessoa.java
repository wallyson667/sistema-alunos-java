package AVANCADO.her_stringBuilder;

public class Pessoa {

    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }


    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome.trim();
        } else {
            System.err.println("ERRO: O nome não pode ser vazio.");
        }
    }

    public void setIdade(int idade) {
        if (idade > 0 && idade < 120) {
            this.idade = idade;
        } else {
            System.err.println("ERRO: Idade inválida.");
        }
    }

    public String exibirDados() {
        StringBuilder dados = new StringBuilder();
        dados.append("Nome: ").append(this.nome);
        dados.append(" | ").append("Idade: ").append(this.idade);
        return dados.toString();
    }
}
