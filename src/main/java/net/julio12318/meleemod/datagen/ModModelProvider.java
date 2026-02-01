package net.julio12318.meleemod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.julio12318.meleemod.block.ModBlocks;
import net.julio12318.meleemod.item.ModItems;
import net.minecraft.block.Blocks;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FLAVORED_ICE);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.MEAT_WEAPON, Models.HANDHELD);
        //itemModelGenerator.register(ModItems.PLANTAIN_PARASOL, Models.HANDHELD);
        //itemModelGenerator.register(ModItems.SYRINGE, Models.HANDHELD_ROD);
        //itemModelGenerator.register(ModItems.POPSICLE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.RUSTY_PIPE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.MAGIC_WAND, Models.HANDHELD);
        //itemModelGenerator.register(ModItems.SCISSOR_BLADE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.PIXEL_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.SILLY_HAMMER, Models.HANDHELD);
        itemModelGenerator.register(ModItems.BURNING_DEATH_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.ROMAN_CANDLE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.KARAMBIT, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DUMMY, Models.HANDHELD);
        itemModelGenerator.register(ModItems.PURPLE_PEARL, Models.GENERATED);

    }
}