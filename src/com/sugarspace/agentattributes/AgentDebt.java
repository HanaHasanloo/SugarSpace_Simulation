package com.sugarspace.agentattributes;

public class AgentDebt implements IAgentDebt {

    boolean hasDebt;

    public AgentDebt(boolean hasDebt){
        this.hasDebt = hasDebt;
    }

    //---Getter Methods----------------------------------------
    @Override
    public boolean hasDebt() {
        return hasDebt;
    }

    //---Setter Methods-----------------------------------------
    @Override
    public void setDebtState(boolean hasDebt) {
        this.hasDebt = hasDebt;
    }
}
