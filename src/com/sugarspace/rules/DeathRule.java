package com.sugarspace.rules;

import com.sugarspace.agent.*;
import com.sugarspace.world.*;

import java.util.ArrayList;
import java.util.Iterator;

public class DeathRule implements IDeathRule {

    @Override
    public void execute(IWorld world) {


        IAgent agent;

        for (int i = world.getHabitants().getAgents().size() - 1; i >= 0; i--) {

            agent = world.getHabitants().getAgents().get(i);

            if (!isAgentDead(agent))
                continue;

            agent.getPatch().setAgent(null);
            world.getHabitants().removeAgent(agent);
        }

        world.getHabitants().setAgentNum();

    }

    //---------------------------------------------------
    private boolean diedByAge(IAgent agent) {

        return agent.getLifeCycle().getAge() >= agent.getLifeCycle().getMaxAge();

    }

    private boolean diedByStarvation(IAgent agent) {

        return agent.getResources().getCurrentSugar() <= 0 ||
               agent.getResources().getCurrentSpice() <= 0;

    }

    public boolean isAgentDead(IAgent agent){

        return diedByAge(agent) || diedByStarvation(agent);
    }

}