package com.tsp.config;

public class TabuSearchConfig {
    private static volatile TabuSearchConfig instance;
    private int dureeTabu;
    private int maxIterations;

    private TabuSearchConfig() {
        this.dureeTabu = 2; 
        this.maxIterations = 3;
    }

    public static TabuSearchConfig getInstance() {
        if (instance == null) {
            synchronized (TabuSearchConfig.class) {
                if (instance == null) {
                    instance = new TabuSearchConfig();
                }
            }
        }
        return instance;
    }

    public int getDureeTabu() {
        return dureeTabu;
    }

    public void setDureeTabu(int dureeTabu) {
        this.dureeTabu = dureeTabu;
    }

    public int getMaxIterations() {
        return maxIterations;
    }

    public void setMaxIterations(int maxIterations) {
        this.maxIterations = maxIterations;
    }
}