package com.example.designpatterns.factorymathod.factory;

import com.example.designpatterns.criacionais.factorymathod.logs.model.ConsoleLog;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleLogTest {

    @Test
    @DisplayName("Deve registrar um log no console sem erros")
    void registerLog() {
        ConsoleLog consoleLog = new ConsoleLog();
        String message = "This is a test log message";

        assertDoesNotThrow(() -> consoleLog.registerLog(message));
    }
}