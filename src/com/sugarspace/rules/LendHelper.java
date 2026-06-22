package com.sugarspace.rules;

import com.sugarspace.agent.IAgent;
import com.sugarspace.economy.Wealth;

public class LendHelper implements ILendHelper {

    @Override
    public boolean isLender(IAgent agent, Wealth wealth) {

        boolean isLender = false;

        if (isElder(agent))
            isLender = true;

        else if (isFertile(agent))
            isLender = debtCapacity(agent, wealth) > 0;

        return isLender;
    }

    @Override
    public int debtCapacity(IAgent agent, Wealth wealth) {

        int debtCapacity = 0;

        if (wealth == Wealth.sugar){

            if (isElder(agent))
                debtCapacity = elderSugarCapacity(agent);

            else if (isFertile(agent))
                debtCapacity = fertileSugarCapacity(agent);
        }
        else{
            if (isElder(agent))
                debtCapacity = elderSpiceCapacity(agent);

            else if (isFertile(agent))
                debtCapacity = fertileSpiceCapacity(agent);
        }

        return debtCapacity;
    }

    @Override
    public int debtAmount(IAgent agent, Wealth wealth) {

        int debtAmount;

        if (wealth == Wealth.sugar)
            debtAmount = - fertileSugarCapacity(agent);
        else
            debtAmount = - fertileSpiceCapacity(agent);

        return debtAmount;
    }

    //------------------------------------------------------
    private int elderSugarCapacity(IAgent agent){

        return agent.getResources().getCurrentSugar() / 2;
    }

    private int elderSpiceCapacity(IAgent agent){

        return agent.getResources().getCurrentSpice() / 2;
    }

    private int fertileSugarCapacity(IAgent agent){

        int maxRequiredSugar = (agent.getAgentReproduction().getMaxFertileAge() -
                 agent.getLifeCycle().getAge() - 1) *
                (agent.getGenetics().getSugarMetabolism() +
                 agent.getResources().getInitSugar());

        return  agent.getResources().getCurrentSugar() - maxRequiredSugar;
    }

    private int fertileSpiceCapacity(IAgent agent){

        int maxRequiredSpice = (agent.getAgentReproduction().getMaxFertileAge() -
                 agent.getLifeCycle().getAge() - 1) *
                (agent.getGenetics().getSpiceMetabolism() +
                 agent.getResources().getInitSpice());

        return agent.getResources().getCurrentSpice() - maxRequiredSpice;

    }

    private boolean isElder(IAgent agent){

        return agent.getLifeCycle().getAge() >=
                agent.getAgentReproduction().getMaxFertileAge();
    }

    private boolean isFertile(IAgent agent){

        return (agent.getLifeCycle().getAge() >=
                agent.getAgentReproduction().getMinFertileAge()) && !isElder(agent);
    }

}