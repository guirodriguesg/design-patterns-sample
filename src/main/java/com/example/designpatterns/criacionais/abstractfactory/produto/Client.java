package com.example.designpatterns.criacionais.abstractfactory.produto;

import com.example.designpatterns.criacionais.abstractfactory.produto.factory.AbstractFactory;
import com.example.designpatterns.criacionais.abstractfactory.produto.factory.ConcretoFactory1;
import com.example.designpatterns.criacionais.abstractfactory.produto.model.produtoA.ProdutoA;

public class Client {

    public static void main(String[] args) {
        AbstractFactory factory = new ConcretoFactory1();

        ProdutoA produtoA = factory.createProdutoA();
    }
}
