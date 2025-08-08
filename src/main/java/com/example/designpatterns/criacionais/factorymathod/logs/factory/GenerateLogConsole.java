package com.example.designpatterns.criacionais.factorymathod.logs.factory;

import com.example.designpatterns.criacionais.factorymathod.logs.GenericLog;
import com.example.designpatterns.criacionais.factorymathod.logs.model.ConsoleLog;

public class GenerateLogConsole extends GenerateLog {

    @Override
    public GenericLog createLog() {
        return new ConsoleLog();
    }
}
