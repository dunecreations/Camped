package net.boundeddev.recamped.common.item.special;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ReCampedFoodProperties {
    public static final FoodProperties RAW_COMMON_MEAT = new FoodProperties.Builder()
            .nutrition(3)
            .saturationModifier(0.3f)
            .effect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F).build();
    public static final FoodProperties COOKED_COMMON_MEAT = new FoodProperties.Builder()
            .nutrition(7)
            .saturationModifier(0.56f).build();

    public static final FoodProperties FRUIT = new FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.65f).build();

    public static final FoodProperties SWEET = new FoodProperties.Builder()
            .fast()
            .nutrition(1)
            .saturationModifier(0.1f)
            .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 300, 0), 0.4F).build();
    public static final FoodProperties SWEET_TWO = new FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.25f)
            .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 435, 0), 0.454F).build();

    public static final FoodProperties ALCHOHOL = new FoodProperties.Builder()
            .alwaysEdible()
            .nutrition(-2)
            .saturationModifier(-0.5f)
            .effect(new MobEffectInstance(MobEffects.CONFUSION, 300, 0), 0.5F).build();
}
