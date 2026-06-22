package com.sugarspace.rules;

import com.sugarspace.agent.*;
import com.sugarspace.core.BaseEntity;
import com.sugarspace.util.CommonTools;
import com.sugarspace.world.*;

import java.util.ArrayList;

public class ReproductionHelper extends BaseEntity implements IReproductionHelper {


    @Override
    public boolean isAbleToReproduce(IAgent agent) {

        int age = agent.getLifeCycle().getAge();

        boolean isAbleFertilicly =
                age >= agent.getAgentReproduction().getMinFertileAge()
                        && age < agent.getAgentReproduction().getMaxFertileAge();


        boolean isAbleEconomicly =
                (agent.getResources().getCurrentSugar() >=
                        agent.getResources().getInitSugar()) &&
                        (agent.getResources().getCurrentSpice() >=
                                agent.getResources().getInitSpice());

        return isAbleEconomicly && isAbleFertilicly;
    }

    @Override
    public IAgent chooseMate(IWorld world, IAgent agent) {

        ArrayList<IAgent> mates = new ArrayList<>();
        Directions[] directions = CommonTools.shuffle();
        IAgent mate;

        for (Directions direction : directions) {

            if (!Neighbor.isNeighborPatchValid(world, agent, direction, 1) ||
                    Neighbor.isEmpty(world, agent, direction, 1))
                continue;

            mate = Neighbor.getPatchByDirection(world, agent, direction, 1).getAgent();

            if (mate.getAgentReproduction().getGender() == Gender.male)
                mates.add(mate);

        }

        if (!mates.isEmpty())
            return mates.get(random.nextInt(0, mates.size()));

        return null;
    }

    @Override
    public boolean hasEmptyNeighborPatch(IWorld world, IAgent agent) {

        Directions[] directions = CommonTools.shuffle();

        for (Directions direction : directions)
            if (Neighbor.isNeighborPatchValid(world, agent, direction, 1) &&
                Neighbor.isEmpty(world, agent, direction, 1))
                return true;

        return false;
    }

    @Override
    public IPatch getChildPatch(IAgent mom, IAgent dad, IWorld world) {

        ArrayList<IPatch> patches = new ArrayList<>();

        //---Checking & listing corresponding patches------------
        //---Evaluating mom's neighbor patches-------------------
        addParentEmptyNeighborPatch(mom, world, patches);

        //---Evaluating dad's neighbor patches-------------------
        addParentEmptyNeighborPatch(dad, world, patches);

        if (!patches.isEmpty())
            return patches.get(random.nextInt(0, patches.size()));
        else
            return null;
    }

    //-----------------------------------------------------------------------
    private void addParentEmptyNeighborPatch(IAgent parent, IWorld world,
                                             ArrayList<IPatch> patches) {

        Directions[] directions = CommonTools.shuffle();

        for (Directions direction : directions) {
            if (Neighbor.isNeighborPatchValid(world, parent, direction, 1) &&
                    Neighbor.isEmpty(world, parent, direction, 1))
                patches.add(Neighbor.getPatchByDirection(world, parent, direction, 1));

        }

    }
}