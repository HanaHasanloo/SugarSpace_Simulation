package com.sugarspace.economy;

import java.util.ArrayList;

public interface IWorldBank {

    ArrayList<IDebt> getDebts();

    void addDebt(IDebt newDebt);
}
