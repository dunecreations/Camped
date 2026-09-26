package net.bounded.camped.common.item;

import net.bounded.camped.common.item.special.CampedDrinkableItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.logging.Level;

public class WoodenMugOfBeerItem extends CampedDrinkableItem {
    public WoodenMugOfBeerItem(Properties properties) {
        super(properties, false, false);
    }

    @Override
    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
    }
}
