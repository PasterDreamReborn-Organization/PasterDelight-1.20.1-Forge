package com.garam.pasterdelight.init;

import com.garam.pasterdelight.PasterDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PasterDelight.MOD_ID);

    public static final RegistryObject<CreativeModeTab> PASTERDELIGHT_TAB = CREATIVE_MODE_TABS.register("pasterdream_food_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.pasterdelight.creative_mode_tab"))
                    .icon(() -> new ItemStack(ModBlocks.MOLTEN_GOLD_COOKING_POT.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.PINEAPPLE.get());
                        output.accept(ModItems.PINEAPPLE_WITH_WOLF_TAIL.get());
                        output.accept(ModItems.PINEAPPLE_SUCKER.get());
                        output.accept(ModItems.GLASS_CUP_OF_BARLEY_TEA.get());
                        output.accept(ModItems.GLASS_CUP_OF_FIG_JUICE.get());
                        output.accept(ModItems.SHROOMCLAW_ENERGY.get());
                        output.accept(ModItems.MARTINI_GLASS_OF_AXOLOTL_SPECIAL_DRINK.get());
                        output.accept(ModItems.MARTINI_GLASS_OF_DYEDREAM_SMOOTHIE.get());
                        output.accept(ModItems.MARTINI_GLASS_OF_SNOW_LOTUS_ICE_CREAM.get());
                        output.accept(ModItems.LIGHT_BALL_FLUORESCENT_SAUCE.get());
                        output.accept(ModItems.STEAMED_RICE_WITH_FRESH_MUSHROOMS.get());
                        output.accept(ModItems.DREAMING_LOTUS_SEED.get());
                        output.accept(ModItems.MISTY_DREAMING_LOTUS_SEED.get());
                        output.accept(ModItems.CLOUD_DREAM_LOTUS_SEED_SOUP.get());
                        output.accept(ModItems.DYEDREAM_FRUIT_COOKIE.get());
                        output.accept(ModItems.FIG_COOKIE.get());
                        output.accept(ModItems.DYEDREAM_FRUIT_PIE_SLICE.get());
                        output.accept(ModItems.FIG_PIE_SLICE.get());
                        output.accept(ModItems.DYEDREAM_FRUIT_PIE.get());
                        output.accept(ModItems.FIG_PIE.get());

                        output.accept(ModBlocks.MOLTEN_GOLD_COOKING_POT.get());
                        output.accept(ModBlocks.MOLTEN_GOLD_SKILLET.get());
                        output.accept(ModBlocks.DYEDREAM_ALLOY_SKILLET.get());

                        output.accept(ModItems.COPPER_KNIFE.get());
                        output.accept(ModItems.TITANIUM_KNIFE.get());
                        output.accept(ModItems.DYEDREAM_KNIFE.get());
                        output.accept(ModItems.MELT_DREAM_KNIFE.get());
                        output.accept(ModItems.CONGEAL_WIND_IRON_KNIFE.get());
                        output.accept(ModItems.FLUFFY_WIND_ALLOY_KNIFE.get());
                        output.accept(ModItems.SHADOW_EROSION_KNIFE.get());
                        output.accept(ModItems.SHADOW_ALLOY_KNIFE.get());

                        output.accept(ModBlocks.DYEDREAM_CABINET.get());
                        output.accept(ModBlocks.SLUMBER_PALM_CABINET.get());
                        output.accept(ModBlocks.SHADOW_CABINET.get());
                        output.accept(ModBlocks.WIND_MOOR_CABINET.get());

                        output.accept(ModBlocks.DYEDREAM_FRUIT_CRATE.get());
                        output.accept(ModBlocks.FIG_CRATE.get());
                        output.accept(ModBlocks.PINEAPPLE_CRATE.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
