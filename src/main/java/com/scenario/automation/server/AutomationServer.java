package com.scenario.automation.server;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.scenario.automation.core.Task;
import com.scenario.automation.server.repository.TarefaRepository;


public class AutomationServer {

    private final TarefaRepository tarefaRepository = new TarefaRepository();

    public AutomationServer() {
        tarefaRepository.inicializarBanco();
    }

    public void start(int port) {
        ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor();
        // ExecutorService executorService = Executors.newFixedThreadPool(10);

        try(ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Servidor rodando na porta" + port);
            
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Novo cliente conetado: "  + clientSocket.getInetAddress());
                executorService.submit(() -> {
                    try (Socket socket = clientSocket) {
                        ObjectInputStream objectInputStream = new ObjectInputStream(socket.getInputStream());
                        Task taskRecebida = (Task) objectInputStream.readObject();
                        Object resultado = taskRecebida.execute(tarefaRepository);
                        ObjectOutputStream objectOutputStream = new ObjectOutputStream(socket.getOutputStream());
                        objectOutputStream.writeObject(resultado); 
                       
                    } catch(java.io.IOException e ) {
                        System.err.println("Erro no processar cliente: " + e.getMessage());
                    } catch(ClassNotFoundException e){
                        System.err.println("Pedido não encontrado: " + e.getMessage());
                    }
                });
            }
        } catch (java.io.IOException e) {
            System.err.println("Erro de inicialização do servidor: " + e.getMessage());
        }
    
    }
}

