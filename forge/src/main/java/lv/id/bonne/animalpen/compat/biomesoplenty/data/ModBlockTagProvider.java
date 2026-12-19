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
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;


public class ModBlockTagProvider extends BlockTagsProvider
{
    public ModBlockTagProvider(PackOutput output,
        CompletableFuture<HolderLookup.Provider> lookup,
        @Nullable ExistingFileHelper existingFileHelper)
    {
        super(output, lookup, AnimalPenCompatBiomesOPlenty.MOD_ID, existingFileHelper);
    }


    @Override
    protected void addTags(HolderLookup.Provider provider)
    {
        var tag = this.tag(AnimalPenTags.ANIMAL_PEN_BLOCKS);

        for (VariantRegistry variant : VariantRegistry.values())
        {
            tag.add(variant.getPen());
        }
    }
}
