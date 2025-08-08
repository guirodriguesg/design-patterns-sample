package com.example.designpatterns.criacionais.builder.padrao.director;

import com.example.designpatterns.criacionais.builder.padrao.builder.ReceitaBuilder;
import com.example.designpatterns.criacionais.builder.padrao.model.Receita;

public class ReceitaDiretor {

    private final ReceitaBuilder receitaBuilder;

    public ReceitaDiretor(ReceitaBuilder receitaBuilder) {
        this.receitaBuilder = receitaBuilder;
    }

    public void construirReceita() {
        receitaBuilder.buildNome();
        receitaBuilder.buildTipo();
        receitaBuilder.buildValor();
        receitaBuilder.buildDataRecebimento();
        receitaBuilder.buildDescricao();
    }

    public Receita buidReceita() {
        return receitaBuilder.getReceita();
    }

}
