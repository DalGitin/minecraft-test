package com.example.minecrafttest.network;

import com.example.minecrafttest.MinecraftTestMod;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.util.Identifier;

public class NetworkHandler {
    public static final Identifier MESSAGE_PACKET_ID = Identifier.of(MinecraftTestMod.MOD_ID, "message");

    public static void registerPackets() {
        // Register the packet type
        PayloadTypeRegistry.playC2S().register(MessagePayload.ID, MessagePayload.PACKET_CODEC);
        
        // Register server-side packet handler
        ServerPlayNetworking.registerGlobalReceiver(MessagePayload.ID, (payload, context) -> {
            try {
                // Handle the message on the server
                context.server().execute(() -> {
                    MessageHandler.handleMessage(context.player().getUuid(), payload.message());
                });
            } catch (Exception e) {
                MinecraftTestMod.LOGGER.error("Failed to handle message packet", e);
            }
        });
    }
}
