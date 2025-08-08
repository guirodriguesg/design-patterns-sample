package com.example.designpatterns.criacionais.factorymathod.pagamento.padrao.model;

import com.example.designpatterns.criacionais.factorymathod.pagamento.padrao.MeioDePagamento;

public class Pix implements MeioDePagamento {
    @Override
    public void processarPagamento() {
        System.out.println("Pagamento realizado com pix.");
    }

    @Override
    public String getDescricao() {
        return "PIX";
    }
}
