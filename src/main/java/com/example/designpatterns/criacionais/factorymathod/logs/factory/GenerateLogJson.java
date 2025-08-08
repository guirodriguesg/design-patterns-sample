package com.example.designpatterns.criacionais.factorymathod.logs.factory;

import com.example.designpatterns.criacionais.factorymathod.logs.GenericLog;
import com.example.designpatterns.criacionais.factorymathod.logs.model.JsonLog;

public class GenerateLogJson extends GenerateLog {

    @Override
    public GenericLog createLog() {
        return new JsonLog();
    }
}
