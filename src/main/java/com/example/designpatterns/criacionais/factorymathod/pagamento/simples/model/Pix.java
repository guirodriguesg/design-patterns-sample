package com.example.designpatterns.criacionais.factorymathod.pagamento.simples.model;

public class Pix extends MeioDePagamento {

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento realizado com pix.");
    }

    @Override
    public String getDescricao() {
        return "PIX";
    }

}
