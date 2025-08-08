package com.example.designpatterns.criacionais.factorymathod.logs.model;

import com.example.designpatterns.criacionais.factorymathod.logs.GenericLog;

public class ConsoleLog implements GenericLog {

    @Override
    public void registerLog(String message) {
        System.out.println("INFO: " + message);
    }

}
