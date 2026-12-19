//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.registry;


import biomesoplenty.api.block.BOPWoodTypes;
import lv.id.bonne.animalpen.compat.biomesoplenty.AnimalPenCompatBiomesOPlenty;
import lv.id.bonne.animalpen.registries.AnimalPenBlockRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraftforge.registries.ForgeRegistries;


/**
 * Every Biomes O' Plenty wood that has a fence. Map colors are the ones Biomes O' Plenty gives its planks.
 * Planks and fences are looked up by id, so this class only touches Biomes O' Plenty's wood types.
 */
public enum VariantRegistry
{
    FIR(BOPWoodTypes.FIR, MaterialColor.TERRACOTTA_WHITE),
    REDWOOD(BOPWoodTypes.REDWOOD, MaterialColor.TERRACOTTA_ORANGE),
    CHERRY(BOPWoodTypes.CHERRY, MaterialColor.COLOR_RED),
    MAHOGANY(BOPWoodTypes.MAHOGANY, MaterialColor.TERRACOTTA_PINK),
    JACARANDA(BOPWoodTypes.JACARANDA, MaterialColor.TERRACOTTA_WHITE),
    PALM(BOPWoodTypes.PALM, MaterialColor.TERRACOTTA_YELLOW),
    WILLOW(BOPWoodTypes.WILLOW, MaterialColor.TERRACOTTA_LIGHT_GREEN),
    DEAD(BOPWoodTypes.DEAD, MaterialColor.STONE),
    MAGIC(BOPWoodTypes.MAGIC, MaterialColor.COLOR_BLUE),
    UMBRAN(BOPWoodTypes.UMBRAN, MaterialColor.TERRACOTTA_BLUE),
    HELLBARK(BOPWoodTypes.HELLBARK, MaterialColor.TERRACOTTA_GRAY);


    VariantRegistry(WoodType woodType, MaterialColor woodColor)
    {
        this.woodType = woodType;
        this.woodColor = woodColor;
    }


    /**
     * Returns the block id path that Animal Pen gives this pen: `animal_pen_<wood>`, without the wood
     * type namespace (`biomesoplenty:fir` gives `animal_pen_fir`).
     */
    public String getName()
    {
        return "animal_pen_" + this.getWoodName();
    }


    /**
     * Returns the wood type name without its namespace (`biomesoplenty:fir` gives `fir`).
     */
    public String getWoodName()
    {
        String woodName = this.woodType.name().toLowerCase();

        return woodName.substring(woodName.indexOf(':') + 1);
    }


    /**
     * Returns the animal pen block that Animal Pen registered for this wood type.
     */
    public Block getPen()
    {
        return AnimalPenBlockRegistry.ANIMAL_PENS.get(this.woodType).get();
    }


    public ResourceLocation getPenId()
    {
        return AnimalPenCompatBiomesOPlenty.resourceOf(this.getName());
    }


    public ResourceLocation getPlanksId()
    {
        return ResourceLocation.fromNamespaceAndPath(AnimalPenCompatBiomesOPlenty.BIOMES_O_PLENTY, this.getWoodName() + "_planks");
    }


    public ResourceLocation getFenceId()
    {
        return ResourceLocation.fromNamespaceAndPath(AnimalPenCompatBiomesOPlenty.BIOMES_O_PLENTY, this.getWoodName() + "_fence");
    }


    public ResourceLocation getPlanksTexture()
    {
        return ResourceLocation.fromNamespaceAndPath(AnimalPenCompatBiomesOPlenty.BIOMES_O_PLENTY,
            "block/" + this.getWoodName() + "_planks");
    }


    /**
     * Returns the block model path, matching Animal Pen 2.6 layout: `block/animal_pen/<wood>`.
     */
    public String getModelName()
    {
        return "block/animal_pen/" + this.getWoodName();
    }


    public String getItemName()
    {
        return "item/" + this.getName();
    }


    public WoodType getWoodType()
    {
        return this.woodType;
    }


    public Material getMaterial()
    {
        return Material.WOOD;
    }


    public MaterialColor getColor()
    {
        return this.woodColor;
    }


    public SoundType getSound()
    {
        return SoundType.WOOD;
    }


    public Block getPlanks()
    {
        return ForgeRegistries.BLOCKS.getValue(this.getPlanksId());
    }


    public Item getFence()
    {
        return ForgeRegistries.ITEMS.getValue(this.getFenceId());
    }


    private final WoodType woodType;

    private final MaterialColor woodColor;
}
