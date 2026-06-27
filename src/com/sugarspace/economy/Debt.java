package com.sugarspace.economy;

import com.sugarspace.agent.IAgent;

public class Debt implements IDebt {

    private IAgent lender;
    private IAgent borrower;
    private int deadline;
    //--------------------------------------------
    private int debtAmount;
    public int debt;
    private final int interset = 4;
    //--------------------------------------------
    Wealth wealthType;
    //--------------------------------------------;
    private boolean hasPaid;

    //---Constructor-------------------------------------------
    public Debt(IAgent lender, IAgent borrower, int debtAmount,
                Wealth wealth, boolean isExtension){

        this.lender = lender;
        this.borrower = borrower;
        this.debtAmount = debtAmount;

        wealthType = wealth;

        deadline = 0;

        debt = debtAmount * (1 + this.interset);

        hasPaid = false;

        if (!isExtension)
            giveDebt();

    }


    //----------------------------------------------------------
    @Override
    public void giveDebtBack() {

        if (wealthType == Wealth.sugar)
            repaySugarDebt();

        else if (wealthType == Wealth.spice)
            repaySpiceDebt();
    }

    @Override
    public IAgent getLender() {
        return lender;
    }

    @Override
    public IAgent getBorrower() {
        return borrower;
    }

    @Override
    public boolean hasPaid() {
        return hasPaid;
    }

    @Override
    public int getLeftDebt() {

        int leftDebt = 0;

        if (wealthType == Wealth.sugar)
            leftDebt = debt - borrower.getResources().getCurrentSugar() / 2;

        if (wealthType == Wealth.spice)
            leftDebt = debt - borrower.getResources().getCurrentSpice() / 2;

        return leftDebt;
    }

    @Override
    public void updateDeadline(){
        deadline ++;
    }

    @Override
    public int getDeadline(){
        return deadline;
    }


    //----------------------------------------------------------
    private void giveDebt(){

        if (wealthType == Wealth.sugar){

            borrower.getResources().updateSugar(debtAmount);
            lender.getResources().updateSugar(-debtAmount);
        }
        else if (wealthType == Wealth.spice){

            borrower.getResources().updateSpice(debtAmount);
            lender.getResources().updateSpice(-debtAmount);
        }

    }

    private void repaySugarDebt(){

        int agentSugar = borrower.getResources().getCurrentSugar();

        if (debt > agentSugar){

            borrower.getResources().updateSugar(-agentSugar / 2);
            lender.getResources().updateSugar(+agentSugar / 2);
        }
        else{

            borrower.getResources().updateSugar(-debt);
            lender.getResources().updateSugar(+debt);

            hasPaid = true;
        }
    }

    private void repaySpiceDebt(){

        int agentSpice = borrower.getResources().getCurrentSpice();

        if (debt > agentSpice){

            borrower.getResources().updateSpice(-agentSpice / 2);
            lender.getResources().updateSpice(+agentSpice / 2);
        }
        else{

            borrower.getResources().updateSpice(-debt);
            lender.getResources().updateSpice(+debt);

            hasPaid = true;
        }
    }

}