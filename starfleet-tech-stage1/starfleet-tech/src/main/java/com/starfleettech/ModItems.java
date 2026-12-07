package com.starfleettech;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, StarfleetTech.MOD_ID);

    // Placeholder items. Real behavior comes in later stages.
    public static final RegistryObject<Item> TRICORDER =
            ITEMS.register("tricorder", () -> new Item(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> PHASER =
            ITEMS.register("phaser", () -> new Item(new Item.Properties().stacksTo(1)));
}
