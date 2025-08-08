package com.example.designpatterns.criacionais.builder.funcional;

import com.example.designpatterns.criacionais.builder.funcional.model.Receita;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Client {


    public static void main(String[] args) {
         Receita receita = new Receita.ReceitaBuilder()
                 .comNome("Receita de Venda")
                 .comTipo("Venda")
                 .comValor(new BigDecimal("1000.00"))
                 .comDataRecebimento(LocalDateTime.of(2025, 5, 20, 10, 0))
                 .comDescricao("Venda de produtos diversos")
                 .build();

        System.out.println("Receita criada com sucesso!");
        System.out.println("Detalhes da Receita:" + receita);
    }
}
