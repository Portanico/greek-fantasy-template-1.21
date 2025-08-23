package net.jimmy.greekfantasy.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.jimmy.greekfantasy.GreekFantasy;
import net.jimmy.greekfantasy.block.ModBlocks;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup FANTASY_ADDITIONS = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(GreekFantasy.MOD_ID, "fantasy_additions"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.RAVENITE_INGOT))
                    .displayName(Text.translatable("itemgroup.greekfantasy.fantasy_additions"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.DRAGON_SCALES);
                        entries.add(ModItems.RAW_RAVENITE);
                        entries.add(ModItems.RAVENITE_INGOT);
                        entries.add(ModItems.RAZOR_PAPER);

                        entries.add(ModItems.RAVENITE_SWORD);
                        entries.add(ModItems.RAVENITE_PICKAXE);
                        entries.add(ModItems.RAVENITE_AXE);
                        entries.add(ModItems.RAVENITE_SHOVEL);
                        entries.add(ModItems.RAVENITE_HOE);

                        entries.add(ModItems.RAVENITE_HELMET);
                        entries.add(ModItems.RAVENITE_CHESTPLATE);
                        entries.add(ModItems.RAVENITE_LEGGINGS);
                        entries.add(ModItems.RAVENITE_BOOTS);

                        entries.add(ModBlocks.RAVENITE_BLOCK);
                        entries.add(ModBlocks.RAVENITE_DEEPSLATE_ORE);
                        entries.add(ModBlocks.RAVENITE_ORE);
                        entries.add(ModBlocks.RAW_RAVENITE_BLOCK);
                    }).build());

    public static final ItemGroup GREEK_ADDITIONS = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(GreekFantasy.MOD_ID, "greek_additions"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.MOLY))
                    .displayName(Text.translatable("itemgroup.greekfantasy.greek_additions"))
                    .entries((displayContext, entries) -> {

                        entries.add(ModItems.MOLY);

                        entries.add(ModItems.ODYSSEUS_BOW);

                    }).build());

    public static void registerItemGroups() {
        GreekFantasy.LOGGER.info("Registering Mod Item Groups for " + GreekFantasy.MOD_ID);
    }
}
