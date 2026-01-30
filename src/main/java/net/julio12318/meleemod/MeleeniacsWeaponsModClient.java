package net.julio12318.meleemod;

import net.fabricmc.api.ClientModInitializer;
import net.julio12318.meleemod.item.ModItems;
import net.julio12318.meleemod.util.ModModelPredicates;
import net.minecraft.client.item.ModelPredicateProviderRegistry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;

public class MeleeniacsWeaponsModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MeleeniacsWeaponsMod.LOGGER.info("Hey yo your client is being launched");
        ModModelPredicates.registerModPredicates();
    }
}
