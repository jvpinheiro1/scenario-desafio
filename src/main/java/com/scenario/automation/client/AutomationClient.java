package com.scenario.automation.client;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import com.scenario.automation.core.Task;

public class AutomationClient {
    public void sendTask(String host, int port, Task task) {
        try (Socket socket = new Socket(host, port); ObjectOutputStream objectOutputStream = new ObjectOutputStream(socket.getOutputStream())) {
            objectOutputStream.writeObject(task);
            objectOutputStream.flush();
            ObjectInputStream objectInputStream = new ObjectInputStream(socket.getInputStream());
            Object resultado = objectInputStream.readObject();
            System.out.println("Resultado do servidor: " + resultado);
        } catch (java.io.IOException e) {
            System.err.println("Erro ao processar o servidor: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("Classe não encontrada: " + e.getMessage());
        }
    }

}
