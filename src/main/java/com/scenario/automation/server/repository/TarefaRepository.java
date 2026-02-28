package com.scenario.automation.server.repository;

import java.sql.Connection;
import java.util.List;

import com.scenario.automation.server.model.Tarefa;

public class TarefaRepository {
    private java.sql.Connection getConnection() throws java.sql.SQLException {
        return java.sql.DriverManager.getConnection("jdbc:h2:mem:scenariodb;DB_CLOSE_DELAY=-1", "sa", "");
    }

    public void inicializarBanco(){
        try (Connection connection = getConnection()) {
            String sql = "CREATE TABLE IF NOT EXISTS TAREFA (ID BIGINT AUTO_INCREMENT PRIMARY KEY,TITULO VARCHAR(255) NOT NULL, DESCRICAO VARCHAR(500),  CONCLUIDA BOOLEAN DEFAULT FALSE)";
            org.h2.tools.Server.createWebServer("-web", "-webPort", "8082").start();
            connection.createStatement().execute(sql);
            System.out.println("Banco de dados inicializado com sucesso.");
        } catch (Exception e) {
            throw new RuntimeException("Falha ao inicializar o banco de dados: " + e);
        }
    }

    public Tarefa salvarTarefa(Tarefa tarefa){
        String sql = "INSERT INTO TAREFA (TITULO, DESCRICAO, CONCLUIDA) VALUES (?, ?, ?)";
        try ( Connection connection = getConnection()) {
            var stmt = connection.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, tarefa.getTitulo());
            stmt.setString(2, tarefa.getDescricao());   
            stmt.setBoolean(3, tarefa.isConcluida());
            stmt.executeUpdate();
            // Obter o ID gerado e atribuir à tarefa
            var generatedKeys = stmt.getGeneratedKeys();
            if (generatedKeys.next()) { 
                tarefa.setId(generatedKeys.getLong(1));
            }
            return tarefa;
            
        } catch (Exception e) {
            throw new RuntimeException("Falha ao salvar tarefa: " + e);
        }
    }

    public List<Tarefa> listarTarefas() {
        String sql = "SELECT ID, TITULO, DESCRICAO, CONCLUIDA FROM TAREFA";
        try (Connection connection = getConnection()) {
            var stmt = connection.prepareStatement(sql);
            var rs = stmt.executeQuery();
            List<Tarefa> tarefas = new java.util.ArrayList<>();
            while (rs.next()) {
                Tarefa tarefa = new Tarefa();
                tarefa.setId(rs.getLong("ID"));
                tarefa.setTitulo(rs.getString("TITULO"));
                tarefa.setDescricao(rs.getString("DESCRICAO"));
                tarefa.setConcluida(rs.getBoolean("CONCLUIDA"));
                tarefas.add(tarefa);
            }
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
