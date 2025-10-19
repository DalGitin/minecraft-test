package com.example.minecrafttest.network;

import com.example.minecrafttest.MinecraftTestMod;
import com.example.minecrafttest.proto.MessageProtos;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.PacketByteBuf;

public class ClientNetworkHandler {
    public static void sendMessage(String text) {
        try {
            // Create protobuf message
            MessageProtos.Message message = MessageProtos.Message.newBuilder()
                .setText(text)
                .build();
            
            // Convert to byte array
            byte[] protobufData = message.toByteArray();
            
            // Create packet buffer
            PacketByteBuf buf = PacketByteBufs.create();
            buf.writeBytes(protobufData);
            
            // Send packet to server
            ClientPlayNetworking.send(NetworkHandler.MESSAGE_PACKET_ID, buf);
            
            MinecraftTestMod.LOGGER.info("Message sent to server: {}", text);
        } catch (Exception e) {
            MinecraftTestMod.LOGGER.error("Failed to send message", e);
        }
    }
}
