package com.example.designpatterns.criacionais.factorymathod.pagamento.meiosimples.model;

public class Cartao extends MeioDePagamento {
    @Override
    public void processarPagamento() {
        System.out.println("Pagamento realizado com Cartão.");
    }

    @Override
    public String getDescricao() {
        return "CARTAO";
    }

}
