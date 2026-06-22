package com.sugarspace.rules;

import com.sugarspace.agent.IAgent;
import com.sugarspace.util.CommonTools;
import com.sugarspace.welfare.IWelfare;
import com.sugarspace.welfare.Welfare;
import com.sugarspace.world.IPatch;
import com.sugarspace.world.IWorld;

public class MigrationRule implements IMigrationRule {


    @Override
    public void execute(IWorld world) {

        IAgent agent;
        IPatch bestPatch;

        for (int i = world.getHabitants().getAgentNum() - 1; i >= 0; i--) {

            agent = world.getHabitants().getAgents().get(i);

            //----Rule_Number1_to_3----------------------------

            bestPatch = idealPatch(agent, world);
            agent.getPatch().setAgent(null);
            agent.setPatch(bestPatch);
            bestPatch.setAgent(agent);


            //----Rule_Number4_5---------------------------------
            agent.getResources().updateSugar(+bestPatch.getSugar());
            bestPatch.updateSugar(-bestPatch.getSugar());

            agent.getResources().updateSpice(+bestPatch.getSpice());
            bestPatch.updateSpice(-bestPatch.getSpice());

            //----Rule_Number6-----------------------------------
            agent.getResources().updateSugar(-agent.getGenetics().getSugarMetabolism());

            agent.getResources().updateSpice(-agent.getGenetics().getSpiceMetabolism());
        }


    }

    //---Helper Methods--------------------------------------
    private IPatch idealPatch(IAgent agent, IWorld world) {

        Directions[] directions;

        IWelfare welfare = new Welfare(agent);
        double maxWelfare = welfare.calculate(agent.getPatch()), currentWelfare;
        IPatch bestNeighbor = agent.getPatch(), patch;


        for (int i = 1; i <= agent.getGenetics().getVision(); i++) {

            directions = CommonTools.shuffle();

            for (Directions direction : directions) {

                if (Neighbor.isNeighborPatchValid(world, agent, direction, i) &&
                    Neighbor.isEmpty(world, agent, direction, i)){

                    patch = Neighbor.getPatchByDirection(world, agent, direction, i);
                    currentWelfare = welfare.calculate(patch);

                    if(currentWelfare > maxWelfare){

                        maxWelfare = currentWelfare;
                        bestNeighbor = patch;
                    }

                }

            }
        }

        return bestNeighbor;
    }

}