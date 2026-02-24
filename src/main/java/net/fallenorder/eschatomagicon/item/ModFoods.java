package net.fallenorder.eschatomagicon.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoods
{
    public static final FoodProperties AOMARU = new FoodProperties.Builder().nutrition(2).fast().saturationMod(0.3f).effect(() -> new MobEffectInstance(MobEffects.SATURATION, 50), 0.5f).build();
}
