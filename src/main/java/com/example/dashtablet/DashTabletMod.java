package com.example.dashtablet;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

/**
 * Mod entrypoint. Stage 1: bootstrap only. Registries and networking are added in Phases 2 and 4
 * (see IMPLEMENTATION_PLAN.md).
 */
@Mod(DashTabletMod.MOD_ID)
public class DashTabletMod {
    public static final String MOD_ID = "dashtablet";
    public static final Logger LOGGER = LogUtils.getLogger();

    public DashTabletMod(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("Dash Hacking Tablet bootstrapped (Stage 1 scaffold)");
    }
}
