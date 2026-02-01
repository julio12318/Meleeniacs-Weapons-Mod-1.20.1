package net.julio12318.meleemod.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.julio12318.meleemod.MeleeniacsWeaponsMod;
import net.julio12318.meleemod.block.ModBlocks;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final ItemGroup WEAPONS = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(MeleeniacsWeaponsMod.MOD_ID, "weapons"),
            FabricItemGroup.builder().icon(() -> new ItemStack(Items.DIAMOND_SWORD))
                    .displayName(Text.translatable("itemgroup.meleemod.weapons"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.PLANTAIN_PARASOL);
                        entries.add(ModItems.SILLY_HAMMER);
                        entries.add(ModItems.BURNING_DEATH_SWORD);
                        entries.add(ModItems.MEAT_WEAPON);
                        entries.add(ModItems.ROMAN_CANDLE);
                        entries.add(ModItems.KARAMBIT);
                        entries.add(ModItems.SYRINGE);
                        entries.add(ModItems.POPSICLE);
                        entries.add(ModItems.RUSTY_PIPE);
                        entries.add(ModItems.SCISSOR_BLADE);
                        entries.add(ModItems.PIXEL_SWORD);
                        entries.add(ModItems.MAGIC_WAND);
                        entries.add(ModBlocks.FLAVORED_ICE);
                        entries.add(ModItems.DUMMY);

                    })
                    .build());

    public static void registerItemGroups() {
        MeleeniacsWeaponsMod.LOGGER.info("Registering Item Groups for " + MeleeniacsWeaponsMod.MOD_ID);
    }
}