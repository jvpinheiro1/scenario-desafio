package com.scenario.automation.core;

import com.scenario.automation.core.model.Tarefa;

public class CriarTarefaCommand implements Task {
    private static final long serialVersionUID = 1L;

    private String titulo;
    private String descricao;
    

    public CriarTarefaCommand(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
    }

    @Override
    public Tarefa execute(TarefaRepositoryPort tarefaRepository) {
        Tarefa novaTarefa = new Tarefa(titulo, descricao);
        System.out.println(novaTarefa);
        System.out.println("[Servidor] Tarefa salva no banco via rede: " + this.titulo);
        Tarefa tarefaSalva = tarefaRepository.salvarTarefa(novaTarefa);
        return tarefaSalva;
    }
}
