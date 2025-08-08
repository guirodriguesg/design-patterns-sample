package com.example.designpatterns.criacionais.prototype.sample;

import com.example.designpatterns.criacionais.prototype.sample.model.Funcionario;
import com.example.designpatterns.criacionais.prototype.sample.model.FuncionarioSample;

import java.math.BigDecimal;

public class Client {

    public static void main(String[] args) throws CloneNotSupportedException {
        FuncionarioSample funcionarioSample = new FuncionarioSample();
        Funcionario original = funcionarioSample.getFuncionario("Desenvolvedor");
        System.out.println(original);

        Funcionario clone = original.clone();
        clone.setCargo("Gerente de Projetos");
        clone.setSalario(BigDecimal.valueOf(15000.00));
        // Display the original and cloned objects
        System.out.println("Original: " + original);
        System.out.println("Cloned: " + clone);
    }
}
