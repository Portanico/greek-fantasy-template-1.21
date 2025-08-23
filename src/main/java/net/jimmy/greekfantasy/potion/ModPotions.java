package net.jimmy.greekfantasy.potion;

import net.jimmy.greekfantasy.GreekFantasy;
import net.jimmy.greekfantasy.effect.ModEffects;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.potion.Potion;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class ModPotions {
    public static final RegistryEntry<Potion> VOID_POTION = registerPotion("void_potion",
            new Potion(new StatusEffectInstance(ModEffects.VOID, 3600, 0)));

    private static RegistryEntry<Potion> registerPotion(String name, Potion potion) {
        return Registry.registerReference(Registries.POTION, Identifier.of(GreekFantasy.MOD_ID, name), potion);
    }

    public static void registerPotions() {
        GreekFantasy.LOGGER.info("registering Mod potions for " + GreekFantasy.MOD_ID);
    }
}
