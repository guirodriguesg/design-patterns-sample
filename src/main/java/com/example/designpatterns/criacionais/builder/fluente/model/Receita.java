package com.example.designpatterns.criacionais.builder.fluente.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Receita {

    private String nome;
    private String tipo;
    private BigDecimal valor;
    private LocalDateTime dataRecebimento;
    private String descricao;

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

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDateTime getDataRecebimento() {
        return dataRecebimento;
    }

    public void setDataRecebimento(LocalDateTime dataRecebimento) {
        this.dataRecebimento = dataRecebimento;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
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
}
