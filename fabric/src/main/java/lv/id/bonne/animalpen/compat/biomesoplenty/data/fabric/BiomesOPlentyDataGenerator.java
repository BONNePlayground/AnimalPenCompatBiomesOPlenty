//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.data.fabric;


import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;


/**
 * Data generator for both loaders. Run it with {@code gradlew :fabric:runDatagen}; it writes into
 * {@code common/src/generated} (both loaders), {@code fabric/src/generated} and {@code forge/src/generated}
 * (woods that only that loader's Biomes O' Plenty has).
 * <p>
 * The providers write JSON from block ids instead of using block objects, so woods that the running loader's
 * Biomes O' Plenty does not have still get their files.
 */
public class BiomesOPlentyDataGenerator implements DataGeneratorEntrypoint
{
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator)
    {
        FabricDataGenerator.Pack pack = generator.createPack();

        // Client
        pack.addProvider(ModModelProvider::new);
        pack.addProvider(ModLanguageProvider::new);

        // Server
        pack.addProvider(ModLootTableProvider::new);
        pack.addProvider(ModRecipeProvider::new);
        pack.addProvider(ModTagProvider::new);
    }
}
