package com.sugarspace.ui;

import java.awt.Color;


public class WealthColorMapper implements IWealthColorMapper {

    @Override
    public Color getSugarColor(int currentValue, int maxValue) {

        int green = ((((maxValue - currentValue) * 135) / maxValue) + 120);
        int blue = (((maxValue - currentValue) * 255) / maxValue);

        return new Color(255, green, blue);
    }

    @Override
    public Color getSpiceColor(int currentValue, int maxValue) {

        int red = (((maxValue - currentValue) * (255 - 128)) / (maxValue - 0)) + 128;
        int green = (((maxValue - currentValue) * (255 - 0)) / (maxValue - 0));
        int blue = 128 + (((maxValue - currentValue) * (255 - 128)) / maxValue);

        return new Color(red, green, blue);
    }
}