package com.nicobuild.minecraftaifriends.goal;

import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

public class AutoBuildGoal extends Goal {

    public AutoBuildGoal() {
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        // TODO: implement building conditions
        return false;
    }

    @Override
    public void start() {
        // TODO: start building task
    }

    @Override
    public void stop() {
        // TODO: cleanup
    }

    @Override
    public void tick() {
        // TODO: perform building actions
    }
}
