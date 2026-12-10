package com.example.dashtablet.registry;

import com.example.dashtablet.DashTabletMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Creative tab registry. Lang key: itemGroup.dashtablet.main. */
public final class ModCreativeTabs {
    private ModCreativeTabs() {}

    public static final DeferredRegister<CreativeModeTab> TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DashTabletMod.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main",
        () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.dashtablet.main"))
            .icon(() -> new ItemStack(ModItems.HACKING_TABLET.get()))
            .displayItems((parameters, output) -> output.accept(ModItems.HACKING_TABLET.get()))
            .build());
}
