//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.neoforge;


import java.util.EnumMap;
import java.util.Map;

import biomesoplenty.api.block.BOPWoodTypes;
import lv.id.bonne.animalpen.api.AnimalPenPlugin;
import lv.id.bonne.animalpen.compat.biomesoplenty.BiomesOPlentyAnimalPenAddon;
import lv.id.bonne.animalpen.compat.biomesoplenty.registry.VariantRegistry;
import net.minecraft.world.level.block.state.properties.WoodType;


/**
 * NeoForge Animal Pen addon. Animal Pen finds it by the {@link AnimalPenPlugin} annotation.
 * Biomes O' Plenty for 1.21.9 and 1.21.10 on NeoForge has the same 14 woods with fences as for Fabric.
 */
@AnimalPenPlugin
public class NeoForgeBiomesOPlentyAddon extends BiomesOPlentyAnimalPenAddon
{
    @Override
    protected Map<VariantRegistry, WoodType> getWoodTypes()
    {
        Map<VariantRegistry, WoodType> woodTypes = new EnumMap<>(VariantRegistry.class);

        woodTypes.put(VariantRegistry.ORIGIN_OAK, BOPWoodTypes.ORIGIN_OAK);
        woodTypes.put(VariantRegistry.FIR, BOPWoodTypes.FIR);
        woodTypes.put(VariantRegistry.PINE, BOPWoodTypes.PINE);
        woodTypes.put(VariantRegistry.MAPLE, BOPWoodTypes.MAPLE);
        woodTypes.put(VariantRegistry.REDWOOD, BOPWoodTypes.REDWOOD);
        woodTypes.put(VariantRegistry.MAHOGANY, BOPWoodTypes.MAHOGANY);
        woodTypes.put(VariantRegistry.JACARANDA, BOPWoodTypes.JACARANDA);
        woodTypes.put(VariantRegistry.PALM, BOPWoodTypes.PALM);
        woodTypes.put(VariantRegistry.WILLOW, BOPWoodTypes.WILLOW);
        woodTypes.put(VariantRegistry.DEAD, BOPWoodTypes.DEAD);
        woodTypes.put(VariantRegistry.MAGIC, BOPWoodTypes.MAGIC);
        woodTypes.put(VariantRegistry.UMBRAN, BOPWoodTypes.UMBRAN);
        woodTypes.put(VariantRegistry.HELLBARK, BOPWoodTypes.HELLBARK);
        woodTypes.put(VariantRegistry.EMPYREAL, BOPWoodTypes.EMPYREAL);

        return woodTypes;
    }
}
