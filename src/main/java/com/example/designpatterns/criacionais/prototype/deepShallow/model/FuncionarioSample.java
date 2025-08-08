package com.example.designpatterns.criacionais.prototype.deepShallow.model;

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
                "Gerente", new Funcionario("Gerente", BigDecimal.valueOf(5000), new Setor("Gerência", "Coordenar equipes")),
                "Desenvolvedor", new Funcionario("Desenvolvedor", BigDecimal.valueOf(3000), new Setor("Desenvolvimento", "Criar e manter sistemas")),
                "Analista", new Funcionario("Analista", BigDecimal.valueOf(4000), new Setor("Análise", "Analisar requisitos e processos"))
        );
    }


}
