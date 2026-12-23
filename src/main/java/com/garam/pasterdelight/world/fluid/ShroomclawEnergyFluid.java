package com.garam.pasterdelight.world.fluid;

import com.garam.pasterdelight.init.ModFluids;
import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.world.fluid.PasterDreamBaseFluid;
import com.pasterdream.pasterdreammod.world.fluid.drinkablefluid.IDrinkableFluid;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidType;

import java.util.List;

public class ShroomclawEnergyFluid extends PasterDreamBaseFluid implements IDrinkableFluid
{
    @Override
    public FluidType getFluidType()
    {
        return ModFluids.SHROOMCLAW_ENERGY_TYPE.get();
    }

    @Override
    public int getSingleDrinkAmount()
    {
        return 250;
    }

    @Override
    public FoodProperties getFoodProperties()
    {
        return new FoodProperties.Builder()
                .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 0), 1.0f)
                .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1200, 1), 1.0f)
                .effect(() -> new MobEffectInstance(ModEffects.CONFUSION.get(), 100, 0), 0.1f)
                .nutrition(4).saturationMod(0.5f)
                .build();
    }

    @Override
    public double sanAdd()
    {
        return -4.0;
    }

    @Override
    public void addonTooltip(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("tooltip.pasterdelight.shroomclaw_energy"));
    }
}
