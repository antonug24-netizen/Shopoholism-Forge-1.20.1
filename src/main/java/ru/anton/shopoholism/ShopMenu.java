package ru.anton.shopoholism;

import net.minecraft.world.inventory.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.ItemStack;

public class ShopMenu extends AbstractContainerMenu {
    private final Inventory inventory;

    public ShopMenu(int id, Inventory inv) {
        super(MenuType.GENERIC_9x3, id);
        this.inventory = inv;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }
}
