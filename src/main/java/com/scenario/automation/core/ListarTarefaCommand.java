package com.scenario.automation.core;

import java.util.List;

import com.scenario.automation.core.model.Tarefa;

public class ListarTarefaCommand implements Task {
    private static final long serialVersionUID = 1L;
    


    @Override
    public List<Tarefa> execute(TarefaRepositoryPort tarefaRepository) {
        List<Tarefa> tarefas = tarefaRepository.listarTarefas();
        tarefas.forEach(t -> System.out.println("Tarefa: " + t.getTitulo()));
        return tarefas;
    }
}
