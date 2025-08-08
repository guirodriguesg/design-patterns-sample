package com.example.designpatterns.criacionais.prototype.deepShallow.model;

import java.math.BigDecimal;

public class Funcionario implements Cloneable {

    private String cargo;
    private BigDecimal salario;
    private Setor setor;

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

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public Setor getSetor() {
        return setor;
    }

    public void setSetor(Setor setor) {
        this.setor = setor;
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
            Funcionario funcionario = (Funcionario) super.clone();
            funcionario.setSetor(this.setor.clone());

            return funcionario;
    }

}
