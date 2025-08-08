package com.example.designpatterns.criacionais.prototype.sample.model;

import java.math.BigDecimal;

public class Funcionario implements Cloneable {

    private String cargo;
    private BigDecimal salario;

    public Funcionario(String cargo, BigDecimal salario) {
        this.cargo = cargo;
        this.salario = salario;
    }

    public Funcionario(Funcionario funcionario) {
        this.cargo = funcionario.cargo;
        this.salario = funcionario.salario;
    }

    public String getCargo() {
        return cargo;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                ", cargo='" + cargo + '\'' +
                ", salario=" + salario +
                '}';
    }

    @Override
    public Funcionario clone() throws CloneNotSupportedException {
            return (Funcionario) super.clone();
    }
}
