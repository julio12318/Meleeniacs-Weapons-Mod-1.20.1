package net.julio12318.meleemod;

import net.fabricmc.api.ModInitializer;

import net.julio12318.meleemod.item.ModItemGroups;
import net.julio12318.meleemod.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MeleeniacsWeaponsMod implements ModInitializer {
	public static final String MOD_ID = "meleemod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModItemGroups.registerItemGroups();
		LOGGER.info("Hello Fabric world!");
	}
}