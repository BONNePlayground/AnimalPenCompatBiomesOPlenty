//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.data;


import lv.id.bonne.animalpen.compat.biomesoplenty.AnimalPenCompatBiomesOPlenty;
import net.minecraft.data.DataGenerator;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;


@Mod.EventBusSubscriber(modid = AnimalPenCompatBiomesOPlenty.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGenerators
{
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event)
    {
        DataGenerator generator = event.getGenerator();
        ExistingFileHelper helper = event.getExistingFileHelper();

        boolean server = event.includeServer();
        boolean client = event.includeClient();

        generator.addProvider(server, new ModRecipeProvider(generator));
        generator.addProvider(server, new ModLootTableProvider(generator));

        ModBlockTagProvider blockTagProvider = new ModBlockTagProvider(generator, helper);
        generator.addProvider(server, blockTagProvider);
        generator.addProvider(server, new ModItemTagProvider(generator, blockTagProvider, helper));

        generator.addProvider(client, new ModBlockStateProvider(generator, helper));
        generator.addProvider(client, new ModItemModelProvider(generator, helper));
        generator.addProvider(client, new ModLanguageProvider(generator));
    }
}
