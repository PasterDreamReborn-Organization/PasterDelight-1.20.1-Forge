package com.garam.pasterdelight.world.fluid;

import com.garam.pasterdelight.init.ModFluids;
import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.world.fluid.PasterDreamBaseFluid;
import com.pasterdream.pasterdreammod.world.fluid.drinkablefluid.IDrinkableFluid;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraftforge.fluids.FluidType;

public class BarleyTeaFluid extends PasterDreamBaseFluid implements IDrinkableFluid
{
    @Override
    public FluidType getFluidType()
    {
        return ModFluids.BARLEY_TEA_TYPE.get();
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
                .effect(() -> new MobEffectInstance(ModEffects.REST.get(), 900, 0), 1.0f)
                .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 900, 0), 1.0f)
                .nutrition(4).saturationMod(0.5f)
                .build();
    }

    @Override
    public double sanAdd()
    {
        return 1.0;
    }
}
