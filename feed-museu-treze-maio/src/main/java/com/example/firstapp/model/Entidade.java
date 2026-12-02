package com.example.firstapp.model;

// Base das classes que viram tabela no banco (Usuario, Categoria e Noticia).
// Todas tinham o mesmo id com get/set, então ficou aqui num lugar só.
public abstract class Entidade {
    private Integer id;

    public Entidade() {}

    public Entidade(Integer id) {
        this.id = id;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    // Cada classe filha diz como quer ser chamada nas mensagens da tela
    public abstract String getDescricao();
}
