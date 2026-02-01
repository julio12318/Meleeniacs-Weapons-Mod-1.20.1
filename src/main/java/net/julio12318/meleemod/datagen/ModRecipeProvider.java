package net.julio12318.meleemod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.julio12318.meleemod.block.ModBlocks;
import net.julio12318.meleemod.item.ModItems;
import net.minecraft.block.Blocks;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.potion.PotionUtil;
import net.minecraft.potion.Potions;
import net.minecraft.recipe.book.RecipeCategory;

import java.util.function.Consumer;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(Consumer<RecipeJsonProvider> recipeExporter) {
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLAVORED_ICE)
                .input(Items.APPLE)
                .input(Blocks.ICE)
                .criterion(hasItem(Items.ICE), conditionsFromItem(Items.ICE))
                .offerTo(recipeExporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModItems.POPSICLE)
                .pattern("A")
                .pattern("A")
                .pattern("B")
                .input('A', ModBlocks.FLAVORED_ICE)
                .input('B', Items.STICK)
                .criterion(hasItem(ModBlocks.FLAVORED_ICE), conditionsFromItem(ModBlocks.FLAVORED_ICE))
                .offerTo(recipeExporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModItems.MEAT_WEAPON)
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .input('A', Items.BEEF)
                .criterion(hasItem(Items.BEEF), conditionsFromItem(Items.BEEF))
                .offerTo(recipeExporter);

        ShapelessRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModItems.BURNING_DEATH_SWORD)
                .input(Items.NETHERITE_SWORD)
                .input(Items.FLINT_AND_STEEL)
                .criterion(hasItem(Items.NETHERITE_SWORD), conditionsFromItem(Items.NETHERITE_SWORD))
                .offerTo(recipeExporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModItems.SILLY_HAMMER)
                .pattern("ABC")
                .pattern("CBA")
                .pattern(" D ")
                .input('A', Blocks.RED_CONCRETE)
                .input('B', Blocks.YELLOW_CONCRETE)
                .input('C', Blocks.WHITE_CONCRETE)
                .input('D', Items.STICK)
                .criterion(hasItem(Blocks.RED_CONCRETE), conditionsFromItem(Blocks.RED_CONCRETE))
                .criterion(hasItem(Blocks.YELLOW_CONCRETE), conditionsFromItem(Blocks.YELLOW_CONCRETE))
                .criterion(hasItem(Blocks.WHITE_CONCRETE), conditionsFromItem(Blocks.WHITE_CONCRETE))
                .offerTo(recipeExporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModItems.ROMAN_CANDLE)
                .pattern("A")
                .pattern("B")
                .pattern("C")
                .input('A', Items.RED_CANDLE)
                .input('B', Blocks.TNT)
                .input('C', Items.YELLOW_CANDLE)
                .criterion(hasItem(Blocks.TNT), conditionsFromItem(Blocks.TNT))
                .offerTo(recipeExporter);

    }

}