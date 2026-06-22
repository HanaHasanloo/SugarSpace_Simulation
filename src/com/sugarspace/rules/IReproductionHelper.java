package com.sugarspace.rules;

import com.sugarspace.agent.IAgent;
import com.sugarspace.world.IPatch;
import com.sugarspace.world.IWorld;

import java.util.ArrayList;

public interface IReproductionHelper {

    boolean isAbleToReproduce(IAgent agent);

    IAgent chooseMate(IWorld world, IAgent agent);

    boolean hasEmptyNeighborPatch(IWorld world, IAgent agent);

    IPatch getChildPatch(IAgent mom, IAgent dad, IWorld world);
}