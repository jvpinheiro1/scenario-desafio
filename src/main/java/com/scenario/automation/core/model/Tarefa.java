package com.scenario.automation.core.model;

public class Tarefa  implements java.io.Serializable{
    private Long Id;
    private String titulo;
    private String descricao;
    private boolean concluida;

    public Tarefa() {
    }
    
    public Tarefa( String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
    }

    public Long getId() {
        return Id;
    }
    public void setId(Long id) {
        Id = id;
    }
   
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public boolean isConcluida() {
        return concluida;
    }
    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }
    
    @Override
    public String toString() {
        return "Tarefa{id=" + Id + ", titulo='" + titulo + "', descricao='" + descricao + "', concluida=" + concluida + "}";
    }
    


}
