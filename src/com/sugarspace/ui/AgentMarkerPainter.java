package com.sugarspace.ui;

import com.sugarspace.agent.Gender;
import com.sugarspace.agent.IAgent;

import java.awt.Color;
import java.awt.Graphics2D;


public class AgentMarkerPainter implements IAgentMarkerPainter {

    @Override
    public void paintMarker(Graphics2D g2D, IAgent agent, int x, int y) {

        Gender gender = agent.getAgentReproduction().getGender();

        int fertileAge = agent.getAgentReproduction().getMaxFertileAge();
        int currentAge = agent.getLifeCycle().getAge();

        Color markerColor = resolveColor(gender, currentAge, fertileAge);

        if (markerColor == null)
            return;

        g2D.setColor(markerColor);
        drawSpot(x, y, g2D);
    }

    //---Helper Methods----------------------------------------------------
    private Color resolveColor(Gender gender, int currentAge, int fertileAge) {

        if (currentAge >= fertileAge)
            return Color.GRAY;

        if (gender == Gender.male)
            return Color.RED;

        if (gender == Gender.female)
            return Color.BLUE;

        return null;
    }

    private void drawSpot(int i, int j, Graphics2D g2D) {

        g2D.drawOval(i + 12, j + 11, 5, 5);
        g2D.fillOval(i + 12, j + 11, 5, 5);
    }
}