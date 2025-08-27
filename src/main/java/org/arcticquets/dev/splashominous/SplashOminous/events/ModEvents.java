package org.arcticquets.dev.splashominous.SplashOminous.events;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;
import org.arcticquets.dev.splashominous.SplashOminous.ModPotion.ModPotions;
import org.arcticquets.dev.splashominous.SplashOminous.Splashominous;

@EventBusSubscriber(modid = Splashominous.MODID)
public class ModEvents {

    @SubscribeEvent
    public static void onBrewingRecipeRegister(RegisterBrewingRecipesEvent event) {
        PotionBrewing.Builder builder = event.getBuilder();
        builder.addMix(Potions.WATER, Items.OMINOUS_BOTTLE, ModPotions.OMINOUS_POTION);
    }
}
