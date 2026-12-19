package ru.anton.shopoholism;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(Shopoholism.MODID)
public class Shopoholism {
    public static final String MODID = "shopoholism";

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);

    public static final RegistryObject<Item> PHONE = ITEMS.register(
            "shop_phone", () -> new PhoneItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> COIN = ITEMS.register(
            "shop_coin", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SHAWARMA = ITEMS.register(
            "shawarma", () -> new Item(new Item.Properties().food(
                    new FoodProperties.Builder().nutrition(8).saturationMod(0.8F).build())));
    public static final RegistryObject<Item> SPINNER = ITEMS.register(
            "spinner", () -> new SpinnerItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> SCOOTER = ITEMS.register(
            "mini_scooter", () -> new ScooterItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> FLY_CAP = ITEMS.register(
            "flying_cap", () -> new FlyingCapItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Block> NEON_BLOCK = BLOCKS.register(
            "neon_block", () -> new Block(BlockBehaviour.Properties.copy(Blocks.SEA_LANTERN).strength(1.0F)));
    public static final RegistryObject<Item> NEON_BLOCK_ITEM = ITEMS.register(
            "neon_block", () -> new BlockItem(NEON_BLOCK.get(), new Item.Properties()));

    public Shopoholism() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(modBus);
        BLOCKS.register(modBus);
    }
}
