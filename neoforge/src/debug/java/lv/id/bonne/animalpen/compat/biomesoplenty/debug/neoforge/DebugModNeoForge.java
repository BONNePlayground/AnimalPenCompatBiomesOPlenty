//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.debug.neoforge;


import lv.id.bonne.animalpen.compat.biomesoplenty.debug.DebugCommands;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;


/**
 * NeoForge entry point of the dev-only debug mod.
 */
@Mod(DebugModNeoForge.MOD_ID)
public final class DebugModNeoForge
{
    public DebugModNeoForge()
    {
        NeoForge.EVENT_BUS.addListener((RegisterCommandsEvent event) ->
            DebugCommands.register(event.getDispatcher()));
    }


    public static final String MOD_ID = "animal_pens_biomes_o_plenty_compat_debug";
}
