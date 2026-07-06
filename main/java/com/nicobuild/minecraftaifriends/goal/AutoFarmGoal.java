package com.nicobuild.minecraftaifriends.goal;

import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

public class AutoFarmGoal extends Goal {

    public AutoFarmGoal() {
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        // TODO: implement farming conditions
        return false;
    }

    @Override
    public void start() {
        // TODO: start farming task
    }

    @Override
    public void stop() {
        // TODO: cleanup
    }

    @Override
    public void tick() {
        // TODO: perform farming actions
    }
}
