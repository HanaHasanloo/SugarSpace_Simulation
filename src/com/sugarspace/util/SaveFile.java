package com.sugarspace.util;

import com.sugarspace.agent.IAgent;
import com.sugarspace.world.IWorldHabitants;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class SaveFile {

    public static void saveWealthFile(int[] arr, String address){

        try{
            var saver = new BufferedWriter(new FileWriter(address));

            for(int value : arr){
                saver.write(String.valueOf(value));
                saver.newLine();
            }

            saver.close();
            System.out.println("File including the wealth of survivals is saved !!");

        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void saveAgentWealth(IWorldHabitants habitants, String sugarAddress, String spiceAddress) {

        int agentNum = habitants.getAgentNum();
        int[] sugarArr = new int[agentNum];
        int[] spiceArr = new int[agentNum];

        for (int i = 0; i < agentNum; i++) {
            IAgent agent = habitants.getAgents().get(i);
            sugarArr[i] = agent.getResources().getCurrentSugar();
            spiceArr[i] = agent.getResources().getCurrentSpice();
        }

        saveWealthFile(sugarArr, sugarAddress);
        saveWealthFile(spiceArr, spiceAddress);
    }

}
