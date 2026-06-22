package com.sugarspace.agentattributes;

public class AgentLifeCycle implements IAgentLifeCycle {

    private int age;
    private final int maxAge;

    //---Constructor-----------------------------------------
    public AgentLifeCycle(int age, int maxAge){

        this.age = age;
        this.maxAge = maxAge;
    }

    //---Getter Methods---------------------------------------
    @Override
    public int getAge() {
        return age;
    }

    @Override
    public int getMaxAge() {
        return maxAge;
    }

    //----------------------------------------------------------

    @Override
    public void updateAge() {
        age++;
    }
}