package com.sugarspace.agentattributes;

public class AgentResources implements IAgentResources {

    //---Fields-----------------------------------------------
    private final int initSugar;
    private int currentSugar;

    private final int initSpice;
    private int currentSpice;

    //---Constructor--------------------------------------------
    public AgentResources(int sugar, int spice){

        this.initSugar = sugar;
        currentSugar = initSugar + 400;

        this.initSpice = spice;
        currentSpice = initSpice + 400;
    }


    @Override
    public int getCurrentSugar() {
        return currentSugar;
    }

    @Override
    public int getCurrentSpice() {
        return currentSpice;
    }

    @Override
    public int getInitSugar() {
        return initSugar;
    }

    @Override
    public int getInitSpice() {
        return initSpice;
    }

    @Override
    public void updateSugar(int sugarDifference) {
        currentSugar += sugarDifference;
    }

    @Override
    public void updateSpice(int spiceDifference) {
        currentSpice += spiceDifference;
    }

}