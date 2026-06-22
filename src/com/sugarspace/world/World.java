package com.sugarspace.world;

import com.sugarspace.agent.IAgent;
import com.sugarspace.core.BaseEntity;
import com.sugarspace.disease.IWorldDisease;
import com.sugarspace.economy.IWorldBank;

import java.util.Random;

public class World extends BaseEntity implements IWorld {

     IWorldHabitants habitants;
     IWorldMap map;
     IWorldDisease disease;
     IWorldBank bank;



    //---Constructor-----------------------------------
    public World(int side, int agentNum) {

        habitants = WorldFactory.createWorldHabitant(agentNum);

        map = WorldFactory.createWorldMap(side);

        disease = WorldFactory.createWorldDisease();

        bank = WorldFactory.createBank();

        initializeAgents();
        disease.assignInitialDiseases(this);
    }


    //---Getter Methods---------------------------------
    @Override
    public IWorldMap getMap() {
        return map;
    }

    @Override
    public IWorldHabitants getHabitants() {
        return habitants;
    }

    @Override
    public IWorldDisease getDisease() {
        return disease;
    }

    @Override
    public IWorldBank getBank() {
        return bank;
    }

    //-------------------------------------------------------------
    private void initializeAgents() {

        for (IAgent agent : habitants.getAgents()) {

            IPatch patch;

            do {
                int x = random.nextInt(map.getSide());
                int y = random.nextInt(map.getSide());

                patch = map.getPatch(x, y);

            } while (patch.getAgent() != null);

            patch.setAgent(agent);
            agent.setPatch(patch);
        }
    }

}