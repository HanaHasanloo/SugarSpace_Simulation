package com.sugarspace.rules;

import com.sugarspace.agent.IAgent;
import com.sugarspace.world.IWorld;

public class RulesHelperFactory {

    public static IReproductionHelper createReproductionHelper(){

        return new ReproductionHelper();
    }

    public static ILendHelper createLendingHelper(){

        return new LendHelper();
    }

    public static IImmuneHelper createImmuneHelper(){

        return new ImmuneHelper();
    }

    public static ITradeHelper createTradeHelper(){

        return new TradeHelper();
    }
}
