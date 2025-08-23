package net.jimmy.greekfantasy.effect;

import net.jimmy.greekfantasy.GreekFantasy;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class ModEffects {
    public static final RegistryEntry<StatusEffect> VOID = registerStatusEffect("void",
            new VoidEffect(StatusEffectCategory.NEUTRAL, 111111));

    private static RegistryEntry<StatusEffect> registerStatusEffect(String name, StatusEffect statusEffect) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(GreekFantasy.MOD_ID, name), statusEffect);
    }

    public static void registerEffects() {
        GreekFantasy.LOGGER.info("Registering Mod Effects for " + GreekFantasy.MOD_ID);
    }
}
