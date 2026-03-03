package com.scenario.automation.client;

import com.scenario.automation.core.ListarTarefaCommand;

public class MainClient { 
    public static void main(String[] args) {
        AutomationClient client = new AutomationClient();
        // Cria
       // client.sendTask("localhost", 12345, new CriarTarefaCommand("Comprar leite", "2 litros"));
       // client.sendTask("localhost", 12345, new CriarTarefaCommand("Comprar pão", "1 pão"));
       // client.sendTask("localhost", 12345, new CriarTarefaCommand("Comprar ovos", "12 unidades"));
       // client.sendTask("localhost", 12345, new CriarTarefaCommand("Comprar queijo", "100g"));

        // Lista todos
        client.sendTask("localhost", 12345, new ListarTarefaCommand());

        // Busca por ID
       // client.sendTask("localhost", 12345, new ListarTarefaById(2L));

        // Conclui
        //client.sendTask("localhost", 12345, new ConcluirTarefaCommand(1L));

        //client.sendTask("localhost", 12345, new ExcluirTarefaCommand(1L));
    }

}
