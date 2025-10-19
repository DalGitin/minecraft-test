package com.example.minecrafttest;

import com.example.minecrafttest.database.DatabaseManager;
import com.example.minecrafttest.network.NetworkHandler;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MinecraftTestMod implements ModInitializer {
    public static final String MOD_ID = "minecraft-test";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static DatabaseManager databaseManager;

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Minecraft Test Mod");

        // Initialize network packets
        NetworkHandler.registerPackets();

        // Initialize database on server start
        ServerLifecycleEvents.SERVER_STARTING.register(server -> {
            try {
                databaseManager = new DatabaseManager();
                databaseManager.initialize();
                LOGGER.info("Database initialized successfully");
            } catch (Exception e) {
                LOGGER.error("Failed to initialize database", e);
            }
        });

        // Cleanup database on server stop
        ServerLifecycleEvents.SERVER_STOPPING.register(server -> {
            if (databaseManager != null) {
                databaseManager.close();
                LOGGER.info("Database connection closed");
            }
        });

        LOGGER.info("Minecraft Test Mod initialized successfully");
    }

    public static DatabaseManager getDatabaseManager() {
        return databaseManager;
    }
}
