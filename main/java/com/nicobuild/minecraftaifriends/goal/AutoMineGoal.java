package com.nicobuild.minecraftaifriends.goal;

import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

public class AutoMineGoal extends Goal {

    public AutoMineGoal() {
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        // TODO: implement mining conditions
        return false;
    }

    @Override
    public void start() {
        // TODO: start mining task
    }

    @Override
    public void stop() {
        // TODO: cleanup
    }

    @Override
    public void tick() {
        // TODO: perform mining actions
    }
}
