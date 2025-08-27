package org.arcticquets.dev.splashominous.SplashOminous.ModPotion;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.arcticquets.dev.splashominous.SplashOminous.Splashominous;

public class ModPotions {
    public static final DeferredRegister<Potion> POTIONS =
            DeferredRegister.create(BuiltInRegistries.POTION, Splashominous.MODID);

    public static final Holder<Potion> OMINOUS_POTION = POTIONS.register("ominous_potion",
            () -> new Potion(new MobEffectInstance(MobEffects.BAD_OMEN, 120000, 4)));

    public static void register(IEventBus eventBus) {
        POTIONS.register(eventBus);
    }
}