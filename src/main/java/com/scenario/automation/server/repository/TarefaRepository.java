package com.scenario.automation.server.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import com.scenario.automation.core.TarefaRepositoryPort;
import com.scenario.automation.core.model.Tarefa;

public class TarefaRepository implements TarefaRepositoryPort{
    private java.sql.Connection getConnection() throws java.sql.SQLException {
    //    return java.sql.DriverManager.getConnection("jdbc:h2:mem:scenariodb;DB_CLOSE_DELAY=-1", "sa", "");
        return java.sql.DriverManager.getConnection("jdbc:sqlite:demo/tarefas.db");
    }
    public void inicializarBanco(){
        try (Connection connection = getConnection()) {
            String sql = "CREATE TABLE IF NOT EXISTS TAREFA (ID INTEGER PRIMARY KEY AUTOINCREMENT,TITULO VARCHAR(255) NOT NULL, DESCRICAO VARCHAR(500),  CONCLUIDA BOOLEAN DEFAULT FALSE)";
            // org.h2.tools.Server.createWebServer("-web", "-webPort", "8082").start();
            connection.createStatement().execute(sql);
            System.out.println("Banco de dados inicializado com sucesso.");
        } catch (Exception e) {
            throw new RuntimeException("Falha ao inicializar o banco de dados: " + e);
        }
    }

    public Tarefa salvarTarefa(Tarefa novaTarefa){
        String sql = "INSERT INTO TAREFA (TITULO, DESCRICAO) VALUES (?, ?)";
        try ( Connection connection = getConnection()) {
            var stmt = connection.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, novaTarefa.getTitulo());
            stmt.setString(2, novaTarefa.getDescricao());   
            stmt.executeUpdate();
            // id gerado e atribuir à tarefa
            var generatedKeys = stmt.getGeneratedKeys();
            if (generatedKeys.next()) { 
                novaTarefa.setId(generatedKeys.getLong(1));
            }      
            System.out.println("Tarefa salva com ID: " + novaTarefa.getId());
            return novaTarefa;      
        } catch (Exception e) {
            throw new RuntimeException("Falha ao salvar tarefa: " + e);
        }
    }

    public Tarefa listarTarefaById(Long id) {
        String sql = "SELECT ID, TITULO, DESCRICAO, CONCLUIDA FROM TAREFA WHERE ID = ?";
        try (Connection connection = getConnection()) {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Tarefa tarefa = new Tarefa();
                tarefa.setId(rs.getLong("ID"));
                tarefa.setTitulo(rs.getString("TITULO"));
                tarefa.setDescricao(rs.getString("DESCRICAO"));
                tarefa.setConcluida(rs.getBoolean("CONCLUIDA"));
                return tarefa;
            } else {
                throw new RuntimeException("Tarefa não encontrada com ID: " + id);
            }
        } catch (Exception e) {
            throw new RuntimeException("Falha ao listar tarefa por ID: " + e);
        }
    }

    public List<Tarefa> listarTarefas() {
        String sql = "SELECT ID, TITULO, DESCRICAO, CONCLUIDA FROM TAREFA";
        try (Connection connection = getConnection()) {
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            List<Tarefa> tarefas = new java.util.ArrayList<>();
            while (rs.next()) {
                Tarefa tarefa = new Tarefa();
                tarefa.setId(rs.getLong("ID"));
                tarefa.setTitulo(rs.getString("TITULO"));
                tarefa.setDescricao(rs.getString("DESCRICAO"));
                tarefa.setConcluida(rs.getBoolean("CONCLUIDA"));
                tarefas.add(tarefa);
            }
            System.out.println("Total de tarefas listadas: " + tarefas.size());
            return tarefas;
        } catch (Exception e) {
            throw new RuntimeException("Falha ao listar tarefas: " + e);
        }
    }

    public void concluirTarefa(Long id) {
        String sql = "UPDATE TAREFA SET CONCLUIDA = TRUE WHERE ID = ?";
        try (Connection connection = getConnection()) {
            var stmt = connection.prepareStatement(sql);
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Falha ao concluir tarefa: " + e);
        }
    }

    public void excluirTarefa(Long id) {
        String sql = "DELETE FROM TAREFA WHERE ID = ?";
        try (Connection connection = getConnection()) {
            var stmt = connection.prepareStatement(sql);
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Falha ao excluir tarefa: " + e);
        }
    }
}
