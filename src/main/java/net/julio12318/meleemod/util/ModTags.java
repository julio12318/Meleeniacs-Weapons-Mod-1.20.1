package net.julio12318.meleemod.util;

import net.julio12318.meleemod.MeleeniacsWeaponsMod;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModTags {

    public static class Items {
        public static final TagKey<Item> MELEE_WEAPONS = createTag("melee_weapons");
        private static TagKey<Item> createTag(String name) {
            return TagKey.of(RegistryKeys.ITEM, new Identifier(MeleeniacsWeaponsMod.MOD_ID, name));
        }
    }
}
