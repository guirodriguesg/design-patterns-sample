package com.example.designpatterns.criacionais.prototype.deepShallow.model;

public class Setor implements Cloneable {

    private String nome;
    private String descricao;

    public Setor(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public Setor clone() throws CloneNotSupportedException {
        return (Setor) super.clone();
    }

    @Override
    public String toString() {
        return "Setor{" +
                "nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                '}';
    }
}
