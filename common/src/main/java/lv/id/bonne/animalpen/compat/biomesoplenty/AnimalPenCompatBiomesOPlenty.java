//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty;


import net.minecraft.resources.ResourceLocation;


/**
 * Shared constants. Animal pens are registered by {@link BiomesOPlentyAnimalPenAddon}, which Animal Pen finds on
 * each loader: the {@code animal_pen} entrypoint on Fabric and the {@code @AnimalPenPlugin} annotation on NeoForge.
 */
public final class AnimalPenCompatBiomesOPlenty
{
    private AnimalPenCompatBiomesOPlenty()
    {
    }


    /**
     * Returns an id in this mod's namespace.
     */
    public static ResourceLocation resourceOf(String path)
    {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }


    public static final String MOD_ID = "animal_pens_biomes_o_plenty_compat";

    /**
     * Namespace of Biomes O' Plenty blocks and textures. It is the same on both loaders.
     */
    public static final String BIOMES_O_PLENTY = "biomesoplenty";
}
