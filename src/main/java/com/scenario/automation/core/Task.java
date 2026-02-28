package com.scenario.automation.core;

import com.scenario.automation.server.repository.TarefaRepository;

public interface Task extends java.io.Serializable{
    void execute(TarefaRepository tarefaRepository);

    // default void deletar(TarefaRepository tarefaRepository, Long id) {
    //     tarefaRepository.excluirTarefa(id);
    // }

    // default void listar(TarefaRepository tarefaRepository) {
    //     List<Tarefa> tarefas = tarefaRepository.listarTarefas();
    //     tarefas.forEach(t -> System.out.println("Tarefa: " + t.getTitulo()));
    // }

}
