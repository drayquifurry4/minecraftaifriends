package com.nicobuild.minecraftaifriends.network;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkEvent;

import java.util.UUID;
import java.util.function.Supplier;

public record ChatMessagePacket(UUID sender, String message) {

    public static void encode(ChatMessagePacket pkt, FriendlyByteBuf buf) {
        buf.writeUUID(pkt.sender);
        buf.writeUtf(pkt.message);
    }

    public static ChatMessagePacket decode(FriendlyByteBuf buf) {
        return new ChatMessagePacket(buf.readUUID(), buf.readUtf(32767));
    }

    public static void handle(ChatMessagePacket pkt, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();
        context.enqueueWork(() -> {
            if (context.getDirection().getReceptionSide().isClient()) {
                displayOnClient(pkt.message);
            }
        });
        context.setPacketHandled(true);
    }

    @OnlyIn(Dist.CLIENT)
    private static void displayOnClient(String message) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) {
            mc.player.displayClientMessage(Component.literal("[MalO] " + message), false);
        }
    }
}
