//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.data;


import java.util.Arrays;
import java.util.List;
import java.util.Set;

import lv.id.bonne.animalpen.compat.biomesoplenty.registry.VariantRegistry;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;


/**
 * Every pen drops itself.
 */
public final class ModLootTableProvider
{
    private ModLootTableProvider()
    {
    }


    public static LootTableProvider create(PackOutput output)
    {
        return new LootTableProvider(output,
            Set.of(),
            List.of(new LootTableProvider.SubProviderEntry(ModBlockLootProvider::new, LootContextParamSets.BLOCK)));
    }


    public static class ModBlockLootProvider extends BlockLootSubProvider
    {
        public ModBlockLootProvider()
        {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags());
        }


        @Override
        protected void generate()
        {
            this.getKnownBlocks().forEach(this::dropSelf);
        }


        @Override
        protected Iterable<Block> getKnownBlocks()
        {
            return Arrays.stream(VariantRegistry.values()).map(VariantRegistry::getPen).toList();
        }
    }
}
