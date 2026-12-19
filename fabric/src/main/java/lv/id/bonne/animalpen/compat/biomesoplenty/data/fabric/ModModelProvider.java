//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.data.fabric;


import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import lv.id.bonne.animalpen.AnimalPen;
import lv.id.bonne.animalpen.blocks.AnimalPenBlock;
import lv.id.bonne.animalpen.compat.biomesoplenty.AnimalPenCompatBiomesOPlenty;
import lv.id.bonne.animalpen.compat.biomesoplenty.registry.VariantRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;


/**
 * Generates block states, block models, item models and item model definitions in the Animal Pen 2.6 layout:
 * every pen model is {@code block/animal_pen/<wood>} with parent {@code animal_pen:block/animal_pen/base} and the
 * {@code plank} texture, and the block state is a multipart that adds the farmland and hay bale decoration models.
 */
public class ModModelProvider extends JsonFileProvider
{
    public ModModelProvider(FabricDataOutput output)
    {
        super(output);
    }


    @Override
    protected void generate()
    {
        for (VariantRegistry variant : VariantRegistry.values())
        {
            ResourceLocation model = AnimalPenCompatBiomesOPlenty.resourceOf(variant.getModelName());

            // Block model
            JsonObject textures = new JsonObject();
            textures.addProperty("plank", variant.getPlanksTexture().toString());

            JsonObject blockModel = new JsonObject();
            blockModel.addProperty("parent", BASE_MODEL.toString());
            blockModel.add("textures", textures);

            this.assets(variant.getLoader(), "models", model, blockModel);

            // Item model
            ResourceLocation itemModelId = AnimalPenCompatBiomesOPlenty.resourceOf(variant.getItemName());

            JsonObject itemModel = new JsonObject();
            itemModel.addProperty("parent", model.toString());

            this.assets(variant.getLoader(), "models", itemModelId, itemModel);

            // Item model definition (since 1.21.4), which points the item at its model.
            JsonObject itemModelReference = new JsonObject();
            itemModelReference.addProperty("type", "minecraft:model");
            itemModelReference.addProperty("model", itemModelId.toString());

            JsonObject itemDefinition = new JsonObject();
            itemDefinition.add("model", itemModelReference);

            this.assets(variant.getLoader(), "items", variant.getPenId(), itemDefinition);

            // Block state
            this.assets(variant.getLoader(), "blockstates", variant.getPenId(), penState(model));
        }
    }


    /**
     * Returns the multipart block state with the pen model and its decoration models for every facing direction.
     */
    private static JsonObject penState(ResourceLocation model)
    {
        JsonArray multipart = new JsonArray();

        for (Direction direction : new Direction[] { Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST })
        {
            int rotation = ((int) direction.toYRot() + 180) % 360;

            multipart.add(part(model, rotation, direction, null));
            multipart.add(part(FARM_MODEL, rotation, direction, AnimalPenBlock.Decoration.FARM));
            multipart.add(part(HAY_MODEL, rotation, direction, AnimalPenBlock.Decoration.HAYBALE));
        }

        JsonObject state = new JsonObject();
        state.add("multipart", multipart);

        return state;
    }


    private static JsonObject part(ResourceLocation model,
        int rotation,
        Direction direction,
        AnimalPenBlock.Decoration decoration)
    {
        JsonObject apply = new JsonObject();
        apply.addProperty("model", model.toString());

        if (rotation != 0)
        {
            apply.addProperty("y", rotation);
        }

        JsonObject when = new JsonObject();

        if (decoration != null)
        {
            when.addProperty(AnimalPenBlock.DECORATION.getName(), decoration.getSerializedName());
        }

        when.addProperty(AnimalPenBlock.FACING.getName(), direction.getSerializedName());

        JsonObject part = new JsonObject();
        part.add("apply", apply);
        part.add("when", when);

        return part;
    }


    private static final ResourceLocation BASE_MODEL = AnimalPen.resourceOf("block/animal_pen/base");

    private static final ResourceLocation FARM_MODEL = AnimalPen.resourceOf("block/animal_pen/decoration/farm");

    private static final ResourceLocation HAY_MODEL = AnimalPen.resourceOf("block/animal_pen/decoration/hay");
}
