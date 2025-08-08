package com.example.designpatterns.criacionais.factorymathod.pagamento.meiosimples.factory;

import com.example.designpatterns.criacionais.factorymathod.pagamento.meiosimples.model.MeioDePagamento;

abstract class CriaMeioPagamentoFactory {

    protected abstract MeioDePagamento criarPagamento(String taxa);

    public MeioDePagamento processarPagamento(String taxa) {
        System.out.println("Processando pagamento...");
        MeioDePagamento meioDePagamento = criarPagamento(taxa);

        meioDePagamento.processarPagamento();
        meioDePagamento.getDescricao();

        return meioDePagamento;
    }

}
