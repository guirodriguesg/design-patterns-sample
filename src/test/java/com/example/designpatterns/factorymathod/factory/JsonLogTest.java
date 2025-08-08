package com.example.designpatterns.factorymathod.factory;

import com.example.designpatterns.criacionais.factorymathod.logs.model.JsonLog;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class JsonLogTest {

    @Test
    @DisplayName("Deve registrar um log em JSON sem erros")
    void registerLog() {
        JsonLog jsonLog = new JsonLog();
        String message = "This is a test log message";

        assertDoesNotThrow(() -> jsonLog.registerLog(message));
    }
}