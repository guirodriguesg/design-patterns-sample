package com.example.designpatterns.criacionais.factorymathod.pagamento.padrao.client;

import com.example.designpatterns.criacionais.factorymathod.pagamento.padrao.MeioDePagamento;
import com.example.designpatterns.criacionais.factorymathod.pagamento.padrao.factory.CartaoFactory;
import com.example.designpatterns.criacionais.factorymathod.pagamento.padrao.factory.DinheiroFactory;
import com.example.designpatterns.criacionais.factorymathod.pagamento.padrao.factory.PixFactory;

public class ExecutarPagamentoMain {

    public static void main(String[] args) {
        PixFactory pagamentoPix = new PixFactory();
        CartaoFactory pagamentoCartao = new CartaoFactory();
        DinheiroFactory pagamentoDinheiro = new DinheiroFactory();

        MeioDePagamento pix = pagamentoPix.processarPagamento();
        System.out.println(pix.getDescricao());

        MeioDePagamento cartao = pagamentoCartao.processarPagamento();
        System.out.println(cartao.getDescricao());

        MeioDePagamento dinheiro = pagamentoDinheiro.processarPagamento();
        System.out.println(dinheiro.getDescricao());

    }
}
