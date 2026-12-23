package com.garam.pasterdelight.world.fluid;

import com.garam.pasterdelight.init.ModFluids;
import com.pasterdream.pasterdreammod.world.fluid.PasterDreamBaseFluid;
import com.pasterdream.pasterdreammod.world.fluid.drinkablefluid.IDrinkableFluid;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidType;

import java.util.List;

public class DyedreamSmoothieFluid extends PasterDreamBaseFluid implements IDrinkableFluid
{
    @Override
    public FluidType getFluidType()
    {
        return ModFluids.DYEDREAM_SMOOTHIE_TYPE.get();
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
                .effect(() -> new MobEffectInstance(MobEffects.HEAL, 1, 0), 1.0f)
                .nutrition(3).saturationMod(0.5f)
                .build();
    }

    @Override
    public double meltDreamEnergyAdd()
    {
        return 0.3;
    }

    @Override
    public void onDrinkSuccess(ItemStack stack, LivingEntity entity, Level level)
    {
        if (entity.isOnFire())
        {
            int remainingTicks = entity.getRemainingFireTicks();
            entity.setRemainingFireTicks(Math.max(0, remainingTicks - 60));
        }
    }

    @Override
    public void addonTooltip(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("tooltip.pasterdelight.martini_glass_of_dyedream_smoothie"));
    }
}
