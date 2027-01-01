package com.garam.pasterdelight.event;

import com.garam.pasterdelight.init.ModEffects;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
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
            spawnCloudParticles(entity);
        }
    }

    // 起跳时在脚下爆出一圈白色云粒子，呼应「踏云」的云朵意象
    private static void spawnCloudParticles(LivingEntity entity) {
        if (!(entity.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        serverLevel.sendParticles(
                ParticleTypes.CLOUD,
                entity.getX(), entity.getY() + 0.1, entity.getZ(),
                16, 0.4, 0.1, 0.4, 0.05
        );
    }

    @SubscribeEvent
    public static void onLivingFall(LivingFallEvent event) {
        if (event.getEntity().hasEffect(ModEffects.CLOUD_STEPPING.get())) {
            event.setDistance(0.0F);
        }
    }
}
