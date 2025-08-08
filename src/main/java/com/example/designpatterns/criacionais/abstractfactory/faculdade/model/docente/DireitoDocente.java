package com.example.designpatterns.criacionais.abstractfactory.faculdade.model.docente;

import java.util.List;

public class DireitoDocente implements Docentes {
    @Override
    public List<String> professores() {
        return List.of(
            "Prof. Dr. João Silva",
            "Prof.ª Dra. Maria Oliveira",
            "Prof. Dr. Carlos Pereira",
            "Prof.ª Dra. Ana Costa"
        );
    }
}
