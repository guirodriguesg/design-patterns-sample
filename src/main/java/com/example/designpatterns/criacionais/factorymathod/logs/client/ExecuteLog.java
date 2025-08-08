package com.example.designpatterns.criacionais.factorymathod.logs.client;

import com.example.designpatterns.criacionais.factorymathod.logs.factory.GenerateLogJson;
import com.example.designpatterns.criacionais.factorymathod.logs.factory.GenerateLog;

public class ExecuteLog {


    public static void main(String[] args) {
        GenerateLog logJson = new GenerateLogJson();
        logJson.generateLog("This is a log message for file.");
    }
}
