package net.julio12318.meleemod;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.julio12318.meleemod.datagen.ModItemTagProvider;
import net.julio12318.meleemod.datagen.ModLootTableProvider;
import net.julio12318.meleemod.datagen.ModModelProvider;
import net.julio12318.meleemod.datagen.ModRecipeProvider;

public class MeleeniacsWeaponsModDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(ModItemTagProvider::new);
		pack.addProvider(ModLootTableProvider::new);
		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModRecipeProvider::new);
	}
}
