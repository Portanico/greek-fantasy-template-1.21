package net.jimmy.greekfantasy.item;

import net.jimmy.greekfantasy.GreekFantasy;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;

public class ModArmorMaterials {
    public static final RegistryEntry<ArmorMaterial> RAVENITE_ARMOR_MATERIAL = registerArmorMaterial("ravenite",
            () -> new ArmorMaterial(Util.make(new EnumMap<>(ArmorItem.Type.class), typeIntegerEnumMap -> {
                typeIntegerEnumMap.put(ArmorItem.Type.BOOTS, 3);
                typeIntegerEnumMap.put(ArmorItem.Type.LEGGINGS, 6);
                typeIntegerEnumMap.put(ArmorItem.Type.CHESTPLATE, 8);
                typeIntegerEnumMap.put(ArmorItem.Type.HELMET, 3);
                typeIntegerEnumMap.put(ArmorItem.Type.BODY, 11);
            }), 20, SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE, () -> Ingredient.ofItems(ModItems.RAVENITE_INGOT),
                    List.of(new ArmorMaterial.Layer(Identifier.of(GreekFantasy.MOD_ID, "ravenite"))), 4.5F, 0.2F));

    public static RegistryEntry<ArmorMaterial> registerArmorMaterial(String name, Supplier<ArmorMaterial> materialSupplier) {
        return Registry.registerReference(Registries.ARMOR_MATERIAL, Identifier.of(GreekFantasy.MOD_ID, name), materialSupplier.get());
    }
}
