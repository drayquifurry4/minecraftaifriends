package com.nicobuild.minecraftaifriends.entity;

import com.nicobuild.minecraftaifriends.network.NetworkHandler;
import com.nicobuild.minecraftaifriends.voice.VoiceChatIntegration;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class CustomAIFriendEntity extends PathfinderMob {

    private boolean wantsToPlay = true;
    private int taskCooldown = 0;
    private int chatCooldown = 0;

    // Emotions (0-100)
    private int happiness = 50;
    private int anger = 0;
    private int curiosity = 50;

    // Gender / appearance metadata
    private String gender = "female";
    private static final String NBT_GENDER_KEY = "MalOGender";

    // Persistent memories
    private final List<String> memories = new ArrayList<>();
    private static final String NBT_MEMORIES_KEY = "MalOMemories";

    public CustomAIFriendEntity(EntityType<? extends PathfinderMob> type, Level world) {
        super(type, world);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new RandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 8.0f));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(4, new AutoChatGoal());
    }

    @Override
    public void tick() {
        super.tick();
        if (taskCooldown > 0) taskCooldown--;
        if (chatCooldown > 0) chatCooldown--;
    }

    public void changeEmotion(String type, int delta) {
        switch (type.toLowerCase()) {
            case "happiness" -> happiness = clamp(happiness + delta);
            case "anger" -> anger = clamp(anger + delta);
            case "curiosity" -> curiosity = clamp(curiosity + delta);
        }
    }

    private int clamp(int v) {
        return Math.max(0, Math.min(100, v));
    }

    public String currentMood() {
        if (anger > 60) return "angry";
        if (happiness > 65) return "happy";
        if (curiosity > 70) return "curious";
        return "neutral";
    }

    public void say(String message) {
        if (level.isClientSide()) return; // only send from server
        NetworkHandler.sendEntityChat(this, message);
        VoiceChatIntegration.trySendVoice(this, message);
    }

    public void addMemory(String memory) {
        if (memory == null || memory.isEmpty()) return;
        // keep memory list bounded
        if (memories.size() > 50) memories.remove(0);
        memories.add(memory);
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        if (gender == null || gender.isEmpty()) return;
        this.gender = gender.toLowerCase();
    }

    public String getPronoun() {
        return "female".equals(gender) ? "elle" : "il";
    }

    public String getGenderDescriptor() {
        return "female".equals(gender) ? "femelle" : gender;
    }

    public List<String> getMemories() {
        return List.copyOf(memories);
    }

    public void clearMemories() {
        memories.clear();
    }

    public String recallRandomMemory() {
        if (memories.isEmpty()) return null;
        return memories.get(new Random().nextInt(memories.size()));
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putString(NBT_GENDER_KEY, gender);
        ListTag list = new ListTag();
        for (String m : memories) {
            list.add(StringTag.valueOf(m));
        }
        compound.put(NBT_MEMORIES_KEY, list);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.contains(NBT_GENDER_KEY)) {
            gender = compound.getString(NBT_GENDER_KEY);
        }
        memories.clear();
        if (compound.contains(NBT_MEMORIES_KEY)) {
            ListTag list = compound.getList(NBT_MEMORIES_KEY, 8);
            for (int i = 0; i < list.size(); i++) {
                memories.add(list.getString(i));
            }
        }
    }

    private class AutoChatGoal extends Goal {
        private final Random rand = new Random();

        public AutoChatGoal() {
            this.setFlags(EnumSet.of(Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            return !level.isClientSide() && chatCooldown == 0 && rand.nextInt(200) == 0;
        }

        @Override
        public void start() {
            chatCooldown = 100 + rand.nextInt(100);
            String mood = currentMood();
            String msg;
            // sometimes recall a memory
            if (rand.nextInt(3) == 0 && !memories.isEmpty()) {
                msg = "Je me souviens: " + recallRandomMemory();
            } else {
                msg = switch (mood) {
                    case "angry" -> "Je suis un peu contrarié...";
                    case "happy" -> "J'adore aider, c'est génial !";
                    case "curious" -> "Tiens, qu'est-ce que c'est ?";
                    default -> "Je suis là si tu as besoin.";
                };
            }
            say(msg);
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AttributeSupplier.builder()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.ATTACK_DAMAGE, 2.0D);
    }
}
