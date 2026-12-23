package com.garam.pasterdelight.world.fluid;

import com.garam.pasterdelight.init.ModFluids;
import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.world.fluid.PasterDreamBaseFluid;
import com.pasterdream.pasterdreammod.world.fluid.drinkablefluid.IDrinkableFluid;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidType;

import java.util.List;

public class AxolotlSpecialDrinkFluid extends PasterDreamBaseFluid implements IDrinkableFluid
{
    @Override
    public FluidType getFluidType()
    {
        return ModFluids.AXOLOTL_SPECIAL_DRINK_TYPE.get();
    }

    @Override
    public int getSingleDrinkAmount()
    {
        return 125;
    }

    @Override
    public FoodProperties getFoodProperties()
    {
        return new FoodProperties.Builder()
                .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 2400, 0), 1.0f)
                .effect(() -> new MobEffectInstance(MobEffects.CONDUIT_POWER, 2400, 0), 1.0f)
                .effect(() -> new MobEffectInstance(com.garam.pasterdelight.init.ModEffects.AXOLOTL_GRACE.get(), 2400, 0), 1.0f)
                .effect(() -> new MobEffectInstance(ModEffects.COOK.get(), 1200, 0), 1.0f)
                .nutrition(3).saturationMod(0.5f)
                .build();
    }

    @Override
    public double sanAdd()
    {
        return 1.0;
    }

    @Override
    public void onDrinkSuccess(ItemStack stack, LivingEntity entity, Level level)
    {
        level.playSound(null, entity.blockPosition(), SoundEvents.AXOLOTL_IDLE_AIR, SoundSource.PLAYERS, 2.0F, 1.0F);
    }

    @Override
    public void addonTooltip(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("tooltip.pasterdelight.martini_glass_of_axolotl_special_drink"));
    }
}
