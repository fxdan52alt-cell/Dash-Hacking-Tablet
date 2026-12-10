package com.example.dashtablet.registry;

import com.example.dashtablet.DashTabletMod;
import com.example.dashtablet.item.HackingTabletItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Item registry (NeoForge 1.21.1 {@link DeferredRegister.Items}). */
public final class ModItems {
    private ModItems() {}

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(DashTabletMod.MOD_ID);

    public static final DeferredItem<HackingTabletItem> HACKING_TABLET =
        ITEMS.registerItem("hacking_tablet", HackingTabletItem::new, new Item.Properties().stacksTo(1));
}
