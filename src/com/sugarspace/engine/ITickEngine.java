package com.sugarspace.engine;

import com.sugarspace.world.IWorld;

public interface ITickEngine {

    void tickOccur(IWorld world);

    int getCurrentTick();
}