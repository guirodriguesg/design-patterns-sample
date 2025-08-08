package com.example.designpatterns.criacionais.builder.fluente.builder;

import com.example.designpatterns.criacionais.builder.fluente.model.Receita;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ReceitaBuilder {

    private String nome;
    private String tipo;
    private BigDecimal valor;
    private LocalDateTime dataRecebimento;
    private String descricao;

    public ReceitaBuilder comNome(String nome) {
        this.nome = nome;
        return this;
    }

    public ReceitaBuilder comTipo(String tipo) {
        this.tipo = tipo;
        return this;
    }

    public ReceitaBuilder comValor(BigDecimal valor) {
        this.valor = valor;
        return this;
    }

    public ReceitaBuilder comDataRecebimento(LocalDateTime dataRecebimento) {
        this.dataRecebimento = dataRecebimento;
        return this;
    }

    public ReceitaBuilder comDescricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

    public Receita build() {
        return new Receita(nome, tipo, valor, dataRecebimento, descricao);
    }
}
