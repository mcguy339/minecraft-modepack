package com.starfleettech;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, StarfleetTech.MOD_ID);

    // Placeholder blocks. Ship logic (helm, engines, warp) comes in later stages.
    public static final RegistryObject<Block> HELM_CONSOLE = registerBlock("helm_console",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(3.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final RegistryObject<Block> IMPULSE_ENGINE = registerBlock("impulse_engine",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(3.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)
                    .lightLevel(state -> 8)));

    public static final RegistryObject<Block> WARP_CORE = registerBlock("warp_core",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)
                    .lightLevel(state -> 12)));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> registered = BLOCKS.register(name, block);
        ModItems.ITEMS.register(name, () -> new BlockItem(registered.get(), new Item.Properties()));
        return registered;
    }
}
