package com.example.firstapp.model;

public class Categoria extends Entidade {
    private String nome;

    public Categoria() {}

    public Categoria(Integer id, String nome) {
        super(id);
        this.nome = nome;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    @Override
    public String toString() { return nome; }

    @Override
    public String getDescricao() { return "categoria \"" + nome + "\""; }
}
