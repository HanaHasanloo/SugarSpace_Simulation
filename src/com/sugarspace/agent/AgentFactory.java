package com.sugarspace.agent;

import com.sugarspace.agentattributes.*;
import com.sugarspace.core.BaseEntity;
import com.sugarspace.util.CommonTools;

public class AgentFactory extends BaseEntity implements IAgentFactory {

    @Override
    public IAgent createRandomAgent() {

        IAgentResources resources = createResources();

        IAgentGenetics genetics = createGenetics();

        IAgentLifeCycle lifeCycle = createLifeCycle();

        IAgentDebt debt = createAgentDebt();

        IAgentHealth health = createHealth();

        IAgentReproduction reproduction = createReproduction();
        //-------------------------------------------------------------------------------------

        return new Agent(resources, genetics, reproduction, lifeCycle, debt, health);
    }

    @Override
    public IAgent createReproducedAgent(IAgent mom, IAgent dad) {

        IAgentResources resources = createResources(mom.getResources(), dad.getResources());

        IAgentGenetics genetics = createGenetics(mom.getGenetics(), dad.getGenetics());

        IAgentLifeCycle lifeCycle = createLifeCycle();

        IAgentDebt debt = createAgentDebt();

        IAgentHealth health = createHealth();

        IAgentReproduction reproduction = createReproduction();
        //---------------------------------------------------------------------------------------

        return new Agent(resources, genetics, reproduction, lifeCycle, debt, health);
    }

    @Override
    public IAgent createAgentSnapshot(IAgent other) {

        int sugar = other.getResources().getInitSugar();
        int spice = other.getResources().getInitSpice();

        IAgentResources resources = new AgentResources(sugar, spice);

        //---------------------------------------------------------------------------
        int sugarMetabolism = other.getGenetics().getInitSugarMetabolism();
        int spiceMetabolism = other.getGenetics().getInitSpiceMetabolism();
        int vision = other.getGenetics().getVision();
        IAgentGenetics genetics =
                new AgentGenetics(sugarMetabolism, spiceMetabolism, vision);

        IAgent snapshot = new Agent(resources, genetics,
                null, null, null, null);
        snapshot.setPatch(other.getPatch());

        return snapshot;
    }


    private IAgentResources createResources(){

        int sugar = random.nextInt(2, 25);
        int spice = random.nextInt(2, 25);

        return new AgentResources(sugar, spice);
    }

    private IAgentResources createResources(IAgentResources momResource,
                                                  IAgentResources dadResource){

        int sugar = (momResource.getInitSugar() + dadResource.getInitSugar()) / 2;
        int spice = (momResource.getInitSpice() + dadResource.getInitSpice()) / 2;

        return new AgentResources(sugar, spice);
    }

    private IAgentGenetics createGenetics(){

        int sugarMetabolism = random.nextInt(1, 5);
        int spiceMetabolism = random.nextInt(1, 5);
        int vision = random.nextInt(1, 10);

        return new AgentGenetics(sugarMetabolism, spiceMetabolism, vision);
    }

    private IAgentGenetics createGenetics(IAgentGenetics momGenetics,
                                                IAgentGenetics dadGenetics){

        int sugarMetabolism = (momGenetics.getSugarMetabolism() +
                               dadGenetics.getSugarMetabolism()) / 2;

        int spiceMetabolism = (momGenetics.getSpiceMetabolism() +
                               dadGenetics.getSpiceMetabolism()) / 2;

        int vision = (momGenetics.getVision() + dadGenetics.getVision()) / 2;

        return new AgentGenetics(sugarMetabolism, spiceMetabolism, vision);
    }

    private IAgentLifeCycle createLifeCycle(){

        int maxAge = random.nextInt(60, 100);

        return new AgentLifeCycle(0, maxAge);
    }

    private IAgentHealth createHealth(){

        int diseaseSeverity = random.nextInt(1, 4);

        return new AgentHealth(diseaseSeverity, CommonTools.setBitString(50));
    }

    private IAgentDebt createAgentDebt(){
        return new AgentDebt(false);
    }

    private IAgentReproduction createReproduction(){

        int maxFertileAge = random.nextInt(45, 60);
        int minFertileAge =random.nextInt(15, 17);

        Gender gender = (random.nextBoolean() ? Gender.female : Gender.male);

        return new AgentReproduction(maxFertileAge, minFertileAge, gender);
    }
}