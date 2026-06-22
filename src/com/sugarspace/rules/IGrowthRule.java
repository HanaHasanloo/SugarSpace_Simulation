package com.sugarspace.rules;

import com.sugarspace.world.IWorld;

public interface IGrowthRule {

    void execute(IWorld world,int side);

  void  executeMultiThread(IWorld world,int side);

}