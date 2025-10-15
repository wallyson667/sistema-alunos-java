package AVANCADO.her_stringBuilder;

import java.util.ArrayList;
import java.util.List;

import java.lang.StringBuilder;

public class GerenciadorDeAlunos {

    private final List<Aluno> listaDeAlunos;

    public GerenciadorDeAlunos() {
        this.listaDeAlunos = new ArrayList<>();
    }

    public void adicionarAluno(Aluno aluno) {
        if (aluno != null) {
            this.listaDeAlunos.add(aluno);
            System.out.println("-> Aluno " + aluno.getNome() + " cadastrado!");
        }
    }


    public String listarTodosAlunos() {
        if (listaDeAlunos.isEmpty()) {
            return "Nenhum aluno cadastrado no sistema.";
        }
        // Stringbuilder para saída eficiente.
        StringBuilder relatorio = new StringBuilder("\n--- RELATÓRIO DE ALUNOS CADASTRADOS ---\n");

        for (Aluno aluno : listaDeAlunos) {
            relatorio.append(aluno.exibirDados()).append("\n");
        }
        return relatorio.toString();
    }
}
