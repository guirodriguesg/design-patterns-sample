package com.example.designpatterns.criacionais.abstractfactory.faculdade.factory;

import com.example.designpatterns.criacionais.abstractfactory.faculdade.model.grade.AdministracaoGrade;
import com.example.designpatterns.criacionais.abstractfactory.faculdade.model.grade.Grade;
import com.example.designpatterns.criacionais.abstractfactory.faculdade.model.docente.AdministracaoDocente;
import com.example.designpatterns.criacionais.abstractfactory.faculdade.model.docente.Docentes;

public class AdministracaoFactory implements CursoFactory {
    @Override
    public Grade createGrade() {
        return new AdministracaoGrade();
    }

    @Override
    public Docentes createDocentes() {
        return new AdministracaoDocente();
    }
}
