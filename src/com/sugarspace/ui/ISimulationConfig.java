package com.sugarspace.ui;


public interface ISimulationConfig {

    int getTickDelayMillis();

    int getMaxTick();

    String getSugarOutputPath();

    String getSpiceOutputPath();
}
