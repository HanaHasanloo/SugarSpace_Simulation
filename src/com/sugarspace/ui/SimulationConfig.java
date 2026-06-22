package com.sugarspace.ui;


public class SimulationConfig implements ISimulationConfig {

    private final int tickDelayMillis;
    private final int maxTick;
    private final String sugarOutputPath;
    private final String spiceOutputPath;

    public SimulationConfig(int tickDelayMillis, int maxTick,
                            String sugarOutputPath, String spiceOutputPath) {

        this.tickDelayMillis = tickDelayMillis;
        this.maxTick = maxTick;
        this.sugarOutputPath = sugarOutputPath;
        this.spiceOutputPath = spiceOutputPath;
    }

    @Override
    public int getTickDelayMillis() {
        return tickDelayMillis;
    }

    @Override
    public int getMaxTick() {
        return maxTick;
    }

    @Override
    public String getSugarOutputPath() {
        return sugarOutputPath;
    }

    @Override
    public String getSpiceOutputPath() {
        return spiceOutputPath;
    }
}