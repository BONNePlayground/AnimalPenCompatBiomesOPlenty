//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.debug.fabric;


import lv.id.bonne.animalpen.compat.biomesoplenty.debug.DebugCommands;
import net.fabricmc.api.ModInitializer;


/**
 * Fabric entry point of the dev-only debug mod.
 */
public final class DebugModFabric implements ModInitializer
{
    @Override
    public void onInitialize()
    {
        DebugCommands.init();
    }
}
