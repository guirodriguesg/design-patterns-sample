package com.example.designpatterns.criacionais.factorymathod.pagamento.meiosimples.factory;

import com.example.designpatterns.criacionais.factorymathod.pagamento.meiosimples.model.MeioDePagamento;
import com.example.designpatterns.criacionais.factorymathod.pagamento.meiosimples.model.Cartao;
import com.example.designpatterns.criacionais.factorymathod.pagamento.meiosimples.model.Dinheiro;
import com.example.designpatterns.criacionais.factorymathod.pagamento.meiosimples.model.Pix;

public class MeioPagamentoFactory extends CriaMeioPagamentoFactory {
    @Override
    public MeioDePagamento criarPagamento(String taxa) {
        if (taxa.equalsIgnoreCase("cartao")) {
            return new Cartao();
        } else if (taxa.equalsIgnoreCase("boleto")) {
            return new Dinheiro();
        } else {
            return new Pix();
        }
    }
}
