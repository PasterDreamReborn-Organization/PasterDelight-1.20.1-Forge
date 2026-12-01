package com.garam.pasterdelight.world.fluidtype;

import com.garam.pasterdelight.PasterDelight;
import com.pasterdream.pasterdreammod.world.fluidtype.PasterDreamBaseFluidType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraftforge.common.SoundActions;
import net.minecraftforge.fluids.FluidType;

public class DyedreamSmoothieFluidType extends PasterDreamBaseFluidType
{
    public static final FluidType TYPE = new DyedreamSmoothieFluidType();

    private DyedreamSmoothieFluidType()
    {
        super(Properties.create().density(1000).viscosity(1000).temperature(200).canExtinguish(true).canSwim(true).sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL).sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY), ResourceLocation.fromNamespaceAndPath(PasterDelight.MOD_ID, "block/dyedream_smoothie_still"), ResourceLocation.fromNamespaceAndPath(PasterDelight.MOD_ID, "block/dyedream_smoothie_flowing"), 0xffff69b4);
    }

    @Override
    public String getDescriptionId()
    {
        return "fluid." + PasterDelight.MOD_ID + ".dyedream_smoothie";
    }
}
