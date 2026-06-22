package com.sugarspace.rules;

import com.sugarspace.agent.IAgent;

public interface IImmuneHelper {

   void makeAgentImmuneToDisease(char immune[], char []subStr,
                                 char []disease1, IAgent agent);


}
