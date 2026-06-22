package com.sugarspace.ui;

import com.sugarspace.agent.IAgent;
import com.sugarspace.world.IWorld;

import javax.swing.*;
import java.awt.*;

public class WorldPanel extends JPanel {

    private static final int MAX_WEALTH_VALUE = 25;

    private final IWorld world;
    private final IWealthColorMapper colorMapper;
    private final IAgentMarkerPainter markerPainter;
    protected final int cellSize = 15;

    public WorldPanel(IWorld world) {
        this(world, new WealthColorMapper(), new AgentMarkerPainter());
    }

    public WorldPanel(IWorld world, IWealthColorMapper colorMapper,
                      IAgentMarkerPainter markerPainter) {

        this.world = world;
        this.colorMapper = colorMapper;
        this.markerPainter = markerPainter;

        this.setPreferredSize(new Dimension(800, 800));
    }

    @Override
    public void paintComponent(Graphics g) {

        super.paintComponent(g);
        Graphics2D g2D = (Graphics2D) g;

        int side = world.getMap().getSide();

        for (int i = 0; i < cellSize * side; i += cellSize)
            for (int j = 0; j < cellSize * side; j += cellSize)
                paintCell(g2D, i, j);
    }

    //---Helper Methods------------------------------------------------------
    private void paintCell(Graphics2D g2D, int i, int j) {

        paintSugar(g2D, i, j);
        paintSpice(g2D, i, j);
        paintAgentIfPresent(g2D, i, j);
    }

    private void paintSugar(Graphics2D g2D, int i, int j) {

        int sugar = world.getMap().getPatch(i / cellSize, j / cellSize).getSugar();

        g2D.setColor(colorMapper.getSugarColor(sugar, MAX_WEALTH_VALUE));
        g2D.fillRect((i + cellSize), (j + (cellSize / 2)),
                (int) Math.ceil((double) cellSize / 2), cellSize);
    }

    private void paintSpice(Graphics2D g2D, int i, int j) {

        int spice = world.getMap().getPatch(i / cellSize, j / cellSize).getSpice();

        g2D.setColor(colorMapper.getSpiceColor(spice, MAX_WEALTH_VALUE));
        g2D.fillRect((i + (cellSize / 2)), (j + (cellSize / 2)),
                (int) Math.ceil((double) cellSize / 2), cellSize);
    }

    private void paintAgentIfPresent(Graphics2D g2D, int i, int j) {

        IAgent agent = world.getMap().getPatch(i / cellSize, j / cellSize).getAgent();

        if (agent == null || !world.getHabitants().getAgents().contains(agent))
            return;

        markerPainter.paintMarker(g2D, agent, i, j);
    }
}