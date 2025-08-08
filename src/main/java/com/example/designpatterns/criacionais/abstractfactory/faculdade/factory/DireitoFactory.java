package com.example.designpatterns.criacionais.abstractfactory.faculdade.factory;

import com.example.designpatterns.criacionais.abstractfactory.faculdade.model.grade.DireitoGrade;
import com.example.designpatterns.criacionais.abstractfactory.faculdade.model.grade.Grade;
import com.example.designpatterns.criacionais.abstractfactory.faculdade.model.docente.Docentes;
import com.example.designpatterns.criacionais.abstractfactory.faculdade.model.docente.DireitoDocente;

public class DireitoFactory implements CursoFactory {

    @Override
    public Grade createGrade() {
        return new DireitoGrade();
    }

    @Override
    public Docentes createDocentes() {
        return new DireitoDocente();
    }
}
