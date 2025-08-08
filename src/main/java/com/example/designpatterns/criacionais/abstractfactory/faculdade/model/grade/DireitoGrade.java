package com.example.designpatterns.criacionais.abstractfactory.faculdade.model.grade;

import java.util.List;

public class DireitoGrade implements Grade{
    @Override
    public List<String> gradeCurricular() {
        return List.of(
            "Direito Constitucional",
            "Direito Civil",
            "Direito Penal",
            "Direito Administrativo",
            "Direito Tributário",
            "Direito Empresarial",
            "Direitos Humanos",
            "Ética Profissional"
        );
    }
}
