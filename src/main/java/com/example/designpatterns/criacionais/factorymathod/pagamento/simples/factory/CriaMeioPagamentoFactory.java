package com.example.designpatterns.criacionais.factorymathod.pagamento.simples.factory;

import com.example.designpatterns.criacionais.factorymathod.pagamento.simples.model.Cartao;
import com.example.designpatterns.criacionais.factorymathod.pagamento.simples.model.Dinheiro;
import com.example.designpatterns.criacionais.factorymathod.pagamento.simples.model.MeioDePagamento;
import com.example.designpatterns.criacionais.factorymathod.pagamento.simples.model.Pix;

public class CriaMeioPagamentoFactory {

    public static MeioDePagamento processarPagamento(String taxa) {
        System.out.println("Processando pagamento...");
        MeioDePagamento meioDePagamento = null;
        if (taxa.equalsIgnoreCase("cartao")) {
            meioDePagamento = new Cartao();
        } else if (taxa.equalsIgnoreCase("boleto")) {
            meioDePagamento = new Dinheiro();
        } else {
            meioDePagamento = new Pix();
        }

        meioDePagamento.processarPagamento();
        meioDePagamento.getDescricao();

        return meioDePagamento;
    }

}
