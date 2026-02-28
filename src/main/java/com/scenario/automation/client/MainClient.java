package com.scenario.automation.client;

import com.scenario.automation.core.CriarTarefaCommand;
import com.scenario.automation.core.ListarTarefaCommand;

public class MainClient { 
    public static void main(String[] args) {
        AutomationClient client = new AutomationClient();
        CriarTarefaCommand criarTarefaCommand = new CriarTarefaCommand("Comprar leite", "Comprar 2 litros de leite no supermercado");
        client.sendTask("localhost", 12345, criarTarefaCommand);
        ListarTarefaCommand listarTarefaCommand = new ListarTarefaCommand();
        client.sendTask("localhost", 12345, listarTarefaCommand);
    }

}
