package com.sugarspace.rules;

import com.sugarspace.world.IPatch;
import com.sugarspace.world.IWorld;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class GrowthRule implements IGrowthRule {

    private int wealthGrowBackInterval;
    private int wealthGrowBackRate;
    private final  ExecutorService executor = Executors.newFixedThreadPool(4);
    private  int  interval;

    //---Constructor-------------------------------------------------------
    public GrowthRule(int wealthGrowBackInterval,
                      int wealthGrowBackRate){

        this.wealthGrowBackInterval = wealthGrowBackInterval;
        this.wealthGrowBackRate = wealthGrowBackRate;

        interval = wealthGrowBackInterval;
    }

    //---------------------------------------------------------------------
    @Override
    public void execute(IWorld world,int side) {

        if (interval == 1) {

            executeMultiThread(world, side);
            interval = wealthGrowBackInterval;
        }
        else
            interval--;



    }
    public void executeMultiThread(IWorld world,int side) {

        Future<?> f1=executor.submit(() -> {
            updateRegion(world,0,world.getMap().getSide()-side,0,world.getMap().getSide()-side);
        });

        Future<?> f2= executor.submit(() -> {
            updateRegion(world,world.getMap().getSide()-side,world.getMap().getSide(),
                    world.getMap().getSide()-side,world.getMap().getSide());
        });

        Future<?> f3= executor.submit(() -> {
            updateRegion(world,0,world.getMap().getSide()-side,
                    world.getMap().getSide()-side,world.getMap().getSide());
        });

        Future<?> f4=  executor.submit(() -> {
            updateRegion(world,world.getMap().getSide()-side,world.getMap().getSide(),
                    0,world.getMap().getSide()-side );
        });

        try {
            f1.get();
            f2.get();
            f3.get();
            f4.get();

        }catch(Exception e)
        {
            e.printStackTrace();
        }


    }

      private  void updateRegion(IWorld world, int side1 , int side2, int side3, int side4) {

        for (int i = side1; i < side2; i++) {

            for (int j = side3; j < side4; j++) {

                IPatch patch = world.getMap().getPatch(i, j);
                int sugarDiff = patch.getMaxSugarCapacity() - patch.getSugar();
                int spiceDiff = patch.getMaxSpiceCapacity() - patch.getSpice();

                if (this.wealthGrowBackRate<= sugarDiff) patch.updateSugar(Math.min(wealthGrowBackRate,sugarDiff));
                if (wealthGrowBackRate <= spiceDiff) patch.updateSpice(Math.min(wealthGrowBackRate,spiceDiff));
            }
        }
    }

}