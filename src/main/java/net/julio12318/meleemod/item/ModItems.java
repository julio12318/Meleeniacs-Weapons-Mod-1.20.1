package net.julio12318.meleemod.item;

import net.julio12318.meleemod.MeleeniacsWeaponsMod;
import net.julio12318.meleemod.item.custom.*;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;



public class ModItems {
    public static final Item DUMMY = registerItem("dummy", new DummyItem(8.0f, 0.0f, new Item.Settings().maxDamage(600)));
    public static final Item PURPLE_PEARL = registerItem("purple_pearl", new Item(new Item.Settings()));

    public static final Item PLANTAIN_PARASOL = registerItem("plantain_parasol", new PlantainParasolItem(8.0f, -3.8f, new Item.Settings().maxDamage(600)));
    public static final Item SILLY_HAMMER = registerItem("silly_hammer", new SillyHammerItem(8.0f, -3.8f, new Item.Settings().maxDamage(600)));
    public static final Item BURNING_DEATH_SWORD = registerItem("burning_death_sword", new BurningDeathSwordItem(8.0f, -3.8f, new Item.Settings().maxDamage(600)));
    public static final Item MEAT_WEAPON = registerItem("meat_weapon", new MeatWeaponItem(8.0f, -3.8f, new Item.Settings().maxDamage(600)));
    public static final Item ROMAN_CANDLE = registerItem("roman_candle", new RomanCandleItem(8.0f, -3.8f, new Item.Settings().maxDamage(600)));
    public static final Item SYRINGE = registerItem("syringe", new SyringeItem(8.0f, -3.8f, new Item.Settings().maxDamage(600)));
    public static final Item KARAMBIT = registerItem("karambit", new KarambitItem(2.0f, 0.0f, new Item.Settings().maxDamage(600)));
    public static final Item RUSTY_PIPE = registerItem("rusty_pipe", new RustyPipeItem(8.0f, -3.8f, new Item.Settings().maxDamage(600)));
    public static final Item POPSICLE = registerItem("popsicle", new PopsicleItem(8.0f, -3.8f, new Item.Settings().maxDamage(600)));
    public static final Item SCISSOR_BLADE = registerItem("scissor_blade", new ScissorBladeItem(8.0f, -3.8f, new Item.Settings().maxDamage(600)));
    public static final Item PIXEL_SWORD = registerItem("pixel_sword", new PixelSwordItem(8.0f, -3.8f, new Item.Settings().maxDamage(600)));
    public static final Item MAGIC_WAND = registerItem("magic_wand", new MagicWandItem(8.0f, -3.8f, new Item.Settings().maxDamage(600)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(MeleeniacsWeaponsMod.MOD_ID, name), item);
    }

    public static void registerModItems() {
        MeleeniacsWeaponsMod.LOGGER.info("Registering Mod Items for " + MeleeniacsWeaponsMod.MOD_ID);
    }
}
