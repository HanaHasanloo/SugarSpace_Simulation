package com.sugarspace.disease;

import com.sugarspace.agent.IAgent;
import com.sugarspace.util.CommonTools;
import com.sugarspace.world.IWorld;

import java.util.ArrayList;

public class WorldDisease implements IWorldDisease {

    private final ArrayList<char[]> diseases = new ArrayList<>();

    // Constructor
    public WorldDisease() {

        for (short i = 0; i < 10; i++) {
            diseases.add(CommonTools.setBitString(10));
        }

    }

    // Getter
    public ArrayList<char[]> getDiseases() {
        return diseases;
    }

    @Override
    public void assignInitialDiseases(IWorld world) {

        IAgent agent;

        for (int i = 0; i < world.getHabitants().getAgentNum(); i++) {

            agent = world.getHabitants().getAgents().get(i);

            for (char[] disease : world.getDisease().getDiseases())
                agent.getHealth().addDisease(disease);

        }
    }

}
