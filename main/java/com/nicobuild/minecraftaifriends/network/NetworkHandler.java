package com.nicobuild.minecraftaifriends.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public class NetworkHandler {
    private static final String PROTOCOL = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.ChannelBuilder
            .named(new ResourceLocation("minecraftaifriends", "main"))
            .networkProtocolVersion(() -> PROTOCOL)
            .clientAcceptedVersions(PROTOCOL::equals)
            .serverAcceptedVersions(PROTOCOL::equals)
            .simpleChannel();

    private static int id = 0;

    static {
        registerMessages();
    }

    private static void registerMessages() {
        CHANNEL.registerMessage(id++,
                ChatMessagePacket.class,
                ChatMessagePacket::encode,
                ChatMessagePacket::decode,
                ChatMessagePacket::handle);
    }

    public static void sendEntityChat(Entity entity, String message) {
        if (entity == null) return;
        ChatMessagePacket pkt = new ChatMessagePacket(entity.getUUID(), message);
        CHANNEL.send(PacketDistributor.TRACKING_ENTITY.with(() -> entity), pkt);
    }
}
