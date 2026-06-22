package com.sugarspace.welfare;

import com.sugarspace.agent.IAgent;
import com.sugarspace.world.IPatch;

public class Welfare implements IWelfare {

    private IAgent agent;

    //---Constructor------------------------------------------------
    public Welfare(IAgent agent){
        this.agent = agent;
    }

    //--------------------------------------------------------------------------------
    @Override
    public double calculate(IPatch patch) {

        int sugarMetabolism = agent.getGenetics().getSugarMetabolism();
        int spiceMetabolism = agent.getGenetics().getSpiceMetabolism();


        int willHaveSugar = patch.getSugar() + agent .getResources().getCurrentSugar()
                - sugarMetabolism;
        int willHaveSpice = patch.getSpice() + agent.getResources().getCurrentSpice()
                - spiceMetabolism;

        int totalM = sugarMetabolism + spiceMetabolism;

        return (Math.pow(willHaveSugar, ((double) sugarMetabolism / totalM))
                * Math.pow(willHaveSpice, ((double) spiceMetabolism / totalM)));
    }
}
