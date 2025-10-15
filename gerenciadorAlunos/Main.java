package AVANCADO.her_stringBuilder;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner w = new Scanner(System.in);

        // Para guardar os dados
        GerenciadorDeAlunos gerenciador = new GerenciadorDeAlunos();

        final int numCadastro = 2;
        System.out.println("--- INÍCIO DO CADASTRO DE " + numCadastro + " ALUNOS ---");

        for (int i = 0; i < numCadastro; i++) {
            System.out.println("\n[ CADASTRO #" + (i + 1) + " ]");

            String nome = "";
            int idade = 0;
            int matricula = 0;

            try {
                System.out.print("Digite o nome: ");
                nome = w.nextLine();

                System.out.print("Digite a idade: ");
                idade = w.nextInt();

                System.out.print("Digite a matrícula: ");
                matricula = w.nextInt();

                // Para a quebra de linha
                w.nextLine();

                Aluno novoAluno = new Aluno(nome, idade, matricula);

                // Adiciona o objeto ao gerenciador, minha lista
                gerenciador.adicionarAluno(novoAluno);

            } catch (InputMismatchException e) {
                // Tratamento
                System.out.println("\nPor favor, digite números válidos para Idade e Matrícula.");
                w.nextLine();
                i--; // Para a correção
            }
        }

        // Relatório final
        System.out.println(gerenciador.listarTodosAlunos());

        w.close();
    }
}