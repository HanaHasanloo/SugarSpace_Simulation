package com.sugarspace.rules;

import com.sugarspace.agent.IAgent;
import com.sugarspace.economy.Wealth;

public interface ILendHelper {

    boolean isLender(IAgent agent, Wealth wealth);

    int debtCapacity(IAgent agent, Wealth wealth);

    int debtAmount(IAgent agent, Wealth wealth);

}
