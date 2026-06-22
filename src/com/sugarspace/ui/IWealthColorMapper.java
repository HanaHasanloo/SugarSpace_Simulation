package com.sugarspace.ui;

import java.awt.Color;


public interface IWealthColorMapper {

    Color getSugarColor(int currentValue, int maxValue);

    Color getSpiceColor(int currentValue, int maxValue);
}