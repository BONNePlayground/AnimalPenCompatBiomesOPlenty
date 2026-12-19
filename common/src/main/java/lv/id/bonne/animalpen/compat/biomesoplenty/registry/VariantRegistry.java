//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.registry;


import java.util.Locale;
import java.util.Optional;

import lv.id.bonne.animalpen.compat.biomesoplenty.AnimalPenCompatBiomesOPlenty;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;


/**
 * Every Biomes O' Plenty wood with a fence on 26.1. Biomes O' Plenty 26.1.2 has the same 14 woods on Fabric and
 * NeoForge, so all are {@link Loader#BOTH}; {@link #getLoader()} stays for versions where the loaders differ. Map
 * colors are the ones Biomes O' Plenty gives its planks. Blocks are looked up by id, so this class works without
 * Biomes O' Plenty classes.
 * <p>
 * The datagen writes the files of each wood into the generated folder of its loader, so keep the loader of each
 * wood in step with the woods registered in the Fabric and NeoForge addon classes.
 */
public enum VariantRegistry
{
    ORIGIN_OAK(Loader.BOTH, MapColor.WOOD),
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
     * Returns the block id path that Animal Pen gives this pen: {@code animal_pen_biomesoplenty_<wood>}.
     * <p>
     * Animal Pen builds it from the wood type name and drops only a {@code namespace:} prefix. Since 26.1 Biomes
     * O' Plenty names its wood types {@code biomesoplenty_<wood>} (no colon), so the prefix stays in the id.
     */
    public String getName()
    {
        return "animal_pen_" + AnimalPenCompatBiomesOPlenty.BIOMES_O_PLENTY + "_" + this.getWoodName();
    }


    /**
     * Returns the id of the animal pen block that Animal Pen registers in this mod's namespace.
     */
    public Identifier getPenId()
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


    public Identifier getPlanksId()
    {
        return Identifier.fromNamespaceAndPath(AnimalPenCompatBiomesOPlenty.BIOMES_O_PLENTY,
            this.getWoodName() + "_planks");
    }


    public Identifier getFenceId()
    {
        return Identifier.fromNamespaceAndPath(AnimalPenCompatBiomesOPlenty.BIOMES_O_PLENTY,
            this.getWoodName() + "_fence");
    }


    /**
     * Returns the Biomes O' Plenty planks block.
     */
    public Block getPlanks()
    {
        return BuiltInRegistries.BLOCK.getValue(this.getPlanksId());
    }


    public Identifier getPlanksTexture()
    {
        return Identifier.fromNamespaceAndPath(AnimalPenCompatBiomesOPlenty.BIOMES_O_PLENTY,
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
