package com.scenario.automation.core;

import java.util.List;

import com.scenario.automation.server.model.Tarefa;
import com.scenario.automation.server.repository.TarefaRepository;

public class ListarTarefaCommand implements Task, java.io.Serializable {
    public void execute(TarefaRepository tarefaRepository) {
        List<Tarefa> tarefas = tarefaRepository.listarTarefas();
        tarefas.forEach(t -> System.out.println("Tarefa: " + t.getTitulo()));
    }

}
