package com.nicobuild.minecraftaifriends.voice;

import net.minecraft.world.entity.Entity;
import net.minecraftforge.fml.ModList;

public class VoiceChatIntegration {

    public static boolean isVoiceChatAvailable() {
        return ModList.get().isLoaded("simplevoicechat") || ModList.get().isLoaded("voicechat");
    }

    public static void trySendVoice(Entity speaker, String text) {
        if (!isVoiceChatAvailable()) {
            System.out.println("Voice chat mod not present; would send: " + text);
            return;
        }

        // Placeholder: real integration requires the voice mod API at runtime.
        // Use reflection to call into the voice chat mod when available.
        try {
            // Example pseudocode for reflection-based call (mod-specific):
            // Class<?> vcApi = Class.forName("de.maxhenkel.voicechat.VoicechatClient");
            // Method method = vcApi.getMethod("playSoundForEntity", Entity.class, String.class);
            // method.invoke(null, speaker, text);
            System.out.println("(stub) sending voice chat for entity " + speaker + ": " + text);
        } catch (Throwable t) {
            t.printStackTrace();
        }
    }
}
