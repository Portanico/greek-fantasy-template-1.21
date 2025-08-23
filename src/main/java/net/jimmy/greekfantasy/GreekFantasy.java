package net.jimmy.greekfantasy;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.jimmy.greekfantasy.block.ModBlocks;
import net.jimmy.greekfantasy.effect.ModEffects;
import net.jimmy.greekfantasy.item.ModItemGroups;
import net.jimmy.greekfantasy.item.ModItems;
import net.jimmy.greekfantasy.potion.ModPotions;
import net.minecraft.potion.Potions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GreekFantasy implements ModInitializer {
	public static final String MOD_ID = "greekfantasy";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModEffects.registerEffects();

		FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
			builder.registerPotionRecipe(Potions.WATER, ModItems.MOLY, ModPotions.VOID_POTION);
		});
	}
}