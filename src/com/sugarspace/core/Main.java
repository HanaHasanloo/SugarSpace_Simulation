package com.sugarspace.core;

import com.sugarspace.engine.*;
import com.sugarspace.ui.SimulationFrame;
import com.sugarspace.world.IWorld;
import com.sugarspace.world.WorldFactory;

public class Main {

    static void main() {

        ITickEngine engine =
           TickEngineFactory.createTickEngine(1, 2);

        IWorld world = WorldFactory.createWorld(51, 400);

        SimulationFrame frame = new SimulationFrame(engine, world);
        frame.setVisible(true);
    }
}

/*The Sugarspace model is a well-known agent-based simulation introduced by Joshua Epstein and Robert Axtell to study artificial societies and emergent behaviors.

Agents move through the environment, collect sugar resources, consume energy, and evolve dynamically over time*/