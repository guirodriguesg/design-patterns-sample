package com.example.designpatterns.criacionais.builder.padrao.builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class VendaReceitaBuilder extends ReceitaBuilder {

    @Override
    public void buildNome() {
        receita.setNome("VENDA");
    }

    @Override
    public void buildTipo() {
        receita.setTipo("PASSIVO");
    }

    @Override
    public void buildValor() {
        receita.setValor(new BigDecimal("150.00"));
    }

    @Override
    public void buildDataRecebimento() {
        receita.setDataRecebimento(LocalDateTime.of(2025, 1, 15, 10, 0));
    }

    @Override
    public void buildDescricao() {
        receita.setDescricao("Venda de produtos diversos");
    }
}
