package com.sugarspace.agentattributes;

public class AgentGenetics implements IAgentGenetics {

    //---Fields-----------------------------------------------
    private final int initSugarMetabolism;
    private int sugarMetabolism;

    private final int initSpiceMetabolism;
    private int spiceMetabolism;

    private final int vision;

    //---Constructor-------------------------------------------------------
    //---Considering first agents and the baby agents----------------------
    public AgentGenetics(int sugarMetabolism, int spiceMetabolism, int vision){

        this.sugarMetabolism = sugarMetabolism;
        initSugarMetabolism = sugarMetabolism;

        this.spiceMetabolism = spiceMetabolism;
        initSpiceMetabolism = spiceMetabolism;

        this.vision = vision;
    }


    @Override
    public int getVision() {
        return vision;
    }

    @Override
    public int getSugarMetabolism() {
        return sugarMetabolism;
    }

    @Override
    public int getSpiceMetabolism() {
        return spiceMetabolism;
    }

    @Override
    public int getInitSugarMetabolism() {
        return initSugarMetabolism;
    }

    @Override
    public int getInitSpiceMetabolism() {
        return initSpiceMetabolism;
    }

    @Override
    public void resetMetabolisms() {

        sugarMetabolism = initSugarMetabolism;
        spiceMetabolism = initSpiceMetabolism;
    }

    @Override
    public void increaseMetabolisms(int diseaseSeverity) {

        sugarMetabolism += diseaseSeverity;
        spiceMetabolism += diseaseSeverity;
    }


}