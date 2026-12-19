//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.data.fabric;


import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import lv.id.bonne.animalpen.compat.biomesoplenty.AnimalPenCompatBiomesOPlenty;
import lv.id.bonne.animalpen.compat.biomesoplenty.registry.VariantRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;


/**
 * Generates block loot tables: every pen drops itself if it survives the explosion, like vanilla
 * {@code dropSelf}.
 */
public class ModLootTableProvider extends JsonFileProvider
{
    public ModLootTableProvider(FabricPackOutput output)
    {
        super(output);
    }


    @Override
    protected void generate()
    {
        for (VariantRegistry variant : VariantRegistry.values())
        {
            JsonObject entry = new JsonObject();
            entry.addProperty("type", "minecraft:item");
            entry.addProperty("name", variant.getPenId().toString());

            JsonArray entries = new JsonArray();
            entries.add(entry);

            // Since 26.3 a pool has one `condition` object with a `type`, not a `conditions` list.
            JsonObject condition = new JsonObject();
            condition.addProperty("type", "minecraft:survives_explosion");

            JsonObject pool = new JsonObject();
            pool.addProperty("rolls", 1);
            pool.add("entries", entries);
            pool.add("condition", condition);

            JsonArray pools = new JsonArray();
            pools.add(pool);

            JsonObject table = new JsonObject();
            table.addProperty("type", "minecraft:block");
            table.add("pools", pools);

            this.data(variant.getLoader(),
                "loot_table",
                AnimalPenCompatBiomesOPlenty.resourceOf("blocks/" + variant.getName()),
                table);
        }
    }
}
