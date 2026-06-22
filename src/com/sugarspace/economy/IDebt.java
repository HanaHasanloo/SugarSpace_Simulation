package com.sugarspace.economy;

import com.sugarspace.agent.IAgent;

public interface IDebt {

     void giveDebtBack();

     IAgent getLender();

     IAgent getBorrower();

     boolean hasPaid();

     int getLeftDebt();

     void updateDeadline();

     int getDeadline();
}
