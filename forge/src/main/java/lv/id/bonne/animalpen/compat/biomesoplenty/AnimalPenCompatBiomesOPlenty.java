//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty;


import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.common.Mod;


// The value here should match an entry in the META-INF/mods.toml file
// Animal pens are registered in BiomesOPlentyAnimalPenAddon, which Animal Pen finds by its @AnimalPenPlugin annotation.
@Mod(AnimalPenCompatBiomesOPlenty.MOD_ID)
public class AnimalPenCompatBiomesOPlenty
{
    public AnimalPenCompatBiomesOPlenty()
    {
    }


    /**
     * Returns a resource location in this mod's namespace.
     */
    public static ResourceLocation resourceOf(String path)
    {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }


    public final static String MOD_ID = "animal_pens_biomes_o_plenty_compat";

    /**
     * Biomes O' Plenty namespace.
     */
    public final static String BIOMES_O_PLENTY = "biomesoplenty";
}
