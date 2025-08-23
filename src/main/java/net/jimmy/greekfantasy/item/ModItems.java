package net.jimmy.greekfantasy.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.jimmy.greekfantasy.GreekFantasy;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item RAVENITE_INGOT = registerItem("ravenite_ingot", new Item(new Item.Settings().fireproof()));
    public static final Item RAW_RAVENITE = registerItem("raw_ravenite", new Item(new Item.Settings().fireproof()));
    public static final Item DRAGON_SCALES = registerItem("dragon_scales", new Item(new Item.Settings().fireproof()));
    public static final Item RAZOR_PAPER = registerItem("razor_paper", new Item(new Item.Settings()));
    public static final Item MOLY = registerItem("moly", new Item(new Item.Settings().food(ModFoodComponents.MOLY)));

    public static final Item RAVENITE_SWORD = registerItem("ravenite_sword",
            new SwordItem(ModToolMaterials.RAVENITE, new Item.Settings().fireproof()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterials.RAVENITE, 9, -2.4F))));
    public static final Item RAVENITE_PICKAXE = registerItem("ravenite_pickaxe",
            new SwordItem(ModToolMaterials.RAVENITE, new Item.Settings().fireproof()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterials.RAVENITE, 3, -2.8F))));
    public static final Item RAVENITE_AXE = registerItem("ravenite_axe",
            new SwordItem(ModToolMaterials.RAVENITE, new Item.Settings().fireproof()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterials.RAVENITE, 10, -3.2F))));
    public static final Item RAVENITE_SHOVEL = registerItem("ravenite_shovel",
            new SwordItem(ModToolMaterials.RAVENITE, new Item.Settings().fireproof()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterials.RAVENITE, 4, -3.0F))));
    public static final Item RAVENITE_HOE = registerItem("ravenite_hoe",
            new SwordItem(ModToolMaterials.RAVENITE, new Item.Settings().fireproof()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterials.RAVENITE, 3, -3F))));

    public static final Item ODYSSEUS_BOW = registerItem("odysseus_bow",
            new BowItem(new Item.Settings().fireproof().maxDamage(1000)));

    public static final Item RAVENITE_HELMET = registerItem("ravenite_helmet",
            new ArmorItem(ModArmorMaterials.RAVENITE_ARMOR_MATERIAL, ArmorItem.Type.HELMET, new Item.Settings().fireproof()
                    .maxDamage(ArmorItem.Type.HELMET.getMaxDamage(50))));
    public static final Item RAVENITE_CHESTPLATE = registerItem("ravenite_chestplate",
            new ArmorItem(ModArmorMaterials.RAVENITE_ARMOR_MATERIAL, ArmorItem.Type.CHESTPLATE, new Item.Settings().fireproof()
                    .maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(50))));
    public static final Item RAVENITE_LEGGINGS = registerItem("ravenite_leggings",
            new ArmorItem(ModArmorMaterials.RAVENITE_ARMOR_MATERIAL, ArmorItem.Type.LEGGINGS, new Item.Settings().fireproof()
                    .maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(50))));
    public static final Item RAVENITE_BOOTS = registerItem("ravenite_boots",
            new ArmorItem(ModArmorMaterials.RAVENITE_ARMOR_MATERIAL, ArmorItem.Type.BOOTS, new Item.Settings().fireproof()
                    .maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(50))));

    public static final Item NETHERITE_HORSE_ARMOR = registerItem("netherite_horse_armor",
            new AnimalArmorItem(ModArmorMaterials.RAVENITE_ARMOR_MATERIAL, AnimalArmorItem.Type.EQUESTRIAN,
                    false, new Item.Settings().maxCount(1).fireproof()));


    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(GreekFantasy.MOD_ID, name), item);
    }

    public static void registerModItems(){
        GreekFantasy.LOGGER.info("Registering Mod ITems for" + GreekFantasy.MOD_ID);
    }
}
