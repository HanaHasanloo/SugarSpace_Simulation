package com.sugarspace.world;

import com.sugarspace.disease.IWorldDisease;
import com.sugarspace.disease.WorldDisease;
import com.sugarspace.economy.IWorldBank;
import com.sugarspace.economy.WorldBank;

public class WorldFactory {

    public static IWorldDisease createWorldDisease(){

        return new WorldDisease();
    }

    public static IWorldHabitants createWorldHabitant(int agentNum){

        return new WorldHabitants(agentNum);
    }

    public static IWorldMap createWorldMap(int side){

        return new WorldMap(side);
    }

    public static IWorldBank createBank(){

        return new WorldBank();
    }

    public static IWorld createWorld(int side , int agentNum){

        return new World(side, agentNum);
    }


}
