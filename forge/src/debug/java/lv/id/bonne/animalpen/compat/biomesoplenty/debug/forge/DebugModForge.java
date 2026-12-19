//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.biomesoplenty.debug.forge;


import lv.id.bonne.animalpen.compat.biomesoplenty.debug.DebugCommands;
import net.minecraftforge.fml.common.Mod;


/**
 * Forge entry point of the dev-only debug mod.
 */
@Mod(DebugModForge.MOD_ID)
public final class DebugModForge
{
    public DebugModForge()
    {
        DebugCommands.init();
    }


    public static final String MOD_ID = "animal_pens_biomes_o_plenty_compat_debug";
}
