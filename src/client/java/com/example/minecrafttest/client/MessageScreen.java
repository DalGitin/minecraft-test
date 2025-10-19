package com.example.minecrafttest.client;

import com.example.minecrafttest.network.ClientNetworkHandler;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public class MessageScreen extends Screen {
    private TextFieldWidget messageField;
    private ButtonWidget sendButton;
    private ButtonWidget closeButton;

    public MessageScreen() {
        super(Text.translatable("screen.minecraft-test.message.title"));
    }

    @Override
    protected void init() {
        super.init();
        
        // Calculate center positions
        int centerX = this.width / 2;
        int centerY = this.height / 2;
        
        // Create message input field
        this.messageField = new TextFieldWidget(
            this.textRenderer,
            centerX - 100, centerY - 20, 200, 20,
            Text.translatable("text.minecraft-test.message_input")
        );
        this.messageField.setMaxLength(256);
        this.messageField.setPlaceholder(Text.translatable("text.minecraft-test.message_placeholder"));
        this.addSelectableChild(this.messageField);
        this.setInitialFocus(this.messageField);
        
        // Create send button
        this.sendButton = ButtonWidget.builder(
            Text.translatable("button.minecraft-test.send"),
            button -> this.sendMessage()
        ).dimensions(centerX - 50, centerY + 10, 100, 20).build();
        this.addDrawableChild(this.sendButton);
        
        // Create close button
        this.closeButton = ButtonWidget.builder(
            Text.translatable("button.minecraft-test.close"),
            button -> this.close()
        ).dimensions(centerX - 50, centerY + 40, 100, 20).build();
        this.addDrawableChild(this.closeButton);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        
        // Draw title
        context.drawCenteredTextWithShadow(
            this.textRenderer,
            this.title,
            this.width / 2,
            this.height / 2 - 60,
            0xFFFFFF
        );
        
        // Draw instruction text
        context.drawCenteredTextWithShadow(
            this.textRenderer,
            Text.translatable("text.minecraft-test.instruction"),
            this.width / 2,
            this.height / 2 - 40,
            0xAAAAAA
        );
        
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == 257 || keyCode == 335) { // Enter key
            this.sendMessage();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    private void sendMessage() {
        String message = this.messageField.getText().trim();
        if (!message.isEmpty()) {
            ClientNetworkHandler.sendMessage(message);
            this.messageField.setText("");
            this.close();
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
