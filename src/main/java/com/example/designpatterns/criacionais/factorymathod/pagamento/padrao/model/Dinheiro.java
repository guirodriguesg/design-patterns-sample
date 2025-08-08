package com.example.designpatterns.criacionais.factorymathod.pagamento.padrao.model;

import com.example.designpatterns.criacionais.factorymathod.pagamento.padrao.MeioDePagamento;

public class Dinheiro implements MeioDePagamento {
    @Override
    public void processarPagamento() {
        System.out.println("Pagamento realizado com Dinheiro.");
    }

    @Override
    public String getDescricao() {
        return "DINHEIRO";
    }
}
