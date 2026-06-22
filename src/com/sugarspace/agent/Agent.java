package com.sugarspace.agent;

import com.sugarspace.agentattributes.*;
import com.sugarspace.core.BaseEntity;
import com.sugarspace.world.IPatch;

public class Agent extends BaseEntity implements IAgent {

    private IAgentResources resources;

    private IAgentGenetics genetics;

    private IAgentLifeCycle lifeCycle;

    private IAgentDebt debt;

    private IAgentHealth health;

    private IAgentReproduction reproduction;

    private IPatch patch;

    //---Constructor-----------------------------
    public Agent(IAgentResources resources, IAgentGenetics genetics,
                 IAgentReproduction reproduction, IAgentLifeCycle lifeCycle,
                 IAgentDebt debt, IAgentHealth health){

        this.resources = resources;
        this.genetics = genetics;
        this.lifeCycle = lifeCycle;
        this.debt = debt;
        this.health = health;
        this.reproduction = reproduction;
    }

    //---Getter Methods-----------------------------
    @Override
    public IAgentGenetics getGenetics() {
        return genetics;
    }

    @Override
    public IAgentLifeCycle getLifeCycle() {
        return lifeCycle;
    }

    @Override
    public IAgentResources getResources() {
        return resources;
    }

    @Override
    public IAgentReproduction getAgentReproduction() {
        return reproduction;
    }

    @Override
    public IAgentDebt getDebt() {
        return debt;
    }

    @Override
    public IAgentHealth getHealth() {
        return health;
    }

    @Override
    public IPatch getPatch() {
        return patch;
    }


    @Override
    public void setPatch(IPatch patch) {
        this.patch = patch;
    }
}