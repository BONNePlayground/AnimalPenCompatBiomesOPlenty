//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.data;


import org.jetbrains.annotations.Nullable;

import java.util.Arrays;

import lv.id.bonne.animalpen.compat.biomesoplenty.AnimalPenCompatBiomesOPlenty;
import lv.id.bonne.animalpen.compat.biomesoplenty.registry.VariantRegistry;
import lv.id.bonne.animalpen.registries.AnimalPenTags;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.tags.BlockTagsProvider;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;


public class ModBlockTagProvider extends BlockTagsProvider
{
    public ModBlockTagProvider(DataGenerator arg,
        @Nullable ExistingFileHelper existingFileHelper)
    {
        super(arg, AnimalPenCompatBiomesOPlenty.MOD_ID, existingFileHelper);
    }


    @Override
    protected void addTags()
    {
        TagAppender<Block> tag = this.tag(AnimalPenTags.ANIMAL_PEN_BLOCKS);

        Arrays.stream(VariantRegistry.values()).
            map(VariantRegistry::getPen).
            forEach(tag::add);
    }
}
