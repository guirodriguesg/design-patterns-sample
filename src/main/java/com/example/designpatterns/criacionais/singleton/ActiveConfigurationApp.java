package com.example.designpatterns.criacionais.singleton;

public class ActiveConfigurationApp {

    private static ActiveConfigurationApp instance = new ActiveConfigurationApp();

    private ActiveConfigurationApp() {
        System.out.println("Ativando configuração do aplicativo...");
    }

    public static ActiveConfigurationApp getInstance() {
        return instance;
    }

    public ConfigurationApp getConfigurationApp() {
        System.out.println("Obtendo configuração do aplicativo ativo...");
        ConfigurationApp configurationApp = new ConfigurationApp();
        configurationApp.setConfigurationActive(true);

        return configurationApp;

    }

}
