package net.jimmy.greekfantasy.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.jimmy.greekfantasy.block.ModBlocks;
import net.jimmy.greekfantasy.item.ModItems;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import net.minecraft.item.ArmorItem;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RAVENITE_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RAW_RAVENITE_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RAVENITE_DEEPSLATE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RAVENITE_ORE);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.RAVENITE_INGOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAW_RAVENITE, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAZOR_PAPER, Models.GENERATED);
        itemModelGenerator.register(ModItems.MOLY, Models.GENERATED);
        itemModelGenerator.register(ModItems.DRAGON_SCALES, Models.GENERATED);

        itemModelGenerator.register(ModItems.RAVENITE_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.RAVENITE_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.RAVENITE_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.RAVENITE_SHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.RAVENITE_HOE, Models.HANDHELD);

        itemModelGenerator.registerArmor(((ArmorItem) ModItems.RAVENITE_HELMET));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.RAVENITE_CHESTPLATE));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.RAVENITE_LEGGINGS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.RAVENITE_BOOTS));

        itemModelGenerator.register(ModItems.NETHERITE_HORSE_ARMOR, Models.GENERATED);
    }
}
