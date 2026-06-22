package com.sugarspace.world;

import com.sugarspace.agent.*;

public class Patch implements IPatch {

    private int sugar;
    private final int maxSugarCapacity;

    private int spice;
    private final int maxSpiceCapacity;

    private int x;
    private int y;

    private IAgent agent;

    //---Constructor--------------------------------------------------------
    public Patch(int x, int y){

        this.x = x;
        this.y = y;

        maxSugarCapacity = getMaxCapacity(37, 13, 13, 37);
        this.sugar = maxSugarCapacity;

        maxSpiceCapacity = getMaxCapacity(13, 13, 37, 37);
        spice = maxSpiceCapacity;

        agent = null;
    }

    private int getMaxCapacity(int x1, int y1, int x2, int y2){

        int d1 = (int) Math.round(Math.sqrt(Math.pow(x - x1, 2) + Math.pow(y - y1, 2)));
        int d2 = (int) Math.round(Math.sqrt(Math.pow(x - x2, 2) + Math.pow(y - y2, 2)));

        int hill1Capacity = Math.max(0, 25 - d1);
        int hill2Capacity = Math.max(0, 25 - d2);

        return hill1Capacity + hill2Capacity;
    }

    //-----Getter methods----------------------------------------------------
    @Override
    public int getMaxSugarCapacity() {
        return maxSugarCapacity;
    }

    @Override
    public int getMaxSpiceCapacity() {
        return maxSpiceCapacity;
    }

    @Override
    public int getSugar() {
        return sugar;
    }

    @Override
    public int getSpice() {
        return spice;
    }

    @Override
    public IAgent getAgent() {
        return agent;
    }

    @Override
    public int getX() {
        return x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public void updateSugar(int sugar) {
        this.sugar += sugar;
    }

    @Override
    public void updateSpice(int spice) {
        this.spice += spice;
    }

    //-----Setter methods---------------------------------------------------
    @Override
    public void setAgent(IAgent agent) {
        this.agent =  agent;
    }
}