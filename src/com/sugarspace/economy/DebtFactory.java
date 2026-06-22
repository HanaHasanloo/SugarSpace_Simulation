package com.sugarspace.economy;

import com.sugarspace.agent.IAgent;

public class DebtFactory {

    public static IDebt createInitialDebt(IAgent lender,
                                          IAgent borrower,
                                          int debtAmount,
                                          Wealth wealth){

        return new Debt(lender, borrower, debtAmount, wealth, false);
    }


    public static IDebt createExtensionDebt(IAgent lender,
                                            IAgent borrower,
                                            int debtAmount,
                                            Wealth wealth){

        return new Debt(lender, borrower, debtAmount, wealth, true);
    }

}