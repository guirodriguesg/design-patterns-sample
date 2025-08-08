package com.example.designpatterns.criacionais.factorymathod.logs.factory;

import com.example.designpatterns.criacionais.factorymathod.logs.GenericLog;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.time.LocalTime;

public abstract class GenerateLog {

    private final Logger log = LoggerFactory.getLogger(GenerateLog.class);

    public abstract GenericLog createLog();

    public void generateLog(String message) {
        printDateTime();
        createLog().registerLog(message);
    }

    private void printDateTime() {
        log.info("Log gerado em: {} - {}", LocalDate.now(), LocalTime.now());
    }
}
