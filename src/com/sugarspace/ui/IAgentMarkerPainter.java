package com.sugarspace.ui;

import com.sugarspace.agent.IAgent;

import java.awt.Graphics2D;


public interface IAgentMarkerPainter {

    void paintMarker(Graphics2D g2D, IAgent agent, int x, int y);
}