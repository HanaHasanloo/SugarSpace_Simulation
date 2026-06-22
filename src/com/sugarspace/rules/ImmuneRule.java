package com.sugarspace.rules;

import com.sugarspace.agent.IAgent;
import com.sugarspace.core.BaseEntity;
import com.sugarspace.util.CommonTools;
import com.sugarspace.world.IWorld;

import java.util.ArrayList;

public class ImmuneRule extends BaseEntity implements IImmuneRule {

    IImmuneHelper help = RulesHelperFactory.createImmuneHelper();

    @Override
    public void execute(IWorld world) {

        changeAgentImmuneSystem(world);
        applyDiseaseSideEffect(world);

    }

    //-------------------------------------------------
    private void changeAgentImmuneSystem(IWorld world){

        char[] immune, disease1;
        char[] subStr = new char[10];

        for (IAgent agent : world.getHabitants().getAgents()) {

            immune = agent.getHealth().getImmunesystem();
            //---Picking a disease string----------------
            disease1 = world.getDisease().
                    getDiseases().get(random.nextInt(0, 10));


            help.makeAgentImmuneToDisease(immune,subStr,disease1,agent);

        }
    }


    private void applyDiseaseSideEffect(IWorld world){

        int diseaseSeverity;
        ArrayList<char[]> diseases;

        for (IAgent agent : world.getHabitants().getAgents()){

            agent.getGenetics().resetMetabolisms();

            diseases = agent.getHealth().getAgentDiseases();

            for (int i = 0; i < diseases.size(); i++){


                if (CommonTools.isSubString
                        (agent.getHealth().getImmunesystem(), diseases.get(i)))
                    continue;

                diseaseSeverity = agent.getHealth().getDiseaseSeverity();

                agent.getGenetics().increaseMetabolisms(diseaseSeverity);
            }

        }


    }


}