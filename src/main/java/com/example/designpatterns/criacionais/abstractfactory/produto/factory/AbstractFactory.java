package com.example.designpatterns.criacionais.abstractfactory.produto.factory;

import com.example.designpatterns.criacionais.abstractfactory.produto.model.produtoA.ProdutoA;
import com.example.designpatterns.criacionais.abstractfactory.produto.model.produtoB.ProdutoB;

public interface AbstractFactory {

    ProdutoA createProdutoA();

    ProdutoB createProdutoB();
}
