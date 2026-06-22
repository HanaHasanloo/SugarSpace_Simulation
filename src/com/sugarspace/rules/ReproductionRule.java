package com.sugarspace.rules;

import com.sugarspace.agent.*;
import com.sugarspace.world.*;

import java.util.ListIterator;

public class ReproductionRule implements IReproductionRule {

    IReproductionHelper help;
    IAgentFactory create;

    //---Constructor--------------------------------------
    public ReproductionRule(IReproductionHelper help,
                            IAgentFactory create){

        this.help = help;
        this.create = create;
    }

    public void execute(IWorld world) {

        for (IAgent agent : world.getHabitants().getAgents())
            agent.getAgentReproduction().setHasReproduce(false);


        IAgent mom, dad, child;

        for (int i = world.getHabitants().getAgentNum() - 1; i >= 0; i--){

            mom = world.getHabitants().getAgents().get(i);

            if (mom.getAgentReproduction().getGender() != Gender.female ||
                    !help.isAbleToReproduce(mom))
                continue;

            dad = help.chooseMate(world, mom);

            if ((dad != null) && help.isAbleToReproduce(dad) &&
                    !dad.getAgentReproduction().hasReproduce() &&
                    (help.hasEmptyNeighborPatch(world, mom) ||
                     help.hasEmptyNeighborPatch(world, dad))){

                IPatch childPatch = help.getChildPatch(mom, dad, world);

                if (childPatch != null) {
                    child = create.createReproducedAgent(mom, dad);

                    world.getHabitants().getAgents().add(child);

                    child.setPatch(childPatch);
                    childPatch.setAgent(child);

                    updatePatentsResources(mom, dad);

                    mom.getAgentReproduction().setHasReproduce(true);
                    dad.getAgentReproduction().setHasReproduce(true);
                }
            }

        }
    }

    //----------------------------------------------------------------------
    private void updatePatentsResources(IAgent mom, IAgent dad){

        dad.getResources().
            updateSugar(-dad.getResources().getInitSugar() / 2);

        mom.getResources().
            updateSugar(-mom.getResources().getInitSugar() / 2);


        dad.getResources().
            updateSpice(-dad.getResources().getInitSpice() / 2);

        mom.getResources().
            updateSpice(-mom.getResources().getInitSpice() / 2);
    }
}