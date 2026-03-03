package com.scenario.automation.core;

import java.util.List;

import com.scenario.automation.core.model.Tarefa;

public interface TarefaRepositoryPort {
    Tarefa salvarTarefa(Tarefa tarefa);
    List<Tarefa> listarTarefas();
    void excluirTarefa(Long id);
    void concluirTarefa(Long id);
    // concluirTarefa(Long id);
    Tarefa listarTarefaById(Long id);
}
