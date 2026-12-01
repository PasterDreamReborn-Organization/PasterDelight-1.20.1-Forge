package com.garam.pasterdelight.world.fluid;

import com.garam.pasterdelight.init.ModFluids;
import com.pasterdream.pasterdreammod.world.fluid.PasterDreamBaseFluid;
import net.minecraftforge.fluids.FluidType;

public class DyedreamSmoothieFluid extends PasterDreamBaseFluid
{
    @Override
    public FluidType getFluidType()
    {
        return ModFluids.DYEDREAM_SMOOTHIE_TYPE.get();
    }
}
