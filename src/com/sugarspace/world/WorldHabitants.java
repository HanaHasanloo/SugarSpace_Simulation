package com.sugarspace.world;

import com.sugarspace.agent.*;


import java.util.ArrayList;

public class WorldHabitants implements IWorldHabitants {

    private int agentNum;
    private ArrayList<IAgent> agents;

    //---Constructor------------------------------------
    public WorldHabitants(int agentNum) {

        this.agentNum = agentNum;
        agents = new ArrayList<>();

        IAgentFactory factory = new AgentFactory();

        for(short i = 0; i < agentNum; i++)
            agents.add(factory.createRandomAgent());
    }

    //---------------------------------------------------
    @Override
    public int getAgentNum() {
        return agentNum;
    }

    @Override
    public ArrayList<IAgent> getAgents() {
        return agents;
    }

    @Override
    public boolean removeAgent(IAgent agent) {
        boolean removed = agents.remove(agent);
        if (removed)
            setAgentNum();

        return removed;
    }

    @Override
    public void setAgentNum(){
        this.agentNum = agents.size();
    }
}