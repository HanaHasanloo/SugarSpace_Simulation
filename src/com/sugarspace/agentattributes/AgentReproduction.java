package com.sugarspace.agentattributes;

import com.sugarspace.agent.Gender;

public class AgentReproduction implements IAgentReproduction {

    private Gender gender;

    private int[] fertileAge = new int[2];

    private boolean hasReproduce;

    //---Constructor--------------------------------------
    public AgentReproduction(int maxFertileAge, int minFertileAge, Gender gender){

        fertileAge[0] = maxFertileAge;
        fertileAge[1] = minFertileAge;
        this.gender = gender;

        hasReproduce = false;
    }


    //---Getter Methods-----------------------------------------
    @Override
    public int getMaxFertileAge() {
        return fertileAge[0];
    }

    @Override
    public int getMinFertileAge() {
        return fertileAge[1];
    }

    @Override
    public Gender getGender() {
        return gender;
    }

    @Override
    public boolean hasReproduce() {

        return hasReproduce;
    }

    //---------------------------------------------------------
    @Override
    public void setHasReproduce(boolean hasReproduce) {

        this.hasReproduce = hasReproduce;
    }

}