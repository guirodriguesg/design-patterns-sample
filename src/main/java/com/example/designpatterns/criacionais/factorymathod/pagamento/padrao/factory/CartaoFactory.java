package com.example.designpatterns.criacionais.factorymathod.pagamento.padrao.factory;

import com.example.designpatterns.criacionais.factorymathod.pagamento.padrao.MeioDePagamento;
import com.example.designpatterns.criacionais.factorymathod.pagamento.padrao.model.Cartao;

public class CartaoFactory extends CriaMeioPagamentoFactory {
    @Override
    public MeioDePagamento criarPagamento() {
        return new Cartao();
    }
}
