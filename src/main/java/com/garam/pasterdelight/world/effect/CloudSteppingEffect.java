package com.garam.pasterdelight.world.effect;

import com.pasterdream.pasterdreammod.init.ModAttributes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public class CloudSteppingEffect extends MobEffect {
    // 瞬身术(Blink)冷却缩减 +0.15，即 15% 冷却缩减
    private static final String BLINK_COOLDOWN_REDUCTION_UUID = "b0dd4d86-6b40-4504-93d5-75a3a5ed6d32";
    private static final double BLINK_COOLDOWN_REDUCTION = 0.15;

    public CloudSteppingEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xE8F0F5);
        addAttributeModifier(
                ModAttributes.BLINK_COOLDOWN_REDUCTION.get(),
                BLINK_COOLDOWN_REDUCTION_UUID,
                BLINK_COOLDOWN_REDUCTION,
                AttributeModifier.Operation.ADDITION
        );
    }
}
