package com.sugarspace.rules;

import com.sugarspace.economy.Wealth;
import com.sugarspace.world.IWorld;

public interface ILendingRule {

    void execute(IWorld world, Wealth wealth);

}
