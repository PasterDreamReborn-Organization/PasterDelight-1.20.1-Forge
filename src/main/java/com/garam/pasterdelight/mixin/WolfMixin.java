package com.garam.pasterdelight.mixin;

import com.garam.pasterdelight.init.ModItems;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Wolf.class)
public abstract class WolfMixin
{
    @WrapOperation(
            method = "mobInteract",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/world/item/Item;)Z")
    )
    private boolean pasterdelight$allowWolfTailPineapple(ItemStack stack, Item item, Operation<Boolean> original)
    {
        if (item == Items.BONE)
        {
            return original.call(stack, item) || stack.getItem() == ModItems.PINEAPPLE_WITH_WOLF_TAIL.get();
        }
        return original.call(stack, item);
    }
}
