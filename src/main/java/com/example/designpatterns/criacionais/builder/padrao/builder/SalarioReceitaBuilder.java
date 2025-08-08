package com.example.designpatterns.criacionais.builder.padrao.builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SalarioReceitaBuilder extends ReceitaBuilder {

    @Override
    public void buildNome() {
        receita.setNome("SALÁRIO");
    }

    @Override
    public void buildTipo() {
        receita.setTipo("ATIVO");
    }

    @Override
    public void buildValor() {
        receita.setValor(new BigDecimal("17.600"));
    }

    @Override
    public void buildDataRecebimento() {
        receita.setDataRecebimento(LocalDateTime.now());
    }

    @Override
    public void buildDescricao() {
        receita.setDescricao("Salário mensal recebido");
    }
}
