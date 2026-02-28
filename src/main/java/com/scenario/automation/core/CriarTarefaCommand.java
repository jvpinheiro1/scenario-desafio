package com.scenario.automation.core;

import com.scenario.automation.server.model.Tarefa;
import com.scenario.automation.server.repository.TarefaRepository;

public class CriarTarefaCommand implements Task, java.io.Serializable {
    private String titulo;
    private String descricao;
    

    public CriarTarefaCommand(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
    }

    public void execute(TarefaRepository tarefaRepository) {
        Tarefa novaTarefa = new Tarefa(titulo, descricao);
        System.out.println(novaTarefa);
        tarefaRepository.salvarTarefa(novaTarefa);
        System.out.println("[Servidor] Tarefa salva no banco via rede: " + this.titulo);
    }
    


}
