package com.dsmarks.client;

import com.dsmarks.DSMarks;
import com.dsmarks.Marks;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DSMarks.MODID, value = Dist.CLIENT)
public class ClientForgeEvents {

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        while (Keys.TOGGLE.consumeClick()) {
            MarkState.enabled = !MarkState.enabled;
            mc.player.displayClientMessage(Component.translatable(
                    MarkState.enabled ? "message.dsmarks.on" : "message.dsmarks.off"), true);
        }
        while (Keys.NEXT.consumeClick()) {
            MarkState.selected = (MarkState.selected + 1) % Marks.COUNT;
            mc.player.displayClientMessage(Component.translatable(
                    "message.dsmarks.selected", MarkState.selected + 1), true);
        }
    }
}
