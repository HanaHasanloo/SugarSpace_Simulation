package com.sugarspace.rules;

import com.sugarspace.agent.IAgent;
import com.sugarspace.util.CommonTools;

public class ImmuneHelper implements IImmuneHelper {

    @Override
    public void makeAgentImmuneToDisease(char immune[], char[] subStr,
                                         char[] disease, IAgent agent) {

        int bestIndex = getBestIndex(subStr, immune, disease);

        if (bestIndex == -1)
            return;

        for (short j = 0; j < 10; j++)
            subStr[j] = immune[bestIndex + j];

        int firstBitDifference =
                CommonTools.firstBitDifference(subStr, disease);

        if (firstBitDifference != -1) {
            agent.getHealth().setImmuneSystem(bestIndex + firstBitDifference);
            agent.getHealth().getAgentDiseases().remove(disease);
        }

    }


    //-------------------------------------------------------------------------------
    private int getBestIndex(char[] subStr, char[] immune, char[] disease) {

        int distance;
        int minDistance = 10;
        int bestIndex = -1;

        for (int i = 0; i < 41; i++) {

            for (int j = 0; j < 10; j++)
                subStr[j] = immune[i + j];

            distance = CommonTools.hamming(subStr, disease);

            if (distance < minDistance && distance != 0) {
                minDistance = distance;
                bestIndex = i;
            }

        }

        return bestIndex;

    }

}