package com.example.designpatterns.criacionais.singleton;

import java.util.List;

public class ConfigurationApp {

    private boolean configurationActive;

    public ConfigurationApp() {
        this.configurationActive = false;
    }

    public List<String> getConfigutarions() {
        if (!configurationActive) {
            throw new IllegalStateException("Configuration is not active");
        }
        return List.of("Config1", "Config2", "Config3");
    }

    public boolean isConfigurationActive() {
        return configurationActive;
    }

    public void setConfigurationActive(boolean configurationActive) {
        this.configurationActive = configurationActive;
    }
}
