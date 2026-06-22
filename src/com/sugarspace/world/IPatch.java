package com.sugarspace.world;

import com.sugarspace.agent.IAgent;

public interface IPatch {

    //-----Getter methods-------------------------------
    int getMaxSugarCapacity();

    int getMaxSpiceCapacity();

    int getSugar();

    int getSpice();

    IAgent getAgent();

    int getX();

    int getY();

    void updateSugar(int sugar);

    void updateSpice(int spice);

    //---Setter_Methods---------------------------------
    void setAgent(IAgent agent) ;
}