package com.sugarspace.rules;

import com.sugarspace.agent.IAgent;
import com.sugarspace.util.CommonTools;
import com.sugarspace.world.IPatch;
import com.sugarspace.world.IWorld;
import static com.sugarspace.core.BaseEntity.random;

public class TransmitRule implements ITransmitRule {


    @Override
    public void execute(IWorld world) {

        for (IAgent agent : world.getHabitants().getAgents()) {

            if (agent.getHealth().getAgentDiseases().isEmpty())
                continue;

            transmitProcess(agent,world);
        }

    }

    //-----------------------------------------------------------------
    private void transmitProcess(IAgent agent, IWorld world) {

        Directions[] directions = CommonTools.shuffle();
        IPatch neighborPatch;

        for (Directions direction : directions){

            if (Neighbor.isNeighborPatchValid(world, agent, direction, 1) &&
                !Neighbor.isEmpty(world, agent, direction, 1)){

                neighborPatch = Neighbor.getPatchByDirection(world, agent, direction, 1);

                transferDisease(neighborPatch, agent);
            }
        }

    }

    private void transferDisease(IPatch neighborPatch, IAgent agent){

        int diseaseNumber = agent.getHealth().getAgentDiseases().size();

        char[] disease = agent.getHealth().getAgentDiseases()
                .get(random.nextInt(0, diseaseNumber));

        neighborPatch.getAgent().getHealth().addDisease(disease);

    }
}