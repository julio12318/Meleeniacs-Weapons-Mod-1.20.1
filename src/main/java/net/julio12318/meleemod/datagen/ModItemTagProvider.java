package net.julio12318.meleemod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.julio12318.meleemod.item.ModItems;
import net.julio12318.meleemod.util.ModTags;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(ModTags.Items.MELEE_WEAPONS)
                .add(ModItems.MEAT_WEAPON)
                .add(ModItems.PLANTAIN_PARASOL)
                .add(ModItems.SYRINGE)
                .add(ModItems.POPSICLE)
                .add(ModItems.RUSTY_PIPE)
                .add(ModItems.MAGIC_WAND)
                .add(ModItems.SCISSOR_BLADE)
                .add(ModItems.PIXEL_SWORD)
                .add(ModItems.SILLY_HAMMER)
                .add(ModItems.BURNING_DEATH_SWORD)
                .add(ModItems.ROMAN_CANDLE)
                .add(ModItems.KARAMBIT)
                .add(ModItems.DUMMY);

    }
}