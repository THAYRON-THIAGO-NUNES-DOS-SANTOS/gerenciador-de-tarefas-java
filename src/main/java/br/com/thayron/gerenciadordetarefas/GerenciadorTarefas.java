package br.com.thayron.gerenciadordetarefas;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorTarefas {
    private final List<Tarefa> tarefas = new ArrayList<>();
    private int proximoId = 1;

    public void adicionar(String descricao) {
        tarefas.add(new Tarefa(proximoId++, descricao));
        System.out.println("Tarefa adicionada com sucesso!");
    }

    public void listar() {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
            return;
        }

        System.out.println("\n--- LISTA DE TAREFAS ---");
        for (Tarefa tarefa : tarefas) {
            System.out.println(tarefa);
        }
    }

    public void concluir(int id) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getId() == id) {
                tarefa.concluir();
                System.out.println("Tarefa concluída!");
                return;
            }
        }

        System.out.println("Tarefa não encontrada.");
    }

    public void remover(int id) {
        boolean removida = tarefas.removeIf(tarefa -> tarefa.getId() == id);

        if (removida) {
            System.out.println("Tarefa removida!");
        } else {
            System.out.println("Tarefa não encontrada.");
        }
    }
}
