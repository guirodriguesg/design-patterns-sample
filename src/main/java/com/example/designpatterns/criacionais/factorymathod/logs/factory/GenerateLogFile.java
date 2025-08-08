package com.example.designpatterns.criacionais.factorymathod.logs.factory;

import com.example.designpatterns.criacionais.factorymathod.logs.GenericLog;
import com.example.designpatterns.criacionais.factorymathod.logs.model.TxtLog;

public class GenerateLogFile extends GenerateLog {

    @Override
    public GenericLog createLog() {
        return new TxtLog();
    }
}
