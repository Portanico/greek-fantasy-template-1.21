package net.jimmy.greekfantasy.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.jimmy.greekfantasy.GreekFantasy;
import net.jimmy.greekfantasy.block.ModBlocks;
import net.jimmy.greekfantasy.item.ModItems;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.recipe.ShapedRecipe;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;


public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter recipeExporter) {
        offerReversibleCompactingRecipes(recipeExporter, RecipeCategory.MISC, ModItems.RAVENITE_INGOT, RecipeCategory.MISC, ModBlocks.RAVENITE_BLOCK);
        offerReversibleCompactingRecipes(recipeExporter, RecipeCategory.MISC, ModItems.RAW_RAVENITE, RecipeCategory.MISC, ModBlocks.RAW_RAVENITE_BLOCK);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, Items.TRIDENT, 1)
                        .pattern(" ##")
                        .pattern(" $#")
                        .pattern("$  ")
                        .input('#', Items.QUARTZ)
                        .input('$', Items.PRISMARINE_SHARD)
                        .criterion(hasItem(Items.PRISMARINE_SHARD), conditionsFromItem(Items.PRISMARINE))
                        .offerTo(recipeExporter);

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.RAZOR_PAPER, 1)
                .input(ModItems.RAVENITE_INGOT)
                .input(Items.PAPER)
                .criterion(hasItem(ModItems.RAVENITE_INGOT), conditionsFromItem(ModItems.RAW_RAVENITE))
                .offerTo(recipeExporter);

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.RAVENITE_INGOT, 1)
                .input(ModItems.DRAGON_SCALES)
                .input(ModItems.RAW_RAVENITE)
                .criterion(hasItem(ModItems.DRAGON_SCALES), conditionsFromItem(ModItems.RAW_RAVENITE))
                .offerTo(recipeExporter, Identifier.of(GreekFantasy.MOD_ID, "ravenite_ingot_from_dragon_scales"));
    }
}
