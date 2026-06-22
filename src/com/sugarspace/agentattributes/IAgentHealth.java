package com.sugarspace.agentattributes;

import java.util.ArrayList;

public interface IAgentHealth {

    //---Getter Methods---------------
    int getDiseaseSeverity();

    void addDisease(char[]disease);

    char[] getImmunesystem();

    ArrayList<char[]> getAgentDiseases();

    //---Setter Methods----------------
    void setImmuneSystem(int index);
    //Don't need setter for diseases because it'll be set is DiseaseService---
    void setDiseaseSeverity();

}