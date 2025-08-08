package com.example.designpatterns.criacionais.factorymathod.logs.model;

import com.example.designpatterns.criacionais.factorymathod.logs.GenericLog;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class XmlLog implements GenericLog {

    @Override
    public void registerLog(String message) {
        Path logPath = Paths.get("src/main/resources/log/log.xml");
        try {

            Files.createDirectories(logPath.getParent());
            Files.writeString(logPath, "<log>\n\t<level>INFO</level>\n\t<message>" + message + "</message>\n</log>" + System.lineSeparator(),
                    java.nio.file.StandardOpenOption.CREATE,
                    java.nio.file.StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao gravar log no arquivo", e);
        }
    }
}
