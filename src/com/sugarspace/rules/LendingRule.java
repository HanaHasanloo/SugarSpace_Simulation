package com.sugarspace.rules;

import com.sugarspace.agent.IAgent;
import com.sugarspace.core.BaseEntity;
import com.sugarspace.economy.DebtFactory;
import com.sugarspace.economy.IDebt;
import com.sugarspace.economy.Wealth;
import com.sugarspace.util.CommonTools;
import com.sugarspace.world.IWorld;

import java.util.ArrayList;

public class LendingRule extends BaseEntity implements ILendingRule {

    private final ILendHelper help = RulesHelperFactory.createLendingHelper();

    @Override
    public void execute(IWorld world, Wealth wealth) {

        generateNewDebts(world, wealth);
        checkDebts(world, wealth);

    }

    //---ExecuteHelper-----------------------------------------
    private void generateNewDebts(IWorld world, Wealth wealth){

        var borrowers = new ArrayList<IAgent>();
        var debtAmounts = new ArrayList<Integer>();
        Directions[] directions = CommonTools.shuffle();

        IAgent lender, borrower;
        int index;

        for (int i = 0; i < world.getHabitants().getAgentNum(); i++){

            lender = world.getHabitants().getAgents().get(i);

            if (!help.isLender(lender, wealth) && lender.getDebt().hasDebt())
                continue;


            for (Directions direction : directions){

                if (Neighbor.isNeighborPatchValid(world, lender, direction, 1) &&
                    !Neighbor.isEmpty(world, lender, direction, 1)){

                    borrower = Neighbor.
                            getPatchByDirection(world, lender, direction, 1).getAgent();

                    addSuitableBorrower(borrower, lender, wealth,
                            borrowers, debtAmounts);
                }

            }

            if (!borrowers.isEmpty()) {
                index = random.nextInt(0, borrowers.size());

                borrower = borrowers.get(index);

                world.getBank().addDebt(DebtFactory.
                        createInitialDebt(lender, borrower,
                                debtAmounts.get(index), wealth));

                borrower.getDebt().setDebtState(true);
                lender.getDebt().setDebtState(true);
            }

        }
    }

    private void checkDebts(IWorld world, Wealth wealth){

        IDebt debt;

        //---Checking debts' deadline------------------
        for (int i = world.getBank().getDebts().size() - 1 ; i >= 0; i--) {

            debt = world.getBank().getDebts().get(i);

            if (debt.getDeadline() != 10){

                debt.updateDeadline();
                continue;
            }

            if (areTheyAlive(debt.getLender(), debt.getBorrower(), world)){
                debt.giveDebtBack();

                if (!debt.hasPaid()){

                    world.getBank().addDebt(DebtFactory.
                            createExtensionDebt(debt.getLender(), debt.getBorrower(),
                                        debt.getLeftDebt(), wealth));
                }

                world.getBank().getDebts().remove(i);
            }
        }



    }

    //---------------------------------------------------------
    private boolean isBorrower(IAgent borrower, IAgent lender, Wealth wealth){

        IReproductionHelper helper = new ReproductionHelper();

        return helper.isAbleToReproduce(borrower) && !help.isLender(borrower, wealth)
               && help.debtCapacity(lender, wealth) >= help.debtAmount(borrower, wealth);
    }

    private void addSuitableBorrower(IAgent borrower, IAgent lender, Wealth wealth,
                                     ArrayList<IAgent> borrowers,
                                     ArrayList<Integer> debtAmounts){

        if (isBorrower(borrower, lender, wealth)){

            borrowers.add(borrower);
            debtAmounts.add(help.debtAmount(borrower, wealth));
        }
    }

    private boolean isInWorld(IAgent agent, IWorld world){

        return world.getHabitants().getAgents().contains(agent);
    }

    private boolean areTheyAlive(IAgent lender, IAgent borrower, IWorld world){

        return isInWorld(lender, world) && isInWorld(borrower, world);
    }
}