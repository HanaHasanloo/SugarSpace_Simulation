package com.sugarspace.rules;

import com.sugarspace.agent.AgentFactory;
import com.sugarspace.agent.IAgent;
import com.sugarspace.agent.IAgentFactory;
import com.sugarspace.welfare.IWelfare;
import com.sugarspace.welfare.Welfare;

public class TradeHelper implements ITradeHelper {

    public  double getMRS(IAgent agent) {

        double MRS = (double) (agent.getGenetics().getSugarMetabolism() *
                               agent.getResources().getCurrentSpice()) /
                              (agent.getGenetics().getSpiceMetabolism() *
                               agent.getResources().getCurrentSugar());
        return MRS;
    }

    public  double calculateP(double MRS1, double MRS2) {

        return Math.sqrt(MRS1 * MRS2);
    }

    public void tradeProcess(IAgent agent1, IAgent agent2,
                             double MRS1, double MRS2) {

        int rateP = (int) Math.round(calculateP(MRS1, MRS2));

        if (rateP == 0)
            return;

        if (MRS1 > MRS2) {

            if (rateP >= 1) {
                agent1.getResources().updateSpice(-rateP);
                agent2.getResources().updateSpice(+rateP);

                agent2.getResources().updateSugar(-1);
                agent1.getResources().updateSugar(+1);

            } else {
                agent1.getResources().updateSpice(-1);
                agent2.getResources().updateSpice(+1);

                agent2.getResources().updateSugar(-1 / rateP);
                agent1.getResources().updateSugar(+1 / rateP);
            }

        } else if (MRS1 < MRS2) {

            if (rateP >= 1) {
                agent2.getResources().updateSpice((short) -rateP);
                agent1.getResources().updateSpice((short) +rateP);

                agent1.getResources().updateSugar(-1);
                agent2.getResources().updateSugar(+1);

            } else {
                agent2.getResources().updateSpice(-1);
                agent1.getResources().updateSpice(+1);

                agent1.getResources().updateSugar(-1 / rateP);
                agent2.getResources().updateSugar(+1 / rateP);
            }
        }
    }

    public boolean isTradeValid(IAgent agent1, IAgent agent2) {

        IAgentFactory create = new AgentFactory();

        IAgent temp1 = create.createAgentSnapshot(agent1);
        IAgent temp2 = create.createAgentSnapshot(agent2);

        //---Needs factory---------------------------
        IWelfare welfare1 = new Welfare(temp1);
        IWelfare welfare2 = new Welfare(temp2);
        //-------------------------------------------

        double MRS1 = getMRS(temp1);
        double MRS2 = getMRS(temp2);

        double initAgent_1_Welfare = welfare1.calculate(temp1.getPatch());
        double initAgent_2_Welfare = welfare2.calculate(temp2.getPatch());

        tradeProcess(temp1, temp2, MRS1, MRS2);

        boolean isValid1 = welfare1.
                           calculate(temp1.getPatch()) > initAgent_1_Welfare;
        boolean isValid2 = welfare2.
                           calculate(temp2.getPatch()) > initAgent_2_Welfare;

        return isValid1 && isValid2;
    }

}