package com.example.dashtablet.client;

import com.example.dashtablet.DashTabletMod;
import com.example.dashtablet.asset.ModTextures;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;

/** Mod-bus client events. Registered only on the physical client. */
@EventBusSubscriber(modid = DashTabletMod.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientModEvents {
    private ClientModEvents() {}

    /** Clears the texture-presence cache whenever resources reload (F3+T, resource pack change). */
    @SubscribeEvent
    public static void onRegisterReloadListeners(RegisterClientReloadListenersEvent event) {
        event.registerReloadListener((ResourceManagerReloadListener) manager -> ModTextures.clearCache());
    }
}
