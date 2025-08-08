package com.example.designpatterns.criacionais.prototype.funcional;

import com.example.designpatterns.criacionais.prototype.funcional.model.Funcionario;
import com.example.designpatterns.criacionais.prototype.funcional.model.FuncionarioSample;

public class Client {

    public static void main(String[] args) throws CloneNotSupportedException {
        FuncionarioSample funcionarioSample = new FuncionarioSample();
        Funcionario original = funcionarioSample.getFuncionario("Desenvolvedor");
        System.out.println(original);

        Funcionario clone = original.cloneBuilder()
                .withCargo("Gerente de Projetos")
                .build();
        clone.getSetor().setNome("Gerente de Projetos");
        clone.getSetor().setDescricao("Gerencia projetos de software");
        // Display the original and cloned objects
        System.out.println("Original: " + original);
        System.out.println("Cloned: " + clone);
    }
}
