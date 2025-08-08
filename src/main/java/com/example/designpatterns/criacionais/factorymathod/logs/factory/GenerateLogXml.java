package com.example.designpatterns.criacionais.factorymathod.logs.factory;

import com.example.designpatterns.criacionais.factorymathod.logs.GenericLog;
import com.example.designpatterns.criacionais.factorymathod.logs.model.XmlLog;

public class GenerateLogXml extends GenerateLog {

    @Override
    public GenericLog createLog() {
        return new XmlLog();
    }
}
