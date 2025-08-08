package com.example.designpatterns.criacionais.builder.padrao.builder;

import com.example.designpatterns.criacionais.builder.padrao.model.Receita;

public abstract class ReceitaBuilder {

    protected final Receita receita;

    public ReceitaBuilder() {
        this.receita = new Receita();
    }

    public abstract void buildNome();

    public abstract void buildTipo();

    public abstract void buildValor();

    public abstract void buildDataRecebimento();

    public abstract void buildDescricao();

    public Receita getReceita() {
        return receita;
    }
}
