package com.sugarspace.disease;

import com.sugarspace.world.IWorld;

import java.util.ArrayList;

public interface IWorldDisease {

    ArrayList<char[]> getDiseases();

    void assignInitialDiseases(IWorld world);
}
