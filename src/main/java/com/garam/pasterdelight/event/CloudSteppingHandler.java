package com.garam.pasterdelight.event;

import com.garam.pasterdelight.init.ModEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class CloudSteppingHandler {
    // 等价于跳跃提升 II：在基础 0.42 的向上初速度上再加 0.2
    private static final double JUMP_BOOST = 0.2;

    @SubscribeEvent
    public static void onLivingJump(LivingEvent.LivingJumpEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.hasEffect(ModEffects.CLOUD_STEPPING.get())) {
            Vec3 delta = entity.getDeltaMovement();
            entity.setDeltaMovement(delta.x, delta.y + JUMP_BOOST, delta.z);
        }
    }

    @SubscribeEvent
    public static void onLivingFall(LivingFallEvent event) {
        if (event.getEntity().hasEffect(ModEffects.CLOUD_STEPPING.get())) {
            event.setDistance(0.0F);
        }
    }
}
