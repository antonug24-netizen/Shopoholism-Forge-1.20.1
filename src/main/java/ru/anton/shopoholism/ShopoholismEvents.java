package ru.anton.shopoholism;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Shopoholism.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ShopoholismEvents {
    private static final String STARTER_GIFT_KEY = "shopoholism_starter_gift";

    private ShopoholismEvents() {}

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        if (player.getPersistentData().getBoolean(STARTER_GIFT_KEY)) {
            return;
        }

        giveOrDrop(player, new ItemStack(Shopoholism.PHONE.get()));
        giveOrDrop(player, new ItemStack(Shopoholism.COIN.get(), 64));
        player.getPersistentData().putBoolean(STARTER_GIFT_KEY, true);
    }

    private static void giveOrDrop(ServerPlayer player, ItemStack stack) {
        if (!player.getInventory().add(stack)) {
            player.drop(stack, false);
        }
    }
}
