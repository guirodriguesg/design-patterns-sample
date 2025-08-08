package com.example.designpatterns.criacionais.prototype.funcional.model;

import java.math.BigDecimal;

public class Funcionario implements Cloneable {

    private final String cargo;
    private final BigDecimal salario;
    private final Setor setor;

    public Funcionario(String cargo, BigDecimal salario, Setor setor) {
        this.cargo = cargo;
        this.salario = salario;
        this.setor = setor;
    }

    public String getCargo() {
        return cargo;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public Setor getSetor() {
        return setor;
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "cargo='" + cargo + '\'' +
                ", salario=" + salario +
                ", setor=" + setor +
                '}';
    }

    @Override
    public Funcionario clone() throws CloneNotSupportedException {
        return new Funcionario(cargo, salario, setor.clone());
    }

    public Builder cloneBuilder() {
        return new Builder(cargo, salario, setor);
    }

    public static class Builder {
        private String cargo;
        private BigDecimal salario;
        private Setor setor;

        public Builder(String cargo, BigDecimal salario, Setor setor) {
            this.cargo = cargo;
            this.salario = salario;
            this.setor = setor;
        }

        public Builder withCargo(String cargo) {
            this.cargo = cargo;
            return this;
        }

        public Builder withSalario(BigDecimal salario) {
            this.salario = salario;
            return this;
        }

        public Builder withSetor(Setor setor) {
            this.setor = setor;
            return this;
        }

        public Funcionario build() {
            return new Funcionario(cargo, salario, setor);
        }
    }
}
