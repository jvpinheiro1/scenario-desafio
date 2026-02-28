package com.scenario.automation.client;

import java.io.ObjectOutputStream;
import java.net.Socket;

import com.scenario.automation.core.Task;

public class AutomationClient {
    public void sendTask(String host, int port, Task task) {
        try (Socket socket = new Socket(host, port); ObjectOutputStream objectOutputStream = new ObjectOutputStream(socket.getOutputStream())) {
            objectOutputStream.writeObject(task);
            objectOutputStream.flush();
        } catch (java.io.IOException e) {
            System.err.println("Erro ao processar o servidor: " + e.getMessage());
        }
    }

}
