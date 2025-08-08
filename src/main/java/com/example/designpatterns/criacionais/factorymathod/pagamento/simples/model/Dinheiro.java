package com.example.designpatterns.criacionais.factorymathod.pagamento.simples.model;

public class Dinheiro extends MeioDePagamento {
    @Override
    public void processarPagamento() {
        System.out.println("Pagamento realizado com Dinheiro.");
    }

    @Override
    public String getDescricao() {
        return "DINHEIRO";
    }

}
