//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.data;


import lv.id.bonne.animalpen.AnimalPen;
import lv.id.bonne.animalpen.compat.biomesoplenty.registry.VariantRegistry;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;


public class ModRecipeProvider extends RecipeProvider
{
    public ModRecipeProvider(PackOutput output)
    {
        super(output);
    }


    @Override
    protected void buildRecipes(RecipeOutput consumer)
    {
        for (VariantRegistry value : VariantRegistry.values())
        {
            animalPen(value.getPen(), value.getFence(), consumer);
        }
    }


    private static void animalPen(Block pen, Item fence, RecipeOutput consumer)
    {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, pen).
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
