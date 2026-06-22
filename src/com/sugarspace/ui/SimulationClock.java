package com.sugarspace.ui;

import com.sugarspace.engine.ITickEngine;
import com.sugarspace.util.SaveFile;
import com.sugarspace.world.IWorld;

import javax.swing.*;


public class SimulationClock implements ISimulationClock {

    private final Timer timer;
    private final ITickEngine engine;
    private final ISimulationConfig config;
    private final IWorld world;

    public SimulationClock(ITickEngine engine, IWorld world,
                           ISimulationConfig config, ITickListener listener) {

        this.engine = engine;
        this.world = world;
        this.config = config;

        this.timer = new Timer(config.getTickDelayMillis(), e -> handleTick(listener));
    }

    private void handleTick(ITickListener listener) {

        if (engine.getCurrentTick() >= config.getMaxTick()) {

            stop();

            SaveFile.saveAgentWealth(
                    world.getHabitants(),
                    config.getSugarOutputPath(),
                    config.getSpiceOutputPath()
            );

            listener.onSimulationFinished();

        } else {

            engine.tickOccur(world);
            listener.onTick(engine.getCurrentTick());
        }
    }

    @Override
    public void start() {
        timer.start();
    }

    @Override
    public void stop() {
        timer.stop();
    }

    @Override
    public boolean isRunning() {
        return timer.isRunning();
    }
}