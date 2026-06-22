package com.sugarspace.world;

import com.sugarspace.agent.IAgent;

import java.util.ArrayList;

public interface IWorldHabitants {

    int getAgentNum();

    ArrayList<IAgent> getAgents() ;

    // Convenience method to remove an agent
    boolean removeAgent(IAgent agent);

    void setAgentNum();
}
