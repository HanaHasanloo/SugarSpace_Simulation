package com.sugarspace.agentattributes;

import java.util.ArrayList;
import static com.sugarspace.core.BaseEntity.random;


public class AgentHealth implements IAgentHealth {

    private int diseaseSeverity;
    private char[] immuneSystem;
    private ArrayList<char[]> agentDiseases = new ArrayList<>();

    //---Constructor--------------------------------------------
    public AgentHealth(int diseaseSeverity, char[] immuneSystem){

        this.diseaseSeverity = diseaseSeverity;
        this.immuneSystem = immuneSystem;
    }


    //---Getter Methods--------------------------------------------
    @Override
    public int getDiseaseSeverity() {

        setDiseaseSeverity();
        return diseaseSeverity;
    }

    @Override
    public void setDiseaseSeverity(){

        this.diseaseSeverity = random.nextInt(1,4);
    }

    @Override
    public void addDisease(char[] disease) {

        if (!agentDiseases.contains(disease))
            agentDiseases.add(disease);
    }

    @Override
    public char[] getImmunesystem() {
        return immuneSystem;
    }

    @Override
    public ArrayList<char[]> getAgentDiseases() {
        return agentDiseases;
    }

    @Override
    public void setImmuneSystem(int index) {

        if (immuneSystem[index] == '0')
            immuneSystem[index] = '1';

        else if (immuneSystem[index] == '1')
            immuneSystem[index] = '0';
    }



}