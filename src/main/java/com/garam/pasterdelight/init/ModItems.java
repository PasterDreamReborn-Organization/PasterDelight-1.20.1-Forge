package com.garam.pasterdelight.init;

import com.garam.pasterdelight.PasterDelight;
import com.garam.pasterdelight.world.item.pasterdelightknife.knive.*;
import com.pasterdream.pasterdreammod.helper.DreamDimensionHelper;
import com.pasterdream.pasterdreammod.helper.GameModeHelper;
import com.pasterdream.pasterdreammod.helper.TeleportHelper;
import com.pasterdream.pasterdreammod.helper.drinkandfoodproperties.PasterDreamDrinkAndFoodProperties;
import com.pasterdream.pasterdreammod.init.ModParticleTypes;
import com.pasterdream.pasterdreammod.init.ModSounds;
import com.pasterdream.pasterdreammod.world.item.ModToolTiers;
import com.pasterdream.pasterdreammod.world.item.drinkandfooditem.PasterDreamDrinkItem;
import com.pasterdream.pasterdreammod.world.item.drinkandfooditem.PasterDreamFoodItem;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.LevelData;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.item.CookingPotItem;
import vectorwing.farmersdelight.common.item.FuelBlockItem;
import vectorwing.farmersdelight.common.item.KnifeItem;
import vectorwing.farmersdelight.common.item.SkilletItem;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, PasterDelight.MOD_ID);

    // ====== 刀子（物理层面） ======
    public static final RegistryObject<Item> TITANIUM_KNIFE =
            ITEMS.register("titanium_knife",()-> new KnifeItem(ModToolTiers.TITANIUM, 0.5F, -2.0F,new Item.Properties()));
    public static final RegistryObject<Item> COPPER_KNIFE =
            ITEMS.register("copper_knife",()-> new KnifeItem(ModToolTiers.COPPER, 0.5F, -2.0F,new Item.Properties()));

    public static final RegistryObject<Item> DYEDREAM_KNIFE =
            ITEMS.register("dyedream_knife",()-> new KnifeItem(ModToolTiers.DYEDREAM, 0.5F, -2.0F,new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> MELT_DREAM_KNIFE =
            ITEMS.register("melt_dream_knife",()-> new MeltDreamKnifeItem(ModToolTiers.MELT_DREAM, 0.5F, -2.0F,new Item.Properties().fireResistant().rarity(Rarity.RARE)));

    public static final RegistryObject<Item> CONGEAL_WIND_IRON_KNIFE =
            ITEMS.register("congeal_wind_iron_knife",()-> new CongealWindIronKnifeItem(ModToolTiers.CONGEAL_WIND_IRON, 0.5F, -1.0F,new Item.Properties()));
    public static final RegistryObject<Item> FLUFFY_WIND_ALLOY_KNIFE =
            ITEMS.register("fluffy_wind_alloy_knife",()-> new FluffyWindAlloyKnifeItem(ModToolTiers.FLUFFY_WIND_ALLOY, 0.5F, -1.0F,new Item.Properties().rarity(Rarity.UNCOMMON)));

    public static final RegistryObject<Item> SHADOW_EROSION_KNIFE =
            ITEMS.register("shadow_erosion_knife",()-> new ShadowErosionKnifeItem(ModToolTiers.SHADOW_EROSION, 0.5F, -2.0F,new Item.Properties().rarity(Rarity.RARE)));
    public static final RegistryObject<Item> SHADOW_ALLOY_KNIFE =
            ITEMS.register("shadow_alloy_knife",()-> new ShadowAlloyKnifeItem(ModToolTiers.SHADOW_ALLOY, 0.5F, -2.0F,new Item.Properties().rarity(Rarity.EPIC)));

    // ====== 饮品 ======

    // 玻璃杯类
    public static final RegistryObject<Item> GLASS_CUP_OF_BARLEY_TEA = ITEMS.register("glass_cup_of_barley_tea", () -> new PasterDreamDrinkItem(new PasterDreamDrinkAndFoodProperties().sanAdd(1).food(new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(com.pasterdream.pasterdreammod.init.ModEffects.REST.get(), 900, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 900, 0), 1.0f)
            .nutrition(4).saturationMod(0.5f).alwaysEat().build())));

    public static final RegistryObject<Item> GLASS_CUP_OF_FIG_JUICE = ITEMS.register("glass_cup_of_fig_juice", () -> new PasterDreamDrinkItem(new PasterDreamDrinkAndFoodProperties().sanAdd(1.5).food(new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 0), 1.0f)
            .nutrition(4).saturationMod(0.5f).alwaysEat().build())));

    public static final RegistryObject<Item> SHROOMCLAW_ENERGY = ITEMS.register("shroomclaw_energy", () -> new PasterDreamDrinkItem(new PasterDreamDrinkAndFoodProperties().sanAdd(-4).food(new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1200, 1), 1.0f)
            .effect(() -> new MobEffectInstance(com.pasterdream.pasterdreammod.init.ModEffects.CONFUSION.get(), 100, 0), 0.1f)
            .nutrition(4).saturationMod(0.5f).alwaysEat().build())){
        @Override
        public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, level, tooltip, flag);
            tooltip.add(Component.translatable("tooltip.pasterdelight.shroomclaw_energy"));
        }
    });
    // 马提尼酒杯类
    public static final RegistryObject<Item> MARTINI_GLASS_OF_AXOLOTL_SPECIAL_DRINK = ITEMS.register("martini_glass_of_axolotl_special_drink", () -> new PasterDreamDrinkItem(new PasterDreamDrinkAndFoodProperties().sanAdd(1).food(new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 2400, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.CONDUIT_POWER, 2400, 0), 1.0f)
            .effect(() -> new MobEffectInstance(ModEffects.AXOLOTL_GRACE.get(), 2400, 0), 1.0f)
            .effect(() -> new MobEffectInstance(com.pasterdream.pasterdreammod.init.ModEffects.COOK.get(), 1200, 0), 1.0f)
            .nutrition(3).saturationMod(0.5f).alwaysEat().build())){
        @Override
        protected void onDrinkSpecial(LivingEntity entity, Level level) {
            super.onDrinkSpecial(entity, level);
            level.playSound(null, entity.blockPosition(), SoundEvents.AXOLOTL_IDLE_AIR, SoundSource.PLAYERS, 2.0F, 1.0F);
        }

        @Override
        public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, level, tooltip, flag);
            tooltip.add(Component.translatable("tooltip.pasterdelight.martini_glass_of_axolotl_special_drink"));
        }
    });
    public static final RegistryObject<Item> MARTINI_GLASS_OF_DYEDREAM_SMOOTHIE = ITEMS.register("martini_glass_of_dyedream_smoothie", () -> new PasterDreamDrinkItem(new PasterDreamDrinkAndFoodProperties().useDuration(20).meltDreamEnergyAdd(0.3f).food(new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(MobEffects.HEAL, 1, 0), 1.0f)
            .nutrition(3).saturationMod(0.5f).alwaysEat().build())){
        @Override
        protected void onDrinkSpecial(LivingEntity entity, Level level) {
            if (entity.isOnFire()) {
                int remainingTicks = entity.getRemainingFireTicks();
                entity.setRemainingFireTicks(Math.max(0, remainingTicks - 60));
            }
        }
        @Override
        public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, level, tooltip, flag);
            tooltip.add(Component.translatable("tooltip.pasterdelight.martini_glass_of_dyedream_smoothie"));
        }
    });
    public static final RegistryObject<Item> MARTINI_GLASS_OF_SNOW_LOTUS_ICE_CREAM = ITEMS.register("martini_glass_of_snow_lotus_ice_cream", () -> new PasterDreamDrinkItem(new PasterDreamDrinkAndFoodProperties().useDuration(20).food(new FoodProperties.Builder()
            .nutrition(3).saturationMod(0.5f).alwaysEat().build())){
        @Override
        protected void onDrinkSpecial(LivingEntity entity, Level level) {
            if (entity.isOnFire()) {
                entity.setRemainingFireTicks(0);
            }
            if (DreamDimensionHelper.isDreamDimension(level)) {
                // 梦境：送回主世界
                wakeFromDream(entity, level);
            } else {
                // 现实：冻结周围生物
                freezeNearbyEntities(entity, level);
            }
        }
        @Override
        public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, level, tooltip, flag);
            tooltip.add(Component.translatable("tooltip.pasterdelight.martini_glass_of_snow_lotus_ice_cream.1"));
            tooltip.add(Component.translatable("tooltip.pasterdelight.martini_glass_of_snow_lotus_ice_cream.2"));
            tooltip.add(Component.translatable("tooltip.pasterdelight.martini_glass_of_snow_lotus_ice_cream.3"));
        }
    });

    // ====== 吃的 ======

    // 碗盛放食物
    public static final RegistryObject<Item> LIGHT_BALL_FLUORESCENT_SAUCE = ITEMS.register("light_ball_fluorescent_sauce", () -> new PasterDreamFoodItem(new PasterDreamDrinkAndFoodProperties().food(new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(MobEffects.GLOWING, 200, 0), 0.5f)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 600, 0), 1f)
            .nutrition(5).saturationMod(0.4f).build())){
        @Override
        protected void onFoodSpecial(LivingEntity entity, Level level)
        {
            if (!level.isClientSide && entity instanceof Player player && !player.isCreative())
            {
                ItemStack containerStack = new ItemStack(Items.BOWL);
                if (!player.getInventory().add(containerStack))
                {
                    player.drop(containerStack, false);
                }
            }
        }
    });

    public static final RegistryObject<Item> STEAMED_RICE_WITH_FRESH_MUSHROOMS = ITEMS.register("steamed_rice_with_fresh_mushrooms", () -> new PasterDreamFoodItem(new PasterDreamDrinkAndFoodProperties().stacksTo(16).food(new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(vectorwing.farmersdelight.common.registry.ModEffects.NOURISHMENT.get(), 6000,0),1)
            .nutrition(16).saturationMod(0.8f).build())){
        @Override
        protected void onFoodSpecial(LivingEntity entity, Level level)
        {
            if (!level.isClientSide && entity instanceof Player player && !player.isCreative())
            {
                ItemStack containerStack = new ItemStack(Items.BOWL);
                if (!player.getInventory().add(containerStack))
                {
                    player.drop(containerStack, false);
                }
            }
        }
    });

    // 凤梨类
    public static final RegistryObject<Item> PINEAPPLE = ITEMS.register("pineapple", () -> new PasterDreamFoodItem(new PasterDreamDrinkAndFoodProperties().food(new FoodProperties.Builder()
                    .nutrition(3).saturationMod(0.5f).build())));
    // 凤梨吸芽（凤梨作物的“种子”）
    public static final RegistryObject<Item> PINEAPPLE_SUCKER = ITEMS.register("pineapple_sucker",
            () -> new BlockItem(ModBlocks.PINEAPPLE_CROP.get(), new Item.Properties()));

    public static final RegistryObject<Item> PINEAPPLE_WITH_WOLF_TAIL = ITEMS.register("pineapple_with_wolf_tail", () -> new PasterDreamFoodItem(new PasterDreamDrinkAndFoodProperties().food(new FoodProperties.Builder()
            .nutrition(8).saturationMod(0.5f).build()).rarity(Rarity.RARE)){
        @Override
        public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, level, tooltip, flag);
            if (Screen.hasShiftDown()) {
                tooltip.add(Component.translatable("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_1"));
                tooltip.add(Component.translatable("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_2"));
                tooltip.add(Component.translatable("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_3"));
                tooltip.add(Component.translatable("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_4"));
                tooltip.add(Component.translatable("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_5"));
                tooltip.add(Component.translatable("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_6"));
                tooltip.add(Component.translatable("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_7"));
                tooltip.add(Component.translatable("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_8"));
                tooltip.add(Component.translatable("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_9"));
            }
            else {
                tooltip.add(Component.translatable("tooltip.pasterdelight.pineapple_with_wolf_tail"));
            }
        }
    });

    // 注册派 easy as a pie
    public static final RegistryObject<Item> DYEDREAM_FRUIT_PIE = ITEMS.register("dyedream_fruit_pie",
            () -> new BlockItem(ModBlocks.DYEDREAM_FRUIT_PIE.get(), new Item.Properties()));
    public static final RegistryObject<Item> DYEDREAM_FRUIT_PIE_SLICE = ITEMS.register("dyedream_fruit_pie_slice", () -> new PasterDreamFoodItem(new PasterDreamDrinkAndFoodProperties()
            .sanAdd(1).meltDreamEnergyAdd(0.5).food(new FoodProperties.Builder()
                    .effect(() -> new MobEffectInstance(com.pasterdream.pasterdreammod.init.ModEffects.COOK.get(), 1200, 0), 1.0f)
                    .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 400, 0), 1.0f)
                    .nutrition(5).saturationMod(0.4f).alwaysEat().build())));

    public static final RegistryObject<Item> FIG_PIE = ITEMS.register("fig_pie",
            () -> new BlockItem(ModBlocks.FIG_PIE.get(), new Item.Properties()){
                @Override
                public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
                    super.appendHoverText(stack, level, tooltip, flag);
                    tooltip.add(Component.translatable("tooltip.pasterdelight.fig_pie"));
                }
            });
    public static final RegistryObject<Item> FIG_PIE_SLICE = ITEMS.register("fig_pie_slice", () -> new PasterDreamFoodItem(new PasterDreamDrinkAndFoodProperties()
            .sanAdd(1).food(new FoodProperties.Builder()
                    .effect(() -> new MobEffectInstance(com.pasterdream.pasterdreammod.init.ModEffects.COOK.get(), 1200, 0), 1.0f)
                    .effect(() -> new MobEffectInstance(com.pasterdream.pasterdreammod.init.ModEffects.WINDPROOF.get(), 1200, 0), 1.0f)
                    .nutrition(5).saturationMod(0.4f).alwaysEat().build()))
    {
        @Override
        public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, level, tooltip, flag);
            tooltip.add(Component.translatable("tooltip.pasterdelight.fig_pie"));
        }
    });

    // 莲子系列
    public static final RegistryObject<Item> DREAMING_LOTUS_SEED = ITEMS.register("dreaming_lotus_seed", () -> new PasterDreamFoodItem(new PasterDreamDrinkAndFoodProperties().meltDreamEnergyAdd(0.1f).food(new FoodProperties.Builder()
            .nutrition(2).saturationMod(0.4f).build())));
    public static final RegistryObject<Item> MISTY_DREAMING_LOTUS_SEED = ITEMS.register("misty_dreaming_lotus_seed", () -> new PasterDreamFoodItem(new PasterDreamDrinkAndFoodProperties().meltDreamEnergyAdd(0.2f).food(new FoodProperties.Builder()
            .nutrition(2).saturationMod(0.4f).build())));
    public static final RegistryObject<Item> CLOUD_DREAM_LOTUS_SEED_SOUP = ITEMS.register("cloud_dream_lotus_seed_soup", () -> new PasterDreamFoodItem(new PasterDreamDrinkAndFoodProperties().meltDreamEnergyAdd(0.6f).food(new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(vectorwing.farmersdelight.common.registry.ModEffects.NOURISHMENT.get(), 3600,0),1)
            .effect(() -> new MobEffectInstance(ModEffects.CLOUD_STEPPING.get(), 2400,0),1)
            .nutrition(12).saturationMod(0.6f).build())){
        @Override
        protected void onFoodSpecial(LivingEntity entity, Level level)
        {
            if (!level.isClientSide && entity instanceof Player player && !player.isCreative())
            {
                ItemStack containerStack = new ItemStack(Items.BOWL);
                if (!player.getInventory().add(containerStack))
                {
                    player.drop(containerStack, false);
                }
            }
        }
    });

    // ====== 工具类方块（橱柜一类的放在这里）======

    // 锅
    public static final RegistryObject<Item> MOLTEN_GOLD_COOKING_POT = ITEMS.register("molten_gold_cooking_pot", () -> new CookingPotItem(ModBlocks.MOLTEN_GOLD_COOKING_POT.get(), new Item.Properties().stacksTo(1))
    {
        @Override
        public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, level, tooltip, flag);
            tooltip.add(Component.translatable("tooltip.pasterdelight.molten_gold_cooking_pot.1"));
            tooltip.add(Component.translatable("tooltip.pasterdelight.molten_gold_cooking_pot.2"));
            tooltip.add(Component.translatable("tooltip.pasterdelight.molten_gold_cooking_pot.3"));
        }

        @Override
        public boolean isFireResistant()
        {
            return true;
        }
    });
    // 炙焰金平底锅
    public static final RegistryObject<Item> MOLTEN_GOLD_SKILLET = ITEMS.register("molten_gold_skillet", () -> new SkilletItem(ModBlocks.MOLTEN_GOLD_SKILLET.get(), new Item.Properties().stacksTo(1))
    {
        @Override
        public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, level, tooltip, flag);
            tooltip.add(Component.translatable("tooltip.pasterdelight.molten_gold_skillet.1"));
            tooltip.add(Component.translatable("tooltip.pasterdelight.molten_gold_skillet.2"));
            tooltip.add(Component.translatable("tooltip.pasterdelight.molten_gold_skillet.3"));
            tooltip.add(Component.translatable("tooltip.pasterdelight.molten_gold_skillet.4"));
            tooltip.add(Component.translatable("tooltip.pasterdelight.molten_gold_skillet.5"));
        }

        @Override
        public boolean isFireResistant()
        {
            return true;
        }
    });
    // 染梦合金平底锅
    public static final RegistryObject<Item> DYEDREAM_ALLOY_SKILLET = ITEMS.register("dyedream_alloy_skillet", () -> new SkilletItem(ModBlocks.DYEDREAM_ALLOY_SKILLET.get(), new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON))
    {
        @Override
        public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
        {
            super.appendHoverText(stack, level, tooltip, flag);
            tooltip.add(Component.translatable("tooltip.pasterdelight.dyedream_alloy_skillet.1"));
            tooltip.add(Component.translatable("tooltip.pasterdelight.dyedream_alloy_skillet.2"));
            tooltip.add(Component.translatable("tooltip.pasterdelight.dyedream_alloy_skillet.3"));
            tooltip.add(Component.translatable("tooltip.pasterdelight.dyedream_alloy_skillet.4"));
            tooltip.add(Component.translatable("tooltip.pasterdelight.dyedream_alloy_skillet.5"));
        }
        @Override
        public boolean isFireResistant()
        {
            return true;
        }
    });

    // 橱柜
    public static final RegistryObject<Item> DYEDREAM_CABINET = ITEMS.register("dyedream_cabinet", () -> new FuelBlockItem(ModBlocks.DYEDREAM_CABINET.get(), new Item.Properties(), 300));
    public static final RegistryObject<Item> SLUMBER_PALM_CABINET = ITEMS.register("slumber_palm_cabinet", () -> new FuelBlockItem(ModBlocks.SLUMBER_PALM_CABINET.get(), new Item.Properties(), 300));
    public static final RegistryObject<Item> SHADOW_CABINET = ITEMS.register("shadow_cabinet", () -> new FuelBlockItem(ModBlocks.SHADOW_CABINET.get(), new Item.Properties(), 300));
    public static final RegistryObject<Item> WIND_MOOR_CABINET = ITEMS.register("wind_moor_cabinet", () -> new FuelBlockItem(ModBlocks.WIND_MOOR_CABINET.get(), new Item.Properties(), 300));

    // 存储类方块（箱装染梦果，无花果，凤梨）
    public static final RegistryObject<Item> DYEDREAM_FRUIT_CRATE = ITEMS.register("dyedream_fruit_crate", () -> new BlockItem(ModBlocks.DYEDREAM_FRUIT_CRATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> FIG_CRATE = ITEMS.register("fig_crate", () -> new BlockItem(ModBlocks.FIG_CRATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> PINEAPPLE_CRATE = ITEMS.register("pineapple_crate", () -> new BlockItem(ModBlocks.PINEAPPLE_CRATE.get(), new Item.Properties()));


    // 苍白骨针的「清醒」效果：在梦境时播放粒子/音效并送回主世界
    private static void wakeFromDream(LivingEntity entity, Level level)
    {
        if (!(level instanceof ServerLevel serverLevel) || !(entity instanceof ServerPlayer serverPlayer))
        {
            return;
        }
        if (!DreamDimensionHelper.isDreamDimension(level))
        {
            return;
        }

        // 标记玩家刚醒来，避免传送后立刻误触发现实分支的冻结
        RECENT_WOKEN_PLAYERS.add(serverPlayer.getUUID());

        serverLevel.sendParticles(ModParticleTypes.DUST_0_PARTICLE.get(),
                serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(),
                64, 0.1, 1.0, 0.1, 0.2);
        level.playSound(null, BlockPos.containing(serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ()),
                ModSounds.AWAKE.get(), SoundSource.NEUTRAL, 0.5F, 1.0F);

        scheduleDelayed(() -> {
            teleportToOverworld(serverLevel, serverPlayer);
            serverPlayer.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 100, 0));
        });
    }

    private static void teleportToOverworld(ServerLevel serverLevel, ServerPlayer serverPlayer)
    {
        ResourceKey<Level> overworld = Level.OVERWORLD;
        ServerLevel target = serverPlayer.server.getLevel(overworld);
        if (target == null)
        {
            return;
        }

        // 先确定最终落点：玩家重生点（床），否则主世界出生点
        BlockPos respawn = serverPlayer.getRespawnPosition();
        double x, y, z;
        if (serverPlayer.getRespawnDimension().equals(overworld) && respawn != null)
        {
            x = respawn.getX();
            y = respawn.getY();
            z = respawn.getZ();
        }
        else
        {
            LevelData data = target.getLevelData();
            x = data.getXSpawn();
            y = data.getYSpawn();
            z = data.getZSpawn();
        }

        // 直接一步传送到最终落点，避免「先传梦坐标再 moveTo」导致的客户端不同步
        if (!serverPlayer.level().dimension().equals(overworld))
        {
            serverPlayer.teleportTo(target, x, y, z, serverPlayer.getYRot(), serverPlayer.getXRot());
        }
        else
        {
            serverPlayer.moveTo(x, y, z);
        }
        serverPlayer.fallDistance = 0.0F;
        TeleportHelper.resendActiveEffects(serverPlayer);
        GameModeHelper.restorePreDreamGameMode(serverPlayer);
    }

    private static void freezeNearbyEntities(LivingEntity entity, Level level)
    {
        // 若玩家刚从梦境传送回来，跳过冻结
        if (RECENT_WOKEN_PLAYERS.remove(entity.getUUID()))
        {
            return;
        }
        level.getEntitiesOfClass(LivingEntity.class, entity.getBoundingBox().inflate(5.0), e -> e != entity)
                .forEach(e -> e.addEffect(new MobEffectInstance(com.pasterdream.pasterdreammod.init.ModEffects.FROZEN.get(), 100, 0)));

        // 在球形范围内瞬间生成雪花粒子
        if (level instanceof ServerLevel serverLevel)
        {
            RandomSource random = serverLevel.random;
            double centerY = entity.getY() + entity.getBbHeight() * 0.5;
            for (int i = 0; i < 120; i++)
            {
                double u = random.nextDouble() * 2.0 - 1.0;
                double theta = random.nextDouble() * Math.PI * 2.0;
                double radius = 5.0 * Math.cbrt(random.nextDouble());
                double dx = radius * Math.sqrt(1.0 - u * u) * Math.cos(theta);
                double dy = radius * u;
                double dz = radius * Math.sqrt(1.0 - u * u) * Math.sin(theta);
                serverLevel.sendParticles(ParticleTypes.SNOWFLAKE,
                        entity.getX() + dx, centerY + dy, entity.getZ() + dz,
                        1, 0.0, 0.0, 0.0, 0.0);
            }
        }
    }

    private static final Set<UUID> RECENT_WOKEN_PLAYERS = new HashSet<>();
    private static final Queue<DelayedWakeTask> DELAYED_WAKE_TASKS = new ArrayDeque<>();
    private static boolean wakeTickHandlerRegistered = false;

    private static void scheduleDelayed(Runnable runnable)
    {
        if (!wakeTickHandlerRegistered)
        {
            wakeTickHandlerRegistered = true;
            MinecraftForge.EVENT_BUS.addListener(ModItems::onServerTick);
        }
        DELAYED_WAKE_TASKS.add(new DelayedWakeTask(5, runnable));
    }

    private static void onServerTick(TickEvent.ServerTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END)
        {
            return;
        }
        Iterator<DelayedWakeTask> it = DELAYED_WAKE_TASKS.iterator();
        while (it.hasNext())
        {
            DelayedWakeTask task = it.next();
            if (--task.ticks <= 0)
            {
                task.runnable.run();
                it.remove();
            }
        }
    }

    private static final class DelayedWakeTask
    {
        int ticks;
        final Runnable runnable;

        DelayedWakeTask(int ticks, Runnable runnable)
        {
            this.ticks = ticks;
            this.runnable = runnable;
        }
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
