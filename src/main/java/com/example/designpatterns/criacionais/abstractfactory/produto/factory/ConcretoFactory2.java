package com.example.designpatterns.criacionais.abstractfactory.produto.factory;

import com.example.designpatterns.criacionais.abstractfactory.produto.model.produtoA.ConcretoProdutoA2;
import com.example.designpatterns.criacionais.abstractfactory.produto.model.produtoB.ConcretoProdutoB2;
import com.example.designpatterns.criacionais.abstractfactory.produto.model.produtoA.ProdutoA;
import com.example.designpatterns.criacionais.abstractfactory.produto.model.produtoB.ProdutoB;

public class ConcretoFactory2 implements AbstractFactory {
    @Override
    public ProdutoA createProdutoA() {
        return new ConcretoProdutoA2();
    }

    @Override
    public ProdutoB createProdutoB() {
        return new ConcretoProdutoB2();
    }
}
