package com.example.designpatterns.criacionais.builder.padrao;

import com.example.designpatterns.criacionais.builder.padrao.builder.DividendoReceitaBuilder;
import com.example.designpatterns.criacionais.builder.padrao.builder.ReceitaBuilder;
import com.example.designpatterns.criacionais.builder.padrao.builder.SalarioReceitaBuilder;
import com.example.designpatterns.criacionais.builder.padrao.builder.VendaReceitaBuilder;
import com.example.designpatterns.criacionais.builder.padrao.director.ReceitaDiretor;

public class Client {

    private static void criarReceita(ReceitaBuilder builder) {
        System.out.println("Criando Receita");
        ReceitaDiretor diretor = new ReceitaDiretor(builder);
        diretor.construirReceita();

        System.out.println("Receita criada com sucesso!");
        System.out.println("Detalhes da Receita:");
        System.out.println(diretor.buidReceita());

        System.out.println("--------------------------------------------------");
    }

    public static void main(String[] args) {
        criarReceita(new DividendoReceitaBuilder());
        criarReceita(new SalarioReceitaBuilder());
        criarReceita(new VendaReceitaBuilder());
    }
}
