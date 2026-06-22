package com.sugarspace.rules;

import com.sugarspace.agent.AgentFactory;

public class RulesFactory
{
   public static ITransmitRule createTransmitRule(){

        return new TransmitRule();
   }

    public static ILendingRule createLendRule(){

         return new LendingRule();
   }

    public static IMigrationRule createMigrationRule(){

         return new MigrationRule();
   }

    public static IGrowthRule createGrowthRule(int wealthGrowBackInterval,
                                               int wealthGrowBackRate){

         return new GrowthRule(wealthGrowBackInterval, wealthGrowBackRate);
   }

    public static IImmuneRule createImmuneRule(){

         return new ImmuneRule();
   }

    public static IDeathRule createDeathRule(){


        return new DeathRule();
   }

    public static ITradingRule createTrade(){

         return new TradingRule();
   }

    public static IReproductionRule createReproductionRule(){

         return new ReproductionRule(new ReproductionHelper(),
                                     new AgentFactory());
   }

}
