package com.sugarspace.rules;

import com.sugarspace.agent.IAgent;
import com.sugarspace.util.CommonTools;
import com.sugarspace.world.IPatch;
import com.sugarspace.world.IWorld;

public class TradingRule implements ITradingRule {

    @Override
    public void execute(IWorld world) {

        IAgent agent;
        IPatch tempPatch;

        for (int i = 0; i < world.getHabitants().getAgentNum(); i++){

            agent = world.getHabitants().getAgents().get(i);

            Directions[] directions = CommonTools.shuffle();

            for (Directions direction : directions){

                if (!Neighbor.isNeighborPatchValid(world, agent, direction, 1) ||
                    Neighbor.isEmpty(world, agent, direction, 1))
                    continue;

                tempPatch = Neighbor.getPatchByDirection(world, agent, direction, 1);

                trade(agent, tempPatch.getAgent());
            }
        }

    }

    //-----------------------------------------------------------
    private void trade(IAgent agent, IAgent neighbor){

            ITradeHelper tradeHelper = RulesHelperFactory.createTradeHelper();


            int maxIterations = 100;
            int count = 0;
            double agentMRS, neighborMRS;

            while (count < maxIterations) {

                agentMRS = tradeHelper.getMRS(agent);
                neighborMRS = tradeHelper.getMRS(neighbor);

                if (agentMRS == neighborMRS) break;

                if (!tradeHelper.isTradeValid(agent, neighbor)) break;

                tradeHelper.tradeProcess(agent, neighbor, agentMRS, neighborMRS);

                count++;
            }

    }
}