package com.scenario.automation.core;

import com.scenario.automation.core.model.Tarefa;

public class ListarTarefaById implements Task{
    private static final long serialVersionUID = 1L;
    private Long id;

        public ListarTarefaById(Long id) {
            this.id = id;
        }
    
    @Override
    public Tarefa execute(TarefaRepositoryPort tarefaRepository) {
        Tarefa tarefa = tarefaRepository.listarTarefaById(id);
        System.out.println("Tarefa: " + tarefa.getTitulo());
        return tarefa;
    }
}
