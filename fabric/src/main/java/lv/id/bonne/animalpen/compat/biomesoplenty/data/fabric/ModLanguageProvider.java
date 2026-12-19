//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.data.fabric;


import com.google.gson.JsonObject;

import lv.id.bonne.animalpen.compat.biomesoplenty.AnimalPenCompatBiomesOPlenty;
import lv.id.bonne.animalpen.compat.biomesoplenty.registry.VariantRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;


/**
 * Generates the English names of all pens into one shared file. Entries of woods the running loader does not
 * have are unused. Pens are named like Animal Pen's own pens: just "Animal Pen".
 */
public class ModLanguageProvider extends JsonFileProvider
{
    public ModLanguageProvider(FabricDataOutput output)
    {
        super(output);
    }


    @Override
    protected void generate()
    {
        JsonObject lang = new JsonObject();

        for (VariantRegistry variant : VariantRegistry.values())
        {
            lang.addProperty("block." + AnimalPenCompatBiomesOPlenty.MOD_ID + "." + variant.getName(), "Animal Pen");
        }

        // Since 1.21.2 block items use their own "item." key instead of the block's key.
        for (VariantRegistry variant : VariantRegistry.values())
        {
            lang.addProperty("item." + AnimalPenCompatBiomesOPlenty.MOD_ID + "." + variant.getName(), "Animal Pen");
        }

        this.assets(VariantRegistry.Loader.BOTH, "lang", AnimalPenCompatBiomesOPlenty.resourceOf("en_us"), lang);
    }
}
