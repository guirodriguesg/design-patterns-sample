package com.example.designpatterns.criacionais.factorymathod.pagamento.meiosimples.model;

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
