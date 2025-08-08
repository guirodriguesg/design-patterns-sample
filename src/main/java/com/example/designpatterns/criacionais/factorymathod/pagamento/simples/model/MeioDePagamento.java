package com.example.designpatterns.criacionais.factorymathod.pagamento.simples.model;

public abstract class MeioDePagamento {

    public abstract void processarPagamento();

    public abstract String getDescricao();
}
