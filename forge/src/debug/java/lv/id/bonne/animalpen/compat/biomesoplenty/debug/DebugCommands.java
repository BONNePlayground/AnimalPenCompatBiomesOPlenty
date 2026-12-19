//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.debug;


import com.mojang.brigadier.CommandDispatcher;

import lv.id.bonne.animalpen.compat.biomesoplenty.registry.VariantRegistry;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.fml.common.Mod;


/**
 * Development-only commands for checking every Biomes O' Plenty animal pen.
 * It is its own mod in the {@code debug} source set, which dev runs load and the published jar never contains.
 * <p>
 * {@code /animal_pens_debug biomesoplenty pens} builds, starting next to the player, one row per wood
 * variant: the pen in all four rotations, each standing on that variant's planks, followed by the pen item
 * dropped on the same planks. After the last row, one chest holds every pen item.
 */
@Mod(DebugCommands.MOD_ID)
public final class DebugCommands
{
    public DebugCommands()
    {
        MinecraftForge.EVENT_BUS.addListener(DebugCommands::onRegisterCommands);
    }


    private static void onRegisterCommands(RegisterCommandsEvent event)
    {
        register(event.getDispatcher());
    }


    /**
     * Registers {@code /animal_pens_debug biomesoplenty}. Other addons can add their own subcommand under
     * the same {@code animal_pens_debug} root.
     */
    private static void register(CommandDispatcher<CommandSourceStack> dispatcher)
    {
        dispatcher.register(Commands.literal("animal_pens_debug").
            requires(source -> source.hasPermission(2)).
            then(Commands.literal("biomesoplenty").
                then(Commands.literal("pens").
                    executes(context -> placePens(context.getSource())))));
    }


    private static int placePens(CommandSourceStack source)
    {
        ServerLevel level = source.getLevel();
        BlockPos origin = BlockPos.containing(source.getPosition()).offset(2, 0, 2);

        int row = 0;

        for (VariantRegistry variant : VariantRegistry.values())
        {
            BlockPos rowStart = origin.offset(0, 0, row * SPACING);
            int column = 0;

            for (Direction facing : ROTATIONS)
            {
                BlockPos base = rowStart.offset(column * SPACING, 0, 0);
                Block pen = variant.getPen();

                placeOnPlanks(level, base, variant,
                    pen.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, facing));
                column++;
            }

            // The pen item lies on the variant's planks at the end of the row.
            BlockPos itemBase = rowStart.offset(column * SPACING, 0, 0);
            placeOnPlanks(level, itemBase, variant, Blocks.AIR.defaultBlockState());

            ItemEntity item = new ItemEntity(level,
                itemBase.getX() + 0.5, itemBase.getY() + 1, itemBase.getZ() + 0.5,
                new ItemStack(variant.getPen().asItem()));
            item.setDeltaMovement(Vec3.ZERO);
            level.addFreshEntity(item);

            row++;
        }

        // One chest after the last row with every pen item.
        BlockPos chestPos = origin.offset(0, 0, row * SPACING);
        level.setBlock(chestPos, Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, Direction.SOUTH),
            Block.UPDATE_ALL);
        level.setBlock(chestPos.above(), Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);

        if (level.getBlockEntity(chestPos) instanceof ChestBlockEntity chest)
        {
            int slot = 0;

            for (VariantRegistry variant : VariantRegistry.values())
            {
                chest.setItem(slot++, new ItemStack(variant.getPen().asItem()));
            }
        }

        int count = row;
        source.sendSuccess(() -> Component.literal("Placed " + count + " animal pen variants in 4 rotations."), true);

        return count;
    }


    /**
     * Puts the variant's planks at {@code base} and {@code state} on top of them, clearing the block above
     * so pens are not obstructed.
     */
    private static void placeOnPlanks(ServerLevel level, BlockPos base, VariantRegistry variant,
        BlockState state)
    {
        level.setBlock(base, variant.getPlanks().defaultBlockState(), Block.UPDATE_ALL);
        level.setBlock(base.above(), state, Block.UPDATE_ALL);
        level.setBlock(base.above(2), Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
    }


    public static final String MOD_ID = "animal_pens_biomes_o_plenty_compat_debug";

    private static final Direction[] ROTATIONS =
        { Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST };

    /** Blocks between the starts of two neighbouring pens in a row and between two rows. */
    private static final int SPACING = 2;
}
