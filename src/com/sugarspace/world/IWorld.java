package com.sugarspace.world;

import com.sugarspace.disease.IWorldDisease;
import com.sugarspace.economy.IWorldBank;

public interface IWorld {

    //---Getter Methods-----------------------------
    IWorldMap getMap();

    IWorldHabitants getHabitants() ;

    IWorldDisease getDisease();

    IWorldBank getBank();


}
