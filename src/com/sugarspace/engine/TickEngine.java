package com.sugarspace.engine;

import com.sugarspace.agent.IAgent;
import com.sugarspace.economy.*;
import com.sugarspace.rules.*;
import com.sugarspace.world.*;

import java.util.ArrayList;
import java.util.Iterator;


public class TickEngine implements ITickEngine{

    private int currentTick;


    private final IGrowthRule growthRule;
    private final IMigrationRule migrationRule;
    private final IDeathRule deathRule;
    private final IReproductionRule reproductionRule;
    private final ITradingRule tradingRule;
    private final ILendingRule lendingRule;
    private final IImmuneRule immuneRule;
    private final ITransmitRule transmitRule;


    //---Constructor-------------------------------
    public TickEngine (IGrowthRule growthRule, IMigrationRule migrationRule,
                       IDeathRule deathRule, IReproductionRule reproductionRule,
                       ITradingRule tradingRule, ILendingRule lendingRule,
                       IImmuneRule immuneRule, ITransmitRule transmitRule){


        this.growthRule = growthRule;
        this.migrationRule = migrationRule;
        this.deathRule = deathRule;
        this.reproductionRule = reproductionRule;
        this.tradingRule = tradingRule;
        this.lendingRule = lendingRule;
        this.immuneRule = immuneRule;
        this.transmitRule = transmitRule;

        currentTick = 0;
    }


    @Override
    public void tickOccur(IWorld world) {

        executeTick(world);
        ageingAgent(world);

        currentTick ++;

    }

    @Override
    public int getCurrentTick() {

        return currentTick;
    }

    //---------------------------------------------
    private void executeTick(IWorld world){

        growthRule.executeMultiThread(world,20);

        migrationRule.execute(world);

        deathRule.execute(world);

        reproductionRule.execute(world);

        tradingRule.execute(world);

        lendingRule.execute(world, Wealth.sugar);
        lendingRule.execute(world, Wealth.spice);

        immuneRule.execute(world);

        transmitRule.execute(world);

    }

    private void ageingAgent(IWorld world){

        for (IAgent iAgent : world.getHabitants().getAgents())
            iAgent.getLifeCycle().updateAge();
    }
}