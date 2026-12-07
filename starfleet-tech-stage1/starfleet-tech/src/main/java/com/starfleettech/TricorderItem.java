package com.starfleettech;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;

/** Right-click a block or a creature to scan it. */
public class TricorderItem extends Item {
    public TricorderItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();
        if (level.isClientSide || player == null) {
            return InteractionResult.SUCCESS;
        }

        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);
        String id = String.valueOf(ForgeRegistries.BLOCKS.getKey(state.getBlock()));
        String biome = level.getBiome(pos).unwrapKey()
                .map(key -> key.location().toString()).orElse("unknown");

        player.sendSystemMessage(Component.literal("[Tricorder] ").withStyle(ChatFormatting.GREEN)
                .append(state.getBlock().getName().copy().withStyle(ChatFormatting.WHITE))
                .append(Component.literal("  (" + id + ")").withStyle(ChatFormatting.GRAY)));
        player.sendSystemMessage(Component.literal("  Hardness: " + state.getDestroySpeed(level, pos)
                + "   Altitude: Y " + pos.getY()
                + "   Biome: " + biome
                + "   Dimension: " + level.dimension().location())
                .withStyle(ChatFormatting.DARK_GREEN));
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target,
                                                  InteractionHand hand) {
        if (!player.level().isClientSide) {
            player.sendSystemMessage(Component.literal("[Tricorder] ").withStyle(ChatFormatting.GREEN)
                    .append(target.getType().getDescription().copy().withStyle(ChatFormatting.WHITE))
                    .append(Component.literal("   Health: " + Math.round(target.getHealth())
                            + " / " + Math.round(target.getMaxHealth()))
                            .withStyle(ChatFormatting.DARK_GREEN)));
        }
        return InteractionResult.SUCCESS;
    }
}
