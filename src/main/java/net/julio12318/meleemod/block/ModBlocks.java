package net.julio12318.meleemod.block;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.julio12318.meleemod.MeleeniacsWeaponsMod;
import net.julio12318.meleemod.item.custom.*;
import net.minecraft.block.*;
import net.minecraft.entity.EntityType;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;



public class ModBlocks {

    public static final Block FLAVORED_ICE = registerBlock("flavored_ice", new IceBlock(AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).slipperiness(0.80F).ticksRandomly().strength(0.5F).sounds(BlockSoundGroup.GLASS).nonOpaque().solidBlock(Blocks::never)));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(MeleeniacsWeaponsMod.MOD_ID, name), block);
    }
    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(Registries.ITEM, Identifier.of(MeleeniacsWeaponsMod.MOD_ID, name), new BlockItem(block, new FabricItemSettings()));
    }

    public static void registerModBlocks() {
        MeleeniacsWeaponsMod.LOGGER.info("Registering Mod Blocks for " + MeleeniacsWeaponsMod.MOD_ID);
    }
}
