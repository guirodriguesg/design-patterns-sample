package com.example.designpatterns.criacionais.factorymathod.pagamento.padrao.model;

import com.example.designpatterns.criacionais.factorymathod.pagamento.padrao.MeioDePagamento;

public class Cartao implements MeioDePagamento {
    @Override
    public void processarPagamento() {
        System.out.println("Pagamento realizado com Cartão.");
    }

    @Override
    public String getDescricao() {
        return "CARTAO";
    }
}
