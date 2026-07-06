package com.nicobuild.minecraftaifriends;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class EntityTypeRegistry {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITIES, MinecraftAIFriendsMod.MODID);

    public static final RegistryObject<EntityType<com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity>> AI_FRIEND =
            ENTITIES.register("ai_friend", () -> EntityType.Builder.of(com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 1.95f)
                    .build("ai_friend"));
}
