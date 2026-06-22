package com.sugarspace.engine;

import com.sugarspace.rules.*;

public class TickEngineFactory {

    public static TickEngine createTickEngine(int wealthGrowBackInterval,
                                              int wealthGrowBackRate) {

        IGrowthRule growthRule =
                RulesFactory.createGrowthRule(wealthGrowBackInterval, wealthGrowBackRate);

        IMigrationRule migrationRule = RulesFactory.createMigrationRule();

        IDeathRule deathRule = RulesFactory.createDeathRule();

        IReproductionRule reproductionRule = RulesFactory.createReproductionRule();

        ITradingRule tradingRule = RulesFactory.createTrade();

        ILendingRule lendingRule = RulesFactory.createLendRule();

        IImmuneRule immuneRule = RulesFactory.createImmuneRule();

        ITransmitRule transmitRule = RulesFactory.createTransmitRule();

        //---------------------------------------------------------------------

        return new TickEngine (growthRule, migrationRule,
                               deathRule, reproductionRule,
                               tradingRule, lendingRule,
                               immuneRule, transmitRule);

    }

}