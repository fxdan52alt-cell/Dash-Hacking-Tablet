package com.example.dashtablet.client;

import com.example.dashtablet.client.screen.TabletScreen;
import net.minecraft.client.Minecraft;

/** Client-only entry points. Never reference this class from code that runs on a dedicated server. */
public final class TabletClient {
    private TabletClient() {}

    public static void openTablet() {
        Minecraft.getInstance().setScreen(new TabletScreen());
    }
}
