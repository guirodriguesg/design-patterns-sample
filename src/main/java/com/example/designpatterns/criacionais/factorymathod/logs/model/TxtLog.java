package com.example.designpatterns.criacionais.factorymathod.logs.model;

import com.example.designpatterns.criacionais.factorymathod.logs.GenericLog;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TxtLog implements GenericLog {

    @Override
    public void registerLog(String message) {
        Path logPath = Paths.get("src/main/resources/log/log.txt");
        try {
            Files.createDirectories(logPath.getParent());
            Files.writeString(logPath, "INFO: ".concat(message) + System.lineSeparator(),
                    java.nio.file.StandardOpenOption.CREATE,
                    java.nio.file.StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao gravar log no arquivo", e);
        }
    }
}
