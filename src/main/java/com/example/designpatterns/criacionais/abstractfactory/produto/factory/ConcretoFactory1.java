package com.example.designpatterns.criacionais.abstractfactory.produto.factory;

import com.example.designpatterns.criacionais.abstractfactory.produto.model.produtoA.ConcretoProdutoA1;
import com.example.designpatterns.criacionais.abstractfactory.produto.model.produtoB.ConcretoProdutoB1;
import com.example.designpatterns.criacionais.abstractfactory.produto.model.produtoB.ProdutoB;

public class ConcretoFactory1 implements AbstractFactory {

    @Override
    public ConcretoProdutoA1 createProdutoA() {
        return new ConcretoProdutoA1();
    }

    @Override
    public ProdutoB createProdutoB() {
        return new ConcretoProdutoB1();
    }
}
