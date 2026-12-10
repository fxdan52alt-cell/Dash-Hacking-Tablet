package com.example.dashtablet.item;

import com.example.dashtablet.client.TabletClient;
import net.neoforged.fml.loading.FMLEnvironment;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * The Dash Hacking Tablet. Right-click opens the tablet screen on the client only.
 * The server does no work here: the Stage 2 screen has no server-side actions. Later stages send
 * validated packets from the screen; this item never grants any permission by itself.
 */
public class HackingTabletItem extends Item {
    public HackingTabletItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        // Two guards: logical side AND physical dist. TabletClient (and everything it pulls in) is only ever
        // resolved on a physical client, so a dedicated server never loads net.minecraft.client classes.
        if (level.isClientSide() && FMLEnvironment.dist.isClient()) {
            TabletClient.openTablet();
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
