package com.example.designpatterns.criacionais.prototype.deepShallow;

import com.example.designpatterns.criacionais.prototype.deepShallow.model.Funcionario;
import com.example.designpatterns.criacionais.prototype.deepShallow.model.FuncionarioSample;

import java.math.BigDecimal;

public class Client {

    public static void main(String[] args) throws CloneNotSupportedException {
        FuncionarioSample funcionarioSample = new FuncionarioSample();
        Funcionario original = funcionarioSample.getFuncionario("Desenvolvedor");
        System.out.println(original);

        Funcionario clone = original.clone();
        clone.setCargo("Gerente de Projetos");
        clone.setSalario(BigDecimal.valueOf(15000.00));
        clone.getSetor().setNome("Gerente de Projetos");
        clone.getSetor().setDescricao("Gerencia projetos de software");
        // Display the original and cloned objects
        System.out.println("Original: " + original);
        System.out.println("Cloned: " + clone);
    }
}
