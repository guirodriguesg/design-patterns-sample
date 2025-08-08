package com.example.designpatterns.criacionais.factorymathod.pagamento.padrao.factory;

import com.example.designpatterns.criacionais.factorymathod.pagamento.padrao.MeioDePagamento;

abstract class CriaMeioPagamentoFactory {

    protected abstract MeioDePagamento criarPagamento();

    public MeioDePagamento processarPagamento() {
        System.out.println("Processando pagamento...");
        MeioDePagamento meioDePagamento = criarPagamento();

        meioDePagamento.processarPagamento();
        meioDePagamento.getDescricao();

        return meioDePagamento;
    }

}
