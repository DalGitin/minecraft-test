package com.example.minecrafttest.network;

import com.example.minecrafttest.MinecraftTestMod;
import com.example.minecrafttest.proto.MessageProtos;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record MessagePayload(MessageProtos.Message message) implements CustomPayload {
    public static final Id<MessagePayload> ID = CustomPayload.id(MinecraftTestMod.MOD_ID + ":message");
    
    public static final PacketCodec<RegistryByteBuf, MessagePayload> PACKET_CODEC = PacketCodec.of(
        (payload, buf) -> {
            byte[] data = payload.message().toByteArray();
            buf.writeVarInt(data.length);
            buf.writeBytes(data);
        },
        buf -> {
            int length = buf.readVarInt();
            byte[] data = new byte[length];
            buf.readBytes(data);
            try {
                MessageProtos.Message message = MessageProtos.Message.parseFrom(data);
                return new MessagePayload(message);
            } catch (Exception e) {
                throw new RuntimeException("Failed to parse message", e);
            }
        }
    );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
