package net.julio12318.meleemod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.julio12318.meleemod.block.ModBlocks;
import net.julio12318.meleemod.util.ModModelPredicates;
import net.minecraft.client.render.RenderLayer;

public class MeleeniacsWeaponsModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModModelPredicates.registerModPredicates();

        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.FLAVORED_ICE, RenderLayer.getTranslucent());
    }
}
