package com.example.designpatterns.criacionais.singleton;

public class client {

    private static void getConfigurationActive() {
        ActiveConfigurationApp activeConfigurationApp = ActiveConfigurationApp.getInstance();
        ConfigurationApp configurationApp = activeConfigurationApp.getConfigurationApp();

        System.out.println("Active Configuration: " + configurationApp.getConfigutarions());
    }

    private static void getConfigurationInactive() {
        ConfigurationApp configurationApp = new ConfigurationApp();

        System.out.println("Inactive Configuration: " + configurationApp.getConfigutarions());
    }

    public static void main(String[] args) {
        try{
            getConfigurationInactive();
        }catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            getConfigurationActive();
        }
    }
}
