package com.sugarspace.rules;

import com.sugarspace.world.IWorld;

public interface IMigrationRule {

    void execute(IWorld world);
}