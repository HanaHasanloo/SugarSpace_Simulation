package com.sugarspace.agentattributes;

import com.sugarspace.agent.Gender;

public interface IAgentReproduction {
    //---Getter Methods---------------------
    int getMaxFertileAge();

    int getMinFertileAge();

    Gender getGender();

    boolean hasReproduce();

    //---Setter Methods----------------------
    void setHasReproduce(boolean hasReproduce);

}
