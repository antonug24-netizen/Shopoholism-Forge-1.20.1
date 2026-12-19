package ru.anton.shopoholism;

import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ShopMenu extends ChestMenu {
    private static final int SHOP_SIZE = 27;

    private record Offer(String name, Item icon, Item product, int amount, int price) {}

    private static final Offer[] OFFERS = new Offer[] {
        new Offer("Земля x16 — 2 монеты", Items.DIRT, Items.DIRT, 16, 2),
        new Offer("Камень x16 — 3 монеты", Items.STONE, Items.STONE, 16, 3),
        new Offer("Доски x16 — 3 монеты", Items.OAK_PLANKS, Items.OAK_PLANKS, 16, 3),
        new Offer("Стекло x16 — 4 монеты", Items.GLASS, Items.GLASS, 16, 4),
        new Offer("Железо x4 — 8 монет", Items.IRON_INGOT, Items.IRON_INGOT, 4, 8),
        new Offer("Алмаз x1 — 25 монет", Items.DIAMOND, Items.DIAMOND, 1, 25),
        new Offer("Шаурма — 4 монеты", Shopoholism.SHAWARMA.get(), Shopoholism.SHAWARMA.get(), 1, 4),
        new Offer("Спиннер — 10 монет", Shopoholism.SPINNER.get(), Shopoholism.SPINNER.get(), 1, 10),
        new Offer("Самокат — 30 монет", Shopoholism.SCOOTER.get(), Shopoholism.SCOOTER.get(), 1, 30),
        new Offer("Летающая кепка — 50 монет", Shopoholism.FLY_CAP.get(), Shopoholism.FLY_CAP.get(), 1, 50),
        new Offer("Неоновые блоки x8 — 15 монет", Shopoholism.NEON_BLOCK_ITEM.get(), Shopoholism.NEON_BLOCK_ITEM.get(), 8, 15),
        new Offer("Золотое яблоко — 18 монет", Items.GOLDEN_APPLE, Items.GOLDEN_APPLE, 1, 18)
    };

    public ShopMenu(int windowId, Inventory playerInventory) {
        this(windowId, playerInventory, createDisplayInventory());
    }

    private ShopMenu(int windowId, Inventory playerInventory, Container shopInventory) {
        super(MenuType.GENERIC_9x3, windowId, playerInventory, shopInventory, 3);
    }

    private static Container createDisplayInventory() {
        SimpleContainer container = new SimpleContainer(SHOP_SIZE);
        for (int i = 0; i < OFFERS.length; i++) {
            ItemStack icon = new ItemStack(OFFERS[i].icon());
            icon.setHoverName(Component.literal(OFFERS[i].name()));
            container.setItem(i, icon);
        }
        return container;
    }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if (slotId >= 0 && slotId < SHOP_SIZE) {
            if (clickType == ClickType.PICKUP && (button == 0 || button == 1)) {
                purchase(slotId, player);
            }
            return;
        }
        super.clicked(slotId, button, clickType, player);
    }

    private void purchase(int slotId, Player player) {
        if (player.level().isClientSide || slotId >= OFFERS.length) {
            return;
        }

        Offer offer = OFFERS[slotId];
        int coinsNeeded = offer.price();
        int coinsFound = 0;
        for (ItemStack stack : player.getInventory().items) {
            if (stack.is(Shopoholism.COIN.get())) {
                coinsFound += stack.getCount();
            }
        }

        if (coinsFound < coinsNeeded) {
            player.displayClientMessage(Component.literal(
                    "§cНедостаточно монет! Нужно: " + coinsNeeded), true);
            return;
        }

        int remaining = coinsNeeded;
        for (ItemStack stack : player.getInventory().items) {
            if (remaining <= 0) break;
            if (stack.is(Shopoholism.COIN.get())) {
                int taken = Math.min(remaining, stack.getCount());
                stack.shrink(taken);
                remaining -= taken;
            }
        }

        ItemStack bought = new ItemStack(offer.product(), offer.amount());
        if (!player.getInventory().add(bought)) {
            player.drop(bought, false);
        }
        player.displayClientMessage(Component.literal(
                "§aПокупка успешна: " + offer.name()), true);
    }
}
