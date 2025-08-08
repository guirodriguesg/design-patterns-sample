package com.example.designpatterns.criacionais.factorymathod.logs.model;

import com.example.designpatterns.criacionais.factorymathod.logs.GenericLog;

public class JsonLog implements GenericLog {

    @Override
    public void registerLog(String message) {
        String jsonMessage = """
        {
          "log": {
            "level": "info",
            "message": "%s"
          }
        }
        """.formatted(message);;

        System.out.println(jsonMessage);
    }

}
