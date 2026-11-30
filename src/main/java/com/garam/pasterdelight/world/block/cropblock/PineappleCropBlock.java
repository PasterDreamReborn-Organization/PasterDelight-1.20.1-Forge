package com.garam.pasterdelight.world.block.cropblock;

import com.garam.pasterdelight.init.ModItems;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.CropBlock;

public class PineappleCropBlock extends CropBlock
{
    public static final int MAX_AGE = 6;

    public PineappleCropBlock(Properties properties)
    {
        super(properties);
    }
    @Override
    public int getMaxAge()
    {
        return MAX_AGE;
    }
    @Override
    protected ItemLike getBaseSeedId()
    {
        return ModItems.PINEAPPLE_SUCKER.get();
    }
}
