package com.nicobuild.minecraftaifriends;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraft.commands.Commands;
import org.slf4j.Logger;

@Mod(MinecraftAIFriendsMod.MODID)
public class MinecraftAIFriendsMod {
    public static final String MODID = "minecraftaifriends";
    private static final Logger LOGGER = LogUtils.getLogger();

    public MinecraftAIFriendsMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        EntityTypeRegistry.ENTITIES.register(bus);
        ItemRegistry.ITEMS.register(bus);
        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.register(EntityAttributesRegistry.class);
    }

    @SubscribeEvent
    public void setup(FMLCommonSetupEvent event) {
        LOGGER.info("MinecraftAIFriends mod setup");
    }

    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("malo")
                .then(Commands.literal("spawn").executes(ctx -> {
                    try {
                        net.minecraft.server.level.ServerPlayer player = ctx.getSource().getPlayerOrException();
                        net.minecraft.world.level.Level level = player.level;
                        net.minecraft.world.entity.Entity ent = EntityTypeRegistry.AI_FRIEND.get().create(level);
                        if (ent instanceof com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity malo) {
                            malo.moveTo(player.getX(), player.getY(), player.getZ(), player.getYRot(), player.getXRot());
                            level.addFreshEntity(malo);
                            ctx.getSource().sendSuccess(net.minecraft.network.chat.Component.literal("MalO spawned."), false);
                        } else {
                            ctx.getSource().sendFailure(net.minecraft.network.chat.Component.literal("Failed to create MalO entity."));
                        }
                    } catch (Exception e) {
                        ctx.getSource().sendFailure(net.minecraft.network.chat.Component.literal("Player required to spawn MalO."));
                    }
                    return 1;
                }))
                .then(Commands.literal("memory")
                        .then(Commands.literal("add").then(Commands.argument("text", net.minecraft.commands.arguments.StringArgumentType.greedyString())
                                .executes(ctx -> {
                                    net.minecraft.server.level.ServerPlayer player = ctx.getSource().getPlayerOrException();
                                    String text = net.minecraft.commands.arguments.StringArgumentType.getString(ctx, "text");
                                    java.util.List<com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity> list = player.level.getEntitiesOfClass(com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity.class, player.getBoundingBox().inflate(16));
                                    if (list.isEmpty()) {
                                        ctx.getSource().sendFailure(net.minecraft.network.chat.Component.literal("No MalO nearby."));
                                        return 0;
                                    }
                                    com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity malo = list.get(0);
                                    malo.addMemory(text);
                                    ctx.getSource().sendSuccess(net.minecraft.network.chat.Component.literal("Memory added."), false);
                                    return 1;
                                })))
                        .then(Commands.literal("list").executes(ctx -> {
                            net.minecraft.server.level.ServerPlayer player = ctx.getSource().getPlayerOrException();
                            java.util.List<com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity> list = player.level.getEntitiesOfClass(com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity.class, player.getBoundingBox().inflate(16));
                            if (list.isEmpty()) {
                                ctx.getSource().sendFailure(net.minecraft.network.chat.Component.literal("No MalO nearby."));
                                return 0;
                            }
                            com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity malo = list.get(0);
                            java.util.List<String> mem = malo.getMemories();
                            if (mem.isEmpty()) {
                                ctx.getSource().sendSuccess(net.minecraft.network.chat.Component.literal("No memories."), false);
                                return 1;
                            }
                            for (String m : mem) {
                                ctx.getSource().sendSuccess(net.minecraft.network.chat.Component.literal(m), false);
                            }
                            return 1;
                        }))
                        .then(Commands.literal("clear").executes(ctx -> {
                            net.minecraft.server.level.ServerPlayer player = ctx.getSource().getPlayerOrException();
                            java.util.List<com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity> list = player.level.getEntitiesOfClass(com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity.class, player.getBoundingBox().inflate(16));
                            if (list.isEmpty()) {
                                ctx.getSource().sendFailure(net.minecraft.network.chat.Component.literal("No MalO nearby."));
                                return 0;
                            }
                            com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity malo = list.get(0);
                            malo.clearMemories();
                            ctx.getSource().sendSuccess(net.minecraft.network.chat.Component.literal("Cleared MalO memories."), false);
                            return 1;
                        })))
                .then(Commands.literal("setemotion").then(Commands.argument("type", net.minecraft.commands.arguments.StringArgumentType.string())
                        .then(Commands.argument("value", net.minecraft.commands.arguments.IntegerArgumentType.integer())
                                .executes(ctx -> {
                                    String type = net.minecraft.commands.arguments.StringArgumentType.getString(ctx, "type");
                                    int val = net.minecraft.commands.arguments.IntegerArgumentType.getInteger(ctx, "value");
                                    try {
                                        net.minecraft.server.level.ServerPlayer player = ctx.getSource().getPlayerOrException();
                                        java.util.List<com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity> list = player.level.getEntitiesOfClass(com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity.class, player.getBoundingBox().inflate(16));
                                        if (list.isEmpty()) {
                                            ctx.getSource().sendFailure(net.minecraft.network.chat.Component.literal("No MalO nearby."));
                                            return 0;
                                        }
                                        com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity malo = list.get(0);
                                        malo.changeEmotion(type, val);
                                        ctx.getSource().sendSuccess(net.minecraft.network.chat.Component.literal("Set emotion " + type + " by " + val), false);
                                    } catch (Exception e) {
                                        ctx.getSource().sendFailure(net.minecraft.network.chat.Component.literal("Player required."));
                                    }
                                    return 1;
                                }))))
                .then(Commands.literal("gender").then(Commands.argument("type", net.minecraft.commands.arguments.StringArgumentType.string())
                        .executes(ctx -> {
                            String type = net.minecraft.commands.arguments.StringArgumentType.getString(ctx, "type");
                            try {
                                net.minecraft.server.level.ServerPlayer player = ctx.getSource().getPlayerOrException();
                                java.util.List<com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity> list = player.level.getEntitiesOfClass(com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity.class, player.getBoundingBox().inflate(16));
                                if (list.isEmpty()) {
                                    ctx.getSource().sendFailure(net.minecraft.network.chat.Component.literal("No MalO nearby."));
                                    return 0;
                                }
                                com.nicobuild.minecraftaifriends.entity.CustomAIFriendEntity malo = list.get(0);
                                malo.setGender(type);
                                ctx.getSource().sendSuccess(net.minecraft.network.chat.Component.literal("MalO set to genre " + malo.getGenderDescriptor()), false);
                            } catch (Exception e) {
                                ctx.getSource().sendFailure(net.minecraft.network.chat.Component.literal("Player required."));
                            }
                            return 1;
                        })));
    }
}
