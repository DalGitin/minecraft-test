package com.example.minecrafttest;

import com.example.minecrafttest.client.MessageScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class MinecraftTestModClient implements ClientModInitializer {
    private static KeyBinding openMessageScreenKey;

    @Override
    public void onInitializeClient() {
        // Register key binding for opening message screen
        openMessageScreenKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.minecraft-test.open_message_screen",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_M,
                "category.minecraft-test.general"
        ));

        // Register tick event to check for key press
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (openMessageScreenKey.wasPressed()) {
                if (client.player != null) {
                    client.setScreen(new MessageScreen());
                }
            }
        });
    }
}
