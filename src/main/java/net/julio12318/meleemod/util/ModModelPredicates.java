package net.julio12318.meleemod.util;

import net.julio12318.meleemod.MeleeniacsWeaponsMod;
import net.julio12318.meleemod.item.ModItems;
import net.minecraft.client.item.ModelPredicateProviderRegistry;
import net.minecraft.util.Identifier;

public class ModModelPredicates {
    public static void registerModPredicates() {
        ModelPredicateProviderRegistry.register(ModItems.PLANTAIN_PARASOL, Identifier.of(MeleeniacsWeaponsMod.MOD_ID, "open"),
                (stack, world, entity, seed) ->
                    (stack.hasNbt() && stack.getNbt().getBoolean("isCooling")) ? 1.0f : 0.0f);
    }
}
