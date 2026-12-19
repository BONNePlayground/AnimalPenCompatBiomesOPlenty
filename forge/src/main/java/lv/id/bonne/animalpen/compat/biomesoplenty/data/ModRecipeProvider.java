//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.data;


import java.util.function.Consumer;

import lv.id.bonne.animalpen.AnimalPen;
import lv.id.bonne.animalpen.compat.biomesoplenty.registry.VariantRegistry;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;


public class ModRecipeProvider extends RecipeProvider
{
    public ModRecipeProvider(DataGenerator packOutput)
    {
        super(packOutput);
    }


    @Override
    protected void buildCraftingRecipes(Consumer<FinishedRecipe> consumer)
    {
        for (VariantRegistry value : VariantRegistry.values())
        {
            animalPen(value.getPen(), value.getFence(), consumer);
        }
    }


    private static void animalPen(Block pen, Item fence, Consumer<FinishedRecipe> consumer)
    {
        ShapedRecipeBuilder.shaped(pen).
            group("animal_pens").
            define('F', fence).
            define('S', Items.SMOOTH_STONE_SLAB).
            pattern("   ").
            pattern("F F").
            pattern("SSS").
            unlockedBy("has_animal_cage",
                has(ForgeRegistries.ITEMS.getValue(AnimalPen.resourceOf("animal_cage")))).
            save(consumer);
    }
}
