package com.sugarspace.agentattributes;

public interface IAgentResources {
    //---Getter Methods--------------------
    int getCurrentSugar();

    int getCurrentSpice();

    int getInitSugar();

    int getInitSpice();

    //--------------------------------------
    void updateSugar(int differenceSugar);

    void updateSpice(int differenceSpice);

}
