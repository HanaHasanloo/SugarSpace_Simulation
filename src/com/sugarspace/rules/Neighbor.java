package com.sugarspace.rules;

import com.sugarspace.agent.IAgent;
import com.sugarspace.world.IPatch;
import com.sugarspace.world.IWorld;

public class Neighbor {

    public static boolean isEmpty(IWorld world, IAgent agent,
                                  Directions direction, int i){

        int x = agent.getPatch().getX();
        int y = agent.getPatch().getY();


        return switch (direction){
            case left -> world.getMap().getPatch(x - i, y).getAgent() == null;

            case right -> world.getMap().getPatch(x + i, y).getAgent() == null;

            case up -> world.getMap().getPatch(x, y + i).getAgent() == null;

            case down -> world.getMap().getPatch(x, y - i).getAgent() == null;
        };
    }


    public static IPatch getPatchByDirection(IWorld world, IAgent agent,
                                      Directions direction, int distance) {

        int x = agent.getPatch().getX();
        int y = agent.getPatch().getY();


        return switch(direction){

            case left -> world.getMap().getPatch(x - distance, y);

            case down -> world.getMap().getPatch(x, y - distance);

            case right -> world.getMap().getPatch(x + distance, y);

            case up -> world.getMap().getPatch(x, y + distance);
        };
    }

    public static boolean isNeighborPatchValid(IWorld world, IAgent agent,
                                               Directions direction, int i){

        int x = agent.getPatch().getX();
        int y = agent.getPatch().getY();

        return switch (direction){
            case left -> (x - i >= 0) ;

            case right -> (x + i < world.getMap().getSide());

            case down -> (y - i >= 0);

            case up -> (y + i < world.getMap().getSide());
        };
    }
}