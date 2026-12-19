//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.registry;


import java.util.Locale;
import java.util.Optional;

import lv.id.bonne.animalpen.compat.biomesoplenty.AnimalPenCompatBiomesOPlenty;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;


/**
 * Every Biomes O' Plenty wood with a fence on 1.21.6 and 1.21.7. Biomes O' Plenty 21.6 and 21.7 have the same 13
 * woods on Fabric and NeoForge (they have an origin oak wood type, but no origin oak blocks yet), so all are
 * {@link Loader#BOTH}; {@link #getLoader()} stays for versions where the loaders differ. Map colors are the ones
 * Biomes O' Plenty gives its planks. Blocks are looked up by id, so this class works without Biomes O' Plenty
 * classes.
 * <p>
 * The datagen writes the files of each wood into the generated folder of its loader, so keep the loader of each
 * wood in step with the woods registered in the Fabric and NeoForge addon classes.
 */
public enum VariantRegistry
{
    FIR(Loader.BOTH, MapColor.TERRACOTTA_WHITE),
    PINE(Loader.BOTH, MapColor.TERRACOTTA_LIGHT_GREEN),
    MAPLE(Loader.BOTH, MapColor.DIRT),
    REDWOOD(Loader.BOTH, MapColor.CRIMSON_NYLIUM),
    MAHOGANY(Loader.BOTH, MapColor.TERRACOTTA_MAGENTA),
    JACARANDA(Loader.BOTH, MapColor.QUARTZ),
    PALM(Loader.BOTH, MapColor.TERRACOTTA_YELLOW),
    WILLOW(Loader.BOTH, MapColor.TERRACOTTA_LIGHT_GREEN),
    DEAD(Loader.BOTH, MapColor.STONE),
    MAGIC(Loader.BOTH, MapColor.COLOR_BLUE),
    UMBRAN(Loader.BOTH, MapColor.TERRACOTTA_BLUE),
    HELLBARK(Loader.BOTH, MapColor.TERRACOTTA_GRAY),
    EMPYREAL(Loader.BOTH, MapColor.COLOR_PURPLE);


    VariantRegistry(Loader loader, MapColor woodColor)
    {
        this.loader = loader;
        this.woodColor = woodColor;
    }


    /**
     * Returns the wood name without a namespace, e.g. {@code fir}.
     */
    public String getWoodName()
    {
        return this.name().toLowerCase(Locale.ROOT);
    }


    /**
     * Returns the block id path that Animal Pen gives this pen: {@code animal_pen_<wood>}.
     */
    public String getName()
    {
        return "animal_pen_" + this.getWoodName();
    }


    /**
     * Returns the id of the animal pen block that Animal Pen registers in this mod's namespace.
     */
    public ResourceLocation getPenId()
    {
        return AnimalPenCompatBiomesOPlenty.resourceOf(this.getName());
    }


    /**
     * Returns the animal pen block, or empty if the running Biomes O' Plenty does not have this wood.
     */
    public Optional<Block> getPen()
    {
        return BuiltInRegistries.BLOCK.getOptional(this.getPenId());
    }


    public ResourceLocation getPlanksId()
    {
        return ResourceLocation.fromNamespaceAndPath(AnimalPenCompatBiomesOPlenty.BIOMES_O_PLENTY,
            this.getWoodName() + "_planks");
    }


    public ResourceLocation getFenceId()
    {
        return ResourceLocation.fromNamespaceAndPath(AnimalPenCompatBiomesOPlenty.BIOMES_O_PLENTY,
            this.getWoodName() + "_fence");
    }


    /**
     * Returns the Biomes O' Plenty planks block.
     */
    public Block getPlanks()
    {
        return BuiltInRegistries.BLOCK.getValue(this.getPlanksId());
    }


    public ResourceLocation getPlanksTexture()
    {
        return ResourceLocation.fromNamespaceAndPath(AnimalPenCompatBiomesOPlenty.BIOMES_O_PLENTY,
            "block/" + this.getWoodName() + "_planks");
    }


    /**
     * Returns the block model path, matching Animal Pen 2.6 layout: {@code block/animal_pen/<wood>}.
     */
    public String getModelName()
    {
        return "block/animal_pen/" + this.getWoodName();
    }


    public String getItemName()
    {
        return "item/" + this.getName();
    }


    public Loader getLoader()
    {
        return this.loader;
    }


    public MapColor getColor()
    {
        return this.woodColor;
    }


    /**
     * Loaders whose Biomes O' Plenty version has a wood.
     */
    public enum Loader
    {
        BOTH,
        FABRIC,
        NEOFORGE
    }


    private final Loader loader;

    private final MapColor woodColor;
}
