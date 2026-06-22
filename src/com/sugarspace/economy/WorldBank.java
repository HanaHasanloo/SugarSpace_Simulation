package com.sugarspace.economy;

import java.util.ArrayList;

public class WorldBank implements IWorldBank {

    private ArrayList<IDebt> debts = new ArrayList<>();

    @Override
    public ArrayList<IDebt> getDebts(){
        return debts;
    }

    @Override
    public void addDebt(IDebt newDebt){
        debts.add(newDebt);
    }

}