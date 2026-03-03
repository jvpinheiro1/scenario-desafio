package com.scenario.automation.core;

public class ExcluirTarefaCommand implements Task {
    private static final long serialVersionUID = 1L;
    private Long id;

    public ExcluirTarefaCommand(Long id) {
        this.id = id;
    }

    @Override
    public String execute(TarefaRepositoryPort tarefaRepository){
        tarefaRepository.excluirTarefa(id);
        return "Tarefa com ID " + id + " excluída.";
    }   
    
}
