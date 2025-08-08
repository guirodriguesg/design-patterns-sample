package com.example.designpatterns.criacionais.abstractfactory.faculdade.model.docente;

import java.util.List;

public class AdministracaoDocente implements Docentes {
    @Override
    public List<String> professores() {
        return List.of(
            "Prof. Dr. Ana Silva",
            "Prof. Dr. Carlos Souza",
            "Prof. Dr. Beatriz Lima"
        );
    }
}
