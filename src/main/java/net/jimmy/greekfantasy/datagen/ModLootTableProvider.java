package net.jimmy.greekfantasy.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.jimmy.greekfantasy.block.ModBlocks;
import net.jimmy.greekfantasy.item.ModItems;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.RAVENITE_BLOCK);
        addDrop(ModBlocks.RAW_RAVENITE_BLOCK);

        addDrop(ModBlocks.RAVENITE_ORE, oreDrops(ModBlocks.RAVENITE_ORE, ModItems.RAW_RAVENITE));
        addDrop(ModBlocks.RAVENITE_DEEPSLATE_ORE, oreDrops(ModBlocks.RAVENITE_DEEPSLATE_ORE, ModItems.RAW_RAVENITE));
    }
}
