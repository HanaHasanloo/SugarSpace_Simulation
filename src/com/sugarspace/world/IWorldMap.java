package com.sugarspace.world;

public interface IWorldMap {

    int getSide();

    IPatch[][] getPatches();

    IPatch getPatch(int x, int y );
}
