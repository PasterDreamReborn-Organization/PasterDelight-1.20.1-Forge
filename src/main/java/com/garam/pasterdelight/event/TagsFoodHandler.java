package com.garam.pasterdelight.event;

import com.garam.pasterdelight.Config;
import com.garam.pasterdelight.tags.ModItemTags;
import com.pasterdream.pasterdreammod.capability.san.SanHelper;
import com.pasterdream.pasterdreammod.helper.drinkandfoodproperties.FoodValueTooltips;
import com.pasterdream.pasterdreammod.init.ModEffects;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.ArrayList;
import java.util.List;

public class TagsFoodHandler
{
    // 饱食度 = 2 * 饥饿值 * 饱和度系数
    private static double computeSaturation(FoodProperties food)
    {
        return 2.0 * food.getNutrition() * food.getSaturationModifier();
    }

    // 带 pasterdelight_recover_sanity 标签且饱食度达到阈值才回 san
    private static boolean shouldRecoverSanity(ItemStack stack)
    {
        if (!stack.is(ModItemTags.RECOVER_SANITY))
        {
            return false;
        }
        FoodProperties food = stack.getItem().getFoodProperties();
        return food != null && computeSaturation(food) >= Config.MinEffectiveSaturationForSan;
    }

    // 带 sweets 标签的轻食固定给予料理 I
    private static final TagKey<Item> SWEETS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("farmersdelight", "sweets"));

    private static double computeSan(FoodProperties food)
    {
        double MaxSanRecover = Config.MaxEffectiveSaturationForSan/Config.SanPerSaturation;
        return Math.min(computeSaturation(food) / Config.SanPerSaturation,MaxSanRecover);
    }

    // 带 give_cook_buff 标签的食物给予动态料理 buff，带 sweets 标签的轻食给予固定料理 buff
    private static boolean shouldGiveCookBuff(ItemStack stack)
    {
        if (stack.getItem().getFoodProperties() == null)
        {
            return false;
        }
        return stack.is(ModItemTags.GIVE_COOK_BUFF) || (Config.SweetsGiveCookBuff && stack.is(SWEETS));
    }

    private static int computeCookSeconds(ItemStack stack, FoodProperties food)
    {
        if (stack.is(SWEETS))
        {
            return Config.SweetsCookSeconds;
        }
        return Config.CookBaseSeconds + Config.CookSecondsPerStep * (int) (computeSaturation(food) / Config.CookSaturationPerStep);
    }

    private static int computeCookAmplifier(ItemStack stack, FoodProperties food)
    {
        if (stack.is(SWEETS))
        {
            return 0;
        }
        return (int) (computeSaturation(food) / Config.CookSaturationPerLevel);
    }

    // tooltip 模块
    @SubscribeEvent
    public static void onTooltip(ItemTooltipEvent event)
    {
        ItemStack stack = event.getItemStack();
        FoodProperties food = stack.getItem().getFoodProperties();
        if (food == null)
        {
            return;
        }

        List<Component> tooltip = event.getToolTip();

        int insertIndex = 1;

        if (shouldRecoverSanity(stack))
        {
            List<Component> tmp = new ArrayList<>(1);
            FoodValueTooltips.appendSanTooltip(tmp, computeSan(food));
            if (!tmp.isEmpty())
            {
                tooltip.add(Math.min(insertIndex, tooltip.size()), tmp.get(0));
                insertIndex++;
            }
        }

        if (shouldGiveCookBuff(stack))
        {
            List<Component> tmp = new ArrayList<>(1);
            FoodValueTooltips.appendCookTooltip(tmp, computeCookSeconds(stack, food) * 20, computeCookAmplifier(stack, food));
            if (!tmp.isEmpty())
            {
                tooltip.add(Math.min(insertIndex, tooltip.size()), tmp.get(0));
            }
        }
    }

    @SubscribeEvent
    public static void onFinishUsingItem(LivingEntityUseItemEvent.Finish event)
    {
        if (event.getEntity().level().isClientSide)
        {
            return;
        }
        if (!(event.getEntity() instanceof ServerPlayer player))
        {
            return;
        }
        ItemStack stack = event.getItem();
        FoodProperties food = stack.getItem().getFoodProperties();
        if (food == null)
        {
            return;
        }

        if (shouldRecoverSanity(stack))
        {
            SanHelper.addPlayerSanAndSync(player, computeSan(food));
        }
        if (shouldGiveCookBuff(stack))
        {
            player.addEffect(new MobEffectInstance(ModEffects.COOK.get(), computeCookSeconds(stack, food) * 20, computeCookAmplifier(stack, food)));
        }
    }
}
