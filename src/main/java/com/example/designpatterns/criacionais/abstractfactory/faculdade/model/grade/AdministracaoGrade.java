package com.example.designpatterns.criacionais.abstractfactory.faculdade.model.grade;

import java.util.List;

public class AdministracaoGrade implements Grade {
    @Override
    public List<String> gradeCurricular() {
        return List.of(
            "Administração Geral",
            "Gestão de Pessoas",
            "Marketing e Vendas",
            "Finanças Corporativas",
            "Estratégia Empresarial",
            "Comportamento Organizacional",
            "Gestão de Projetos",
            "Empreendedorismo",
            "Ética e Responsabilidade Social"
        );
    }
}
