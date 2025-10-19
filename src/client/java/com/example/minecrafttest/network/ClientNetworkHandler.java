package com.example.minecrafttest.network;

import com.example.minecrafttest.MinecraftTestMod;
import com.example.minecrafttest.proto.MessageProtos;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class ClientNetworkHandler {
    public static void sendMessage(String text) {
        try {
            // Create protobuf message
            MessageProtos.Message message = MessageProtos.Message.newBuilder()
                .setText(text)
                .build();
            
            // Create payload
            MessagePayload payload = new MessagePayload(message);
            
            // Send packet to server
            ClientPlayNetworking.send(payload);
            
            MinecraftTestMod.LOGGER.info("Message sent to server: {}", text);
        } catch (Exception e) {
            MinecraftTestMod.LOGGER.error("Failed to send message", e);
        }
    }
}
