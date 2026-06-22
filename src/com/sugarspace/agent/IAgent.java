package com.sugarspace.agent;

import com.sugarspace.agentattributes.*;
import com.sugarspace.world.IPatch;

public interface IAgent {
    //---Getter Methods-------------------
    IAgentGenetics getGenetics();

    IAgentLifeCycle getLifeCycle();

    IAgentResources getResources();

    IAgentReproduction getAgentReproduction();

    IAgentDebt getDebt();

    IAgentHealth getHealth();

    IPatch getPatch();

    //---Setter Methods------------------------
    void setPatch(IPatch patch);
}
