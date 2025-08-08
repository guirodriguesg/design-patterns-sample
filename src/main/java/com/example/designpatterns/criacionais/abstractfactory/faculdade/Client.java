package com.example.designpatterns.criacionais.abstractfactory.faculdade;

import com.example.designpatterns.criacionais.abstractfactory.faculdade.factory.AdministracaoFactory;
import com.example.designpatterns.criacionais.abstractfactory.faculdade.factory.CursoFactory;
import com.example.designpatterns.criacionais.abstractfactory.faculdade.model.docente.Docentes;
import com.example.designpatterns.criacionais.abstractfactory.faculdade.model.grade.Grade;

public class Client {

    public static void main(String[] args) {
        // Example usage of the abstract factory pattern
        CursoFactory factory = new AdministracaoFactory();
//        CursoFactory factory = new DireitoFactory();

        Grade grade = factory.createGrade();
        Docentes docentes = factory.createDocentes();

        System.out.println("Grade Curricular:");
        grade.gradeCurricular().forEach(System.out::println);

        System.out.println("\nDocentes:");
        docentes.professores().forEach(System.out::println);
    }
}
