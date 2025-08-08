package com.example.designpatterns.criacionais.builder.padrao.builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class DividendoReceitaBuilder extends ReceitaBuilder {

    @Override
    public void buildNome() {
        receita.setNome("ACOES-GRU3");
    }

    @Override
    public void buildTipo() {
        receita.setTipo("PASSIVO");
    }

    @Override
    public void buildValor() {
        receita.setValor(new BigDecimal("1342.50"));
    }

    @Override
    public void buildDataRecebimento() {
        receita.setDataRecebimento(LocalDateTime.now());
    }

    @Override
    public void buildDescricao() {
        receita.setDescricao("Recebimento de dividendos das ações GRU3");
    }
}
