package com.nicobuild.minecraftaifriends;

import com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class EntityAttributesRegistry {

    @SubscribeEvent
    public static void onEntityAttributeCreation(EntityAttributeCreationEvent event) {
        AttributeSupplier.Builder builder = AttributeSupplier.builder();
        builder = builder.add(Attributes.MAX_HEALTH, 20.0D);
        builder = builder.add(Attributes.MOVEMENT_SPEED, 0.3D);
        builder = builder.add(Attributes.ATTACK_DAMAGE, 2.0D);
        event.put(EntityTypeRegistry.AI_FRIEND.get(), builder.build());
    }
}
