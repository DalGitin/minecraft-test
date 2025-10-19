package com.example.minecrafttest.network;

import com.example.minecrafttest.MinecraftTestMod;
import com.example.minecrafttest.database.DatabaseManager;
import com.example.minecrafttest.database.MessageEntity;
import com.example.minecrafttest.proto.MessageProtos;
import net.minecraft.server.network.ServerPlayerEntity;

import java.util.UUID;

public class MessageHandler {
    public static void handleMessage(UUID playerUuid, MessageProtos.Message message) {
        try {
            DatabaseManager dbManager = MinecraftTestMod.getDatabaseManager();
            if (dbManager != null) {
                // Create message entity
                MessageEntity messageEntity = new MessageEntity(playerUuid, message.getText());
                
                // Save to database
                dbManager.getMessageRepository().save(messageEntity);
                
                MinecraftTestMod.LOGGER.info("Message saved to database: Player={}, Text={}", 
                    playerUuid, message.getText());
            } else {
                MinecraftTestMod.LOGGER.warn("Database manager not available, message not saved");
            }
        } catch (Exception e) {
            MinecraftTestMod.LOGGER.error("Failed to save message to database", e);
        }
    }
}
