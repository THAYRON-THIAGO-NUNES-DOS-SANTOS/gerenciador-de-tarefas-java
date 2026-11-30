package br.com.thayron.gerenciadordetarefas;

public class Tarefa {
    private final int id;
    private final String descricao;
    private boolean concluida;

    public Tarefa(int id, String descricao) {
        this.id = id;
        this.descricao = descricao;
        this.concluida = false;
    }

    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void concluir() {
        concluida = true;
    }

    @Override
    public String toString() {
        String status = concluida ? "Concluída" : "Pendente";
        return id + " - " + descricao + " [" + status + "]";
    }
}
