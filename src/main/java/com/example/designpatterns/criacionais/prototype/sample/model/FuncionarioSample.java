package com.example.designpatterns.criacionais.prototype.sample.model;

import java.math.BigDecimal;
import java.util.Map;

public class FuncionarioSample {

    private Map<String, Funcionario> funcionarios;

    public FuncionarioSample() {
        super();
        carregarFuncionarios();
    }

    public Funcionario getFuncionario(String cargo){
        return funcionarios.get(cargo);
    }

    private void carregarFuncionarios() {
        this.funcionarios = Map.of(
                "Gerente", new Funcionario("Gerente", BigDecimal.valueOf(5000)),
                "Desenvolvedor", new Funcionario("Desenvolvedor", BigDecimal.valueOf(3000)),
                "Analista", new Funcionario("Analista", BigDecimal.valueOf(4000))
        );
    }


}
