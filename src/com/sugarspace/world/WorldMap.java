package com.sugarspace.world;

public class WorldMap implements IWorldMap {

    private final int side;
    private IPatch[][] patches;

    //---Constructor------------------------------
    public WorldMap (int side) {

        this.side = side;
        this.patches = new IPatch[side][side];// initialize with null references

        initial();
    }

    private void initial(){

        for(short i = 0; i < side; i++)
            for(short j = 0; j < side; j++)
                patches[i][j] = new Patch(i, j);

    }

    @Override
    public int getSide() {
        return side;
    }

    @Override
    public IPatch[][] getPatches() {
        return patches;
    }

    @Override
    public IPatch getPatch(int x, int y ) {
        return patches[x][y];
    }

}
