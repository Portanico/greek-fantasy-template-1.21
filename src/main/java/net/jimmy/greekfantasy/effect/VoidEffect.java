package net.jimmy.greekfantasy.effect;


import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class VoidEffect extends StatusEffect {
    public VoidEffect(StatusEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyUpdateEffect(LivingEntity entity, int amplifier) {
        if (entity.hasStatusEffect(StatusEffects.SPEED) || entity.hasStatusEffect(StatusEffects.ABSORPTION) || entity.hasStatusEffect(StatusEffects.BAD_OMEN) ||
                entity.hasStatusEffect(StatusEffects.CONDUIT_POWER) || entity.hasStatusEffect(StatusEffects.BLINDNESS) || entity.hasStatusEffect(StatusEffects.DOLPHINS_GRACE) ||
                entity.hasStatusEffect(StatusEffects.DARKNESS) || entity.hasStatusEffect(StatusEffects.FIRE_RESISTANCE) || entity.hasStatusEffect(StatusEffects.GLOWING) ||
                entity.hasStatusEffect(StatusEffects.HASTE) || entity.hasStatusEffect(StatusEffects.HEALTH_BOOST) || entity.hasStatusEffect(StatusEffects.HERO_OF_THE_VILLAGE) ||
                entity.hasStatusEffect(StatusEffects.HUNGER) || entity.hasStatusEffect(StatusEffects.INFESTED) || entity.hasStatusEffect(StatusEffects.INVISIBILITY) ||
                entity.hasStatusEffect(StatusEffects.JUMP_BOOST) || entity.hasStatusEffect(StatusEffects.LEVITATION) || entity.hasStatusEffect(StatusEffects.LUCK) ||
                entity.hasStatusEffect(StatusEffects.MINING_FATIGUE) || entity.hasStatusEffect(StatusEffects.NAUSEA) || entity.hasStatusEffect(StatusEffects.NIGHT_VISION) ||
                entity.hasStatusEffect(StatusEffects.OOZING) || entity.hasStatusEffect(StatusEffects.POISON) || entity.hasStatusEffect(StatusEffects.RAID_OMEN) ||
                entity.hasStatusEffect(StatusEffects.REGENERATION) || entity.hasStatusEffect(StatusEffects.INSTANT_DAMAGE) || entity.hasStatusEffect(StatusEffects.INSTANT_HEALTH) ||
                entity.hasStatusEffect(StatusEffects.RESISTANCE) || entity.hasStatusEffect(StatusEffects.SATURATION) || entity.hasStatusEffect(StatusEffects.SLOW_FALLING) ||
                entity.hasStatusEffect(StatusEffects.SLOWNESS) || entity.hasStatusEffect(StatusEffects.STRENGTH) || entity.hasStatusEffect(StatusEffects.TRIAL_OMEN) ||
                entity.hasStatusEffect(StatusEffects.UNLUCK) || entity.hasStatusEffect(StatusEffects.WATER_BREATHING) || entity.hasStatusEffect(StatusEffects.WEAKNESS) ||
                entity.hasStatusEffect(StatusEffects.WEAVING) || entity.hasStatusEffect(StatusEffects.WIND_CHARGED) || entity.hasStatusEffect(StatusEffects.WITHER))
            entity.clearStatusEffects();
            entity.addStatusEffect(new StatusEffectInstance(ModEffects.VOID, 1200));


        return super.applyUpdateEffect(entity, amplifier);
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return true;
    }
}
