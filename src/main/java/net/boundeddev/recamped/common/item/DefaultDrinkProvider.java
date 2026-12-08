package net.boundeddev.recamped.common.item;

import net.boundeddev.recamped.common.item.special.ReCampedDrinkableItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.logging.Level;

public class DefaultDrinkProvider extends ReCampedDrinkableItem {
    public DefaultDrinkProvider(Properties properties) {
        super(properties, false, false);
    }

    @Override
    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
    }
}
