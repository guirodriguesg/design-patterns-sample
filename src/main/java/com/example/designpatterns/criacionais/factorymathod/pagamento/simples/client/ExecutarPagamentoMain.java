package com.example.designpatterns.criacionais.factorymathod.pagamento.simples.client;

import com.example.designpatterns.criacionais.factorymathod.pagamento.simples.factory.CriaMeioPagamentoFactory;
import com.example.designpatterns.criacionais.factorymathod.pagamento.simples.model.MeioDePagamento;

public class ExecutarPagamentoMain {

    public static void main(String[] args) {
        MeioDePagamento cartao = CriaMeioPagamentoFactory.processarPagamento("cartao");
        System.out.println(cartao.getDescricao());

        MeioDePagamento dinheiro = CriaMeioPagamentoFactory.processarPagamento("boleto");
        System.out.println(dinheiro.getDescricao());

        MeioDePagamento pix = CriaMeioPagamentoFactory.processarPagamento("");
        System.out.println(pix.getDescricao());

    }
}
