//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.data;


import lv.id.bonne.animalpen.compat.biomesoplenty.AnimalPenCompatBiomesOPlenty;
import lv.id.bonne.animalpen.compat.biomesoplenty.registry.VariantRegistry;
import net.minecraft.data.DataGenerator;
import net.minecraftforge.common.data.LanguageProvider;


/**
 * Pens are named like Animal Pen's own pens on this version: just "Animal Pen".
 */
public class ModLanguageProvider extends LanguageProvider
{
    public ModLanguageProvider(DataGenerator output)
    {
        super(output, AnimalPenCompatBiomesOPlenty.MOD_ID, "en_us");
    }


    @Override
    protected void addTranslations()
    {
        for (VariantRegistry variant : VariantRegistry.values())
        {
            this.add("block." + AnimalPenCompatBiomesOPlenty.MOD_ID + "." + variant.getName(), "Animal Pen");
        }
    }
}
