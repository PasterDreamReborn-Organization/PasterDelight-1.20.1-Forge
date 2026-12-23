package com.garam.pasterdelight.world.fluid;

import com.garam.pasterdelight.init.ModFluids;
import com.pasterdream.pasterdreammod.helper.DreamDimensionHelper;
import com.pasterdream.pasterdreammod.helper.GameModeHelper;
import com.pasterdream.pasterdreammod.helper.TeleportHelper;
import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.init.ModParticleTypes;
import com.pasterdream.pasterdreammod.init.ModSounds;
import com.pasterdream.pasterdreammod.world.fluid.PasterDreamBaseFluid;
import com.pasterdream.pasterdreammod.world.fluid.drinkablefluid.IDrinkableFluid;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.LevelData;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fluids.FluidType;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;

public class SnowLotusIceCreamFluid extends PasterDreamBaseFluid implements IDrinkableFluid
{
    @Override
    public FluidType getFluidType()
    {
        return ModFluids.SNOW_LOTUS_ICE_CREAM_TYPE.get();
    }

    @Override
    public int getSingleDrinkAmount()
    {
        return 125;
    }

    @Override
    public int getSingleDrinkTicks()
    {
        return 20;
    }

    @Override
    public FoodProperties getFoodProperties()
    {
        return new FoodProperties.Builder()
                .nutrition(3).saturationMod(0.5f)
                .build();
    }

    @Override
    public void onDrinkSuccess(ItemStack stack, LivingEntity entity, Level level)
    {
        if (entity.isOnFire())
        {
            entity.setRemainingFireTicks(0);
        }
        if (DreamDimensionHelper.isDreamDimension(level))
        {
            // 梦境：送回主世界
            wakeFromDream(entity, level);
        }
        else
        {
            // 现实：冻结周围生物
            freezeNearbyEntities(entity, level);
        }
    }

    @Override
    public void addonTooltip(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("tooltip.pasterdelight.martini_glass_of_snow_lotus_ice_cream.1"));
        tooltip.add(Component.translatable("tooltip.pasterdelight.martini_glass_of_snow_lotus_ice_cream.2"));
        tooltip.add(Component.translatable("tooltip.pasterdelight.martini_glass_of_snow_lotus_ice_cream.3"));
    }

    // 苍白骨针的「清醒」效果：在梦境时播放粒子/音效并送回主世界
    private static void wakeFromDream(LivingEntity entity, Level level)
    {
        if (!(level instanceof ServerLevel serverLevel) || !(entity instanceof ServerPlayer serverPlayer))
        {
            return;
        }
        if (!DreamDimensionHelper.isDreamDimension(level))
        {
            return;
        }

        // 标记玩家刚醒来，避免传送后立刻误触发现实分支的冻结
        RECENT_WOKEN_PLAYERS.add(serverPlayer.getUUID());

        serverLevel.sendParticles(ModParticleTypes.DUST_0_PARTICLE.get(),
                serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(),
                64, 0.1, 1.0, 0.1, 0.2);
        level.playSound(null, BlockPos.containing(serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ()),
                ModSounds.AWAKE.get(), SoundSource.NEUTRAL, 0.5F, 1.0F);

        scheduleDelayed(() -> {
            teleportToOverworld(serverLevel, serverPlayer);
            serverPlayer.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 100, 0));
        });
    }

    private static void teleportToOverworld(ServerLevel serverLevel, ServerPlayer serverPlayer)
    {
        ResourceKey<Level> overworld = Level.OVERWORLD;
        ServerLevel target = serverPlayer.server.getLevel(overworld);
        if (target == null)
        {
            return;
        }

        // 先确定最终落点：玩家重生点（床），否则主世界出生点
        BlockPos respawn = serverPlayer.getRespawnPosition();
        double x, y, z;
        if (serverPlayer.getRespawnDimension().equals(overworld) && respawn != null)
        {
            x = respawn.getX();
            y = respawn.getY();
            z = respawn.getZ();
        }
        else
        {
            LevelData data = target.getLevelData();
            x = data.getXSpawn();
            y = data.getYSpawn();
            z = data.getZSpawn();
        }

        // 直接一步传送到最终落点，避免「先传梦坐标再 moveTo」导致的客户端不同步
        if (!serverPlayer.level().dimension().equals(overworld))
        {
            serverPlayer.teleportTo(target, x, y, z, serverPlayer.getYRot(), serverPlayer.getXRot());
        }
        else
        {
            serverPlayer.moveTo(x, y, z);
        }
        serverPlayer.fallDistance = 0.0F;
        TeleportHelper.resendActiveEffects(serverPlayer);
        GameModeHelper.restorePreDreamGameMode(serverPlayer);
    }

    private static void freezeNearbyEntities(LivingEntity entity, Level level)
    {
        // 若玩家刚从梦境传送回来，跳过冻结
        if (RECENT_WOKEN_PLAYERS.remove(entity.getUUID()))
        {
            return;
        }
        level.getEntitiesOfClass(LivingEntity.class, entity.getBoundingBox().inflate(5.0), e -> e != entity)
                .forEach(e -> e.addEffect(new MobEffectInstance(ModEffects.FROZEN.get(), 100, 0)));

        // 在球形范围内瞬间生成雪花粒子
        if (level instanceof ServerLevel serverLevel)
        {
            RandomSource random = serverLevel.random;
            double centerY = entity.getY() + entity.getBbHeight() * 0.5;
            for (int i = 0; i < 120; i++)
            {
                double u = random.nextDouble() * 2.0 - 1.0;
                double theta = random.nextDouble() * Math.PI * 2.0;
                double radius = 5.0 * Math.cbrt(random.nextDouble());
                double dx = radius * Math.sqrt(1.0 - u * u) * Math.cos(theta);
                double dy = radius * u;
                double dz = radius * Math.sqrt(1.0 - u * u) * Math.sin(theta);
                serverLevel.sendParticles(ParticleTypes.SNOWFLAKE,
                        entity.getX() + dx, centerY + dy, entity.getZ() + dz,
                        1, 0.0, 0.0, 0.0, 0.0);
            }
        }
    }

    private static final Set<UUID> RECENT_WOKEN_PLAYERS = new HashSet<>();
    private static final Queue<DelayedWakeTask> DELAYED_WAKE_TASKS = new ArrayDeque<>();
    private static boolean wakeTickHandlerRegistered = false;

    private static void scheduleDelayed(Runnable runnable)
    {
        if (!wakeTickHandlerRegistered)
        {
            wakeTickHandlerRegistered = true;
            MinecraftForge.EVENT_BUS.addListener(SnowLotusIceCreamFluid::onServerTick);
        }
        DELAYED_WAKE_TASKS.add(new DelayedWakeTask(5, runnable));
    }

    private static void onServerTick(TickEvent.ServerTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END)
        {
            return;
        }
        Iterator<DelayedWakeTask> it = DELAYED_WAKE_TASKS.iterator();
        while (it.hasNext())
        {
            DelayedWakeTask task = it.next();
            if (--task.ticks <= 0)
            {
                task.runnable.run();
                it.remove();
            }
        }
    }

    private static final class DelayedWakeTask
    {
        int ticks;
        final Runnable runnable;

        DelayedWakeTask(int ticks, Runnable runnable)
        {
            this.ticks = ticks;
            this.runnable = runnable;
        }
    }
}
