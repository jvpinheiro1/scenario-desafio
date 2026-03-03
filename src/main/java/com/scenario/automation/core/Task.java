package com.scenario.automation.core;

public interface Task extends java.io.Serializable{
    Object execute(TarefaRepositoryPort repository);

}
