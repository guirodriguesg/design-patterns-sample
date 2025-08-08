package com.example.designpatterns.criacionais.builder.funcional.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Receita {

    private final String nome;
    private final String tipo;
    private final BigDecimal valor;
    private final LocalDateTime dataRecebimento;
    private final String descricao;

    public Receita(String nome, String tipo, BigDecimal valor, LocalDateTime dataRecebimento, String descricao) {
        this.nome = nome;
        this.tipo = tipo;
        this.valor = valor;
        this.dataRecebimento = dataRecebimento;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }
    public String getTipo() {
        return tipo;
    }
    public BigDecimal getValor() {
        return valor;
    }
    public LocalDateTime getDataRecebimento() {
        return dataRecebimento;
    }
    public String getDescricao() {
        return descricao;
    }


    @Override
    public String toString() {
        return "Receita{" +
                "nome='" + nome + '\'' +
                ", tipo='" + tipo + '\'' +
                ", valor=" + valor +
                ", dataRecebimento=" + dataRecebimento +
                ", descricao='" + descricao + '\'' +
                '}';
    }

    public static class ReceitaBuilder {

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
}
