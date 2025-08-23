package net.jimmy.greekfantasy.item;

import net.jimmy.greekfantasy.effect.ModEffects;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;

public class ModFoodComponents {
    public static final FoodComponent MOLY = new FoodComponent.Builder().alwaysEdible().nutrition(1)
            .saturationModifier(0.25f).statusEffect(new StatusEffectInstance(ModEffects.VOID, 3600), 1).build();
}
