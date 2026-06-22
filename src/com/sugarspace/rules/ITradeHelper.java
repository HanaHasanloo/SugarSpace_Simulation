package com.sugarspace.rules;

import com.sugarspace.agent.IAgent;

public interface ITradeHelper
{

     double getMRS(IAgent agent) ;



      double calculateP(double MRS1, double MRS2);


      void tradeProcess(IAgent agent1, IAgent agent2, double MRS1, double MRS2) ;




      boolean isTradeValid(IAgent agent1, IAgent agent2) ;




}
