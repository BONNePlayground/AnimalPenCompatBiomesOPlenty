//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty;


import java.util.Map;

import lv.id.bonne.animalpen.api.AnimalPenAddon;
import lv.id.bonne.animalpen.api.AnimalPenRegistrar;
import lv.id.bonne.animalpen.compat.biomesoplenty.registry.VariantRegistry;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.WoodType;


/**
 * Animal Pen addon that registers an animal pen for every Biomes O' Plenty wood type in this mod's namespace.
 * <p>
 * Each loader subclass gives the wood types its Biomes O' Plenty version has. Pens use the sound of their wood type,
 * like Animal Pen's own pens.
 */
public abstract class BiomesOPlentyAnimalPenAddon implements AnimalPenAddon
{
    @Override
    public void register(AnimalPenRegistrar registrar)
    {
        this.getWoodTypes().forEach((variant, woodType) ->
            registrar.registerPen(woodType,
                () -> BlockBehaviour.Properties.of().
                    mapColor(variant.getColor()).
                    strength(1.0F).
                    sound(woodType.soundType()).
                    noOcclusion()));
    }


    /**
     * Returns the Biomes O' Plenty wood type of every variant that this loader's Biomes O' Plenty has.
     */
    protected abstract Map<VariantRegistry, WoodType> getWoodTypes();
}
