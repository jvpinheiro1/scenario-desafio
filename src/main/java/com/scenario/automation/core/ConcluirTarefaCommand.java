package com.scenario.automation.core;

public class ConcluirTarefaCommand implements Task {
    private static final long serialVersionUID = 1L;
    private Long id;

    public ConcluirTarefaCommand(Long id) {
        this.id = id;
    }

    @Override
    public String execute(TarefaRepositoryPort tarefaRepository){
        tarefaRepository.concluirTarefa(id);
        return "Tarefa com ID " + id + " concluída.";
    }

}
