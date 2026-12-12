package com.example.dashtablet;

import com.example.dashtablet.config.ClientConfig;
import com.example.dashtablet.registry.ModCreativeTabs;
import com.example.dashtablet.registry.ModItems;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

/**
 * Mod entrypoint. Common (server-safe) registration only; client code lives in the client package
 * and is reached through guarded calls. Networking arrives in Stage 4 (see IMPLEMENTATION_PLAN.md).
 */
@Mod(DashTabletMod.MOD_ID)
public class DashTabletMod {
    public static final String MOD_ID = "dashtablet";
    public static final Logger LOGGER = LogUtils.getLogger();

    public DashTabletMod(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
        // CLIENT config: never loaded on a dedicated server.
        modContainer.registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC);
        LOGGER.info("Dash Hacking Tablet bootstrapped (Stage 3: tablet interfaces)");
    }
}
