package com.nicobuild.minecraftaifriends;

import net.minecraft.world.item.ForgeSpawnEggItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ItemRegistry {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MinecraftAIFriendsMod.MODID);

    public static final RegistryObject<Item> AI_FRIEND_SPAWN_EGG = ITEMS.register("ai_friend_spawn_egg",
            () -> new ForgeSpawnEggItem(EntityTypeRegistry.AI_FRIEND, 0xAAAAFF, 0x5533AA, new Item.Properties().tab(CreativeModeTab.TAB_MISC)));
}
