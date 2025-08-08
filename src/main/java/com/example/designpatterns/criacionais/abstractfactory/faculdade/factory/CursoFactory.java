package com.example.designpatterns.criacionais.abstractfactory.faculdade.factory;

import com.example.designpatterns.criacionais.abstractfactory.faculdade.model.grade.Grade;
import com.example.designpatterns.criacionais.abstractfactory.faculdade.model.docente.Docentes;

public interface CursoFactory {

    Grade createGrade();

    Docentes createDocentes();

}
