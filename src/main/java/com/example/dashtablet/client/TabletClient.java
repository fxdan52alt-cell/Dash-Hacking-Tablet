package com.example.dashtablet.client;

import com.example.dashtablet.client.screen.TabletScreen;
import com.example.dashtablet.client.ui.ActivityLog;
import com.example.dashtablet.config.ClientConfig;
import net.minecraft.client.Minecraft;

/** Client-only entry points. Never reference this class from code that runs on a dedicated server. */
public final class TabletClient {
    private TabletClient() {}

    /** Session-only activity log (in memory, never saved or sent anywhere). */
    public static final ActivityLog LOG = new ActivityLog(200);

    public static void openTablet() {
        if (ClientConfig.load().recordActivity()) LOG.record("log.dashtablet.tablet_opened");
        Minecraft.getInstance().setScreen(new TabletScreen());
    }
}
