package com.example.designpatterns.criacionais.factorymathod.pagamento.meiosimples.client;

import com.example.designpatterns.criacionais.factorymathod.pagamento.meiosimples.factory.MeioPagamentoFactory;
import com.example.designpatterns.criacionais.factorymathod.pagamento.meiosimples.model.MeioDePagamento;

public class ExecutarPagamentoMain {

    public static void main(String[] args) {
        MeioPagamentoFactory pagamentoFactory = new MeioPagamentoFactory();

        MeioDePagamento cartao = pagamentoFactory.processarPagamento("cartao");
        System.out.println(cartao.getDescricao());

        MeioDePagamento dinheiro = pagamentoFactory.processarPagamento("boleto");
        System.out.println(dinheiro.getDescricao());

        MeioDePagamento pix = pagamentoFactory.processarPagamento("");
        System.out.println(pix.getDescricao());

    }
}
