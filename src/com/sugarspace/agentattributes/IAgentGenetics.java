package com.sugarspace.agentattributes;

public interface IAgentGenetics {
    //---Getter Methods--------------------------------------------
    int getVision();

    int getSugarMetabolism();

    int getSpiceMetabolism();

    int getInitSugarMetabolism();

    int getInitSpiceMetabolism();

    void resetMetabolisms();

    void increaseMetabolisms(int diseaseSeverity);

    //changing of metabolism is the side effect of disease---
}