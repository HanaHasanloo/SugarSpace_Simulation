package com.sugarspace.agent;

public interface IAgentFactory {

    IAgent createRandomAgent();

    IAgent createReproducedAgent(IAgent mom, IAgent dad);

    IAgent createAgentSnapshot(IAgent other);

}