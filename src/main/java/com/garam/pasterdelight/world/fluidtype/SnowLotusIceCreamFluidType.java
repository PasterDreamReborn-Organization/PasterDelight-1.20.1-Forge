package com.garam.pasterdelight.world.fluidtype;

import com.garam.pasterdelight.PasterDelight;
import com.pasterdream.pasterdreammod.world.fluidtype.PasterDreamBaseFluidType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraftforge.common.SoundActions;
import net.minecraftforge.fluids.FluidType;

public class SnowLotusIceCreamFluidType extends PasterDreamBaseFluidType
{
    public static final FluidType TYPE = new SnowLotusIceCreamFluidType();

    private SnowLotusIceCreamFluidType()
    {
        super(Properties.create().density(1000).viscosity(1000).temperature(100).canExtinguish(true).canSwim(true).sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL).sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY), ResourceLocation.fromNamespaceAndPath(PasterDelight.MOD_ID, "block/snow_lotus_ice_cream_still"), ResourceLocation.fromNamespaceAndPath(PasterDelight.MOD_ID, "block/snow_lotus_ice_cream_flowing"), 0xffdbfffd);
    }

    @Override
    public String getDescriptionId()
    {
        return "fluid." + PasterDelight.MOD_ID + ".snow_lotus_ice_cream";
    }
}
