package com.trueprotection;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.server.world.ServerWorld;

public final class TrueProtection255 implements ModInitializer {
    private static final float TRUE_PROTECTION_CAP = 255.0F;

    @Override
    public void onInitialize() {
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> {
            if (!(entity.getWorld() instanceof ServerWorld world)) {
                return true;
            }

            float protection = EnchantmentHelper.getProtectionAmount(world, entity, source);

            // At 255 applicable protection points, cancel the damage completely.
            // Damage types ignored by vanilla enchantment protection remain unaffected.
            return protection < TRUE_PROTECTION_CAP;
        });
    }
}
