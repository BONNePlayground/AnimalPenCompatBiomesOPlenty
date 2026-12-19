//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.data;


import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

import lv.id.bonne.animalpen.compat.biomesoplenty.AnimalPenCompatBiomesOPlenty;
import lv.id.bonne.animalpen.compat.biomesoplenty.registry.VariantRegistry;
import lv.id.bonne.animalpen.registries.AnimalPenTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;


public class ModItemTagProvider extends ItemTagsProvider
{
    public ModItemTagProvider(PackOutput output,
        CompletableFuture<HolderLookup.Provider> lookup,
        TagsProvider<Block> blockTags,
        @Nullable ExistingFileHelper existingFileHelper)
    {
        super(output, lookup, blockTags.contentsGetter(), AnimalPenCompatBiomesOPlenty.MOD_ID, existingFileHelper);
    }


    @Override
    protected void addTags(HolderLookup.Provider provider)
    {
        var tag = this.tag(AnimalPenTags.ANIMAL_PEN_ITEMS);

        for (VariantRegistry variant : VariantRegistry.values())
        {
            tag.add(variant.getPen().asItem());
        }
    }
}
