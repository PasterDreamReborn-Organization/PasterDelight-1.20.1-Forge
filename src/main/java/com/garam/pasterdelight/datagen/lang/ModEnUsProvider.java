package com.garam.pasterdelight.datagen.lang;

import com.garam.pasterdelight.PasterDelight;
import com.garam.pasterdelight.init.ModBlocks;
import com.garam.pasterdelight.init.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModEnUsProvider extends LanguageProvider {
    public ModEnUsProvider(PackOutput packOutput)  {
        super(packOutput, PasterDelight.MOD_ID, "en_us");
    }
    @Override
    protected void addTranslations() {
        add(ModItems.TITANIUM_KNIFE.get(),"Titanium Knife");
        add(ModItems.COPPER_KNIFE.get(),"Copper Knife");

        // Dyedream Knife
        add(ModItems.DYEDREAM_KNIFE.get(),"Dyedream Knife");
        add(ModItems.MELT_DREAM_KNIFE.get(),"Melt Dream Knife");
        add("tooltip.pasterdelight.melt_dream_knife.quick_cutting","§7▪ §9When using this knife to prep food on the cutting board, handle 16 at a time. Sneak and right-click to toggle this feature");
        add("tooltip.pasterdelight.melt_dream_knife.skill_name","Combat Art: §bFragdream Strike");
        add("tooltip.pasterdelight.melt_dream_knife.desc1","§7▪ §9When attacking, hitting a target once deals an additional 150% magic damage");
        add("tooltip.pasterdelight.melt_dream_knife.desc2","§7▪ §9Cooldown: 2s");

        // Wind Journey Knife
        add(ModItems.CONGEAL_WIND_IRON_KNIFE.get(),"Congeal Wind Iron Knife");
        add("tooltip.pasterdelight.congeal_wind_iron_knife.quick_cutting","§7▪ §9When using this knife to prep food on the cutting board, handle 8 at a time. Sneak and right-click to toggle this feature");
        add(ModItems.FLUFFY_WIND_ALLOY_KNIFE.get(),"Fluffy Wind Alloy Knife");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.quick_cutting","§7▪ §9When using this knife to prep food on the cutting board, handle 16 at a time. Sneak and right-click to toggle this feature");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.skill_name","Combat Art:§bWind Assault");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.desc1","§7▪ §9When attacking, hitting a target once deals damage two additional times");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.desc2","§7▪ §9Cooldown: 3s");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.passive_name","Passive:§bSwift as the wind");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.passive1","§7▪ §9This tool comes with Looting II built-in and can stack with enchantments");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.passive2","§7▪ §9Attacks deal additional lightning damage");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.passive3","§7▪ §9The faster you move, the faster you mine and the higher your attack damage");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.passive4","§7▪ §9Drops from broken blocks or killed mobs are swept to you by the wind");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.custom_tip","§7§o--Swift as the wind, orderly as the forest, fierce as fire, unfathomable as darkness.");

        // Lamp Shadow Knife
        add(ModItems.SHADOW_EROSION_KNIFE.get(),"Shadow Erosion Knife");
        add("tooltip.pasterdelight.shadow_erosion_knife.quick_cutting","§7▪ §9When using this knife to prep food on the cutting board, handle 8 at a time. Sneak and right-click to toggle this feature");

        add(ModItems.SHADOW_ALLOY_KNIFE.get(),"Shadow Alloy Knife");
        add("tooltip.pasterdelight.shadow_alloy_knife.quick_cutting","§7▪ §9When using this knife to prep food on the cutting board, handle 32 at a time. Sneak and right-click to toggle this feature");
        add("tooltip.pasterdelight.shadow_alloy_knife.skill_name","Combat Art: §bShadow Raid Backstab");
        add("tooltip.pasterdelight.shadow_alloy_knife.desc1","§7▪ §9On hit, the attack deals 200% damage and counts as a backstab attack");
        add("tooltip.pasterdelight.shadow_alloy_knife.desc2","§7▪ §9Cooldown: 2s");
        add("tooltip.pasterdelight.shadow_alloy_tool.backstabbing","§7▪ §9This weapon comes with Backstab II and can stack with enchantments");

        add("tooltip.pasterdelight.multi_cut_enabled","§a[Quick Cutting] Feature: On");
        add("tooltip.pasterdelight.multi_cut_disabled","§c[Quick Cutting] Feature: Off");

        add("message.pasterdelight.cutting_recipe_multiplying_enable", "§a[Cutting Recipe Multiplying] Enable");
        add("message.pasterdelight.cutting_recipe_multiplying_disable", "§c[Cutting Recipe Multiplying] Disable");

        add(ModItems.GLASS_CUP_OF_BARLEY_TEA.get(),"Glass Cup of Barley Tea");
        add("fluid.pasterdelight.barley_tea","Barley Tea (fluid)");
        add(ModItems.GLASS_CUP_OF_FIG_JUICE.get(),"Glass Cup Of Fig Juice");
        add("fluid.pasterdelight.fig_juice","Glass Cup Of Fig Juice (fluid)");
        add(ModItems.MARTINI_GLASS_OF_AXOLOTL_SPECIAL_DRINK.get(),"Martini Glass Of Axolotl Special Drink");
        add("fluid.pasterdelight.axolotl_special_drink","Axolotl Special Drink (fluid)");
        add("tooltip.pasterdelight.martini_glass_of_axolotl_special_drink","§7§o--Don't worry, the axolotl just took a little Blue Dew bath in the cup");
        add("effect.pasterdelight.axolotl_grace", "Axolotl's Grace");
        add("effect.pasterdelight.axolotl_grace.description", "While this effect is active, increases movement speed in rain or thunderstorms, and boosts swimming speed in water.");

        add(ModItems.MARTINI_GLASS_OF_DYEDREAM_SMOOTHIE.get(),"Martini Glass Of Dyedream Smoothie");
        add("tooltip.pasterdelight.martini_glass_of_dyedream_smoothie","§7▪ §9After eating, reduces the player's burning time by 3 seconds.");
        add("fluid.pasterdelight.dyedream_smoothie","Dyedream Smoothie (fluid)");
        add(ModItems.MARTINI_GLASS_OF_SNOW_LOTUS_ICE_CREAM.get(),"Martini Glass Of Snow Lotus Ice Cream");
        add("tooltip.pasterdelight.martini_glass_of_snow_lotus_ice_cream.1","§7▪ §9After eating, immediately extinguishes any fire on the player.");
        add("tooltip.pasterdelight.martini_glass_of_snow_lotus_ice_cream.2","§7▪ §9If the player is currently in the dream world, immediately sends them back to the Overworld.");
        add("tooltip.pasterdelight.martini_glass_of_snow_lotus_ice_cream.3","§7▪ §9When eaten in reality, freezes all mobs within a 5-block range.");
        add("fluid.pasterdelight.snow_lotus_ice_cream","Snow Lotus Ice Cream (fluid)");
        add(ModItems.SHROOMCLAW_ENERGY.get(),"Shroomclaw Energy");
        add("fluid.pasterdelight.shroomclaw_energy","Shroomclaw Energy (fluid)");
        add("tooltip.pasterdelight.shroomclaw_energy","§7§o--Unleash the Shadow Monster");
        add(ModItems.LIGHT_BALL_FLUORESCENT_SAUCE.get(),"Light Ball Fluorescent Sauce");
        add(ModItems.STEAMED_RICE_WITH_FRESH_MUSHROOMS.get(),"Steamed Rice With Fresh Mushrooms");
        add(ModItems.DREAMING_LOTUS_SEED.get(),"Dreaming Lotus Seed");
        add(ModItems.MISTY_DREAMING_LOTUS_SEED.get(),"Misty Dreaming Lotus Seed");
        add(ModItems.CLOUD_DREAM_LOTUS_SEED_SOUP.get(),"Cloud Dream Lotus Seed Soup");
        add("effect.pasterdelight.cloud_stepping", "Cloud Stepping");
        add("effect.pasterdelight.cloud_stepping.description", "Grant Jump Boost II, immunity to fall damage, and gain Blink cooldown reduction.");
        add(ModItems.DYEDREAM_FRUIT_COOKIE.get(),"Dyedream Fruit Cookie");
        add(ModItems.FIG_COOKIE.get(),"Fig Cookie");
        add(ModItems.DYEDREAM_FRUIT_PIE_SLICE.get(),"Dyedream Fruit Pie Slice");
        add(ModItems.DYEDREAM_FRUIT_PIE.get(),"Dyedream Fruit Pie");
        add(ModItems.FIG_PIE_SLICE.get(),"Fig Pie Slice");
        add(ModItems.FIG_PIE.get(),"Fig Pie");
        add("tooltip.pasterdelight.fig_pie","§7§o--It's a bit sticky, but still has the sweet and tangy taste of figs");
        add(ModItems.PINEAPPLE.get(),"Pineapple");
        add(ModItems.PINEAPPLE_SUCKER.get(),"Pineapple Sucker");
        add(ModItems.PINEAPPLE_WITH_WOLF_TAIL.get(),"Pineapple With Wolf Tail");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail","§7§o--Pineapple repeater, type 'pineapple' and it will read whatever you walk");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_1","§eThis wolf is called Amaruq Illaujaq, is a white wolf that keeps saying 'baa baa'.");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_2","§eThis wolf's friends, who know him personally, all also call him 'Baa Baa Wolf.'");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_3","§e1.7.10 Blockheads, enthusiastic about agriculture-related mods.");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_4","§eIts hobbies include mutton, coffee, and keeping records as 'Third Wolf'.");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_5","§eEspecially fond of pineapples, also calls them golden wolf fruit.");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_6","§eThis wolf can't read a single word, yet calls everything in the world a painting.");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_7","§eNotes are kept somewhat forcibly, obviously intending to make the sentences and paragraphs neat.");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_8","§ePineapple repeater, type 'pineapple' and it will read whatever you walk.");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_9","§eAvoid reaching out to touch it; hope you can cherish the preciousness of life.");

        add(ModBlocks.MOLTEN_GOLD_COOKING_POT.get(), "Molten Gold Cooking Pot");
        add("tooltip.pasterdelight.molten_gold_cooking_pot.1", "§7▪ §9A cooking pot that doesn’t need a heat source and speeds up the cooking of all meals and drinks.");
        add("tooltip.pasterdelight.molten_gold_cooking_pot.2", "§7▪ §9Allow adjusting the external input stack limit.");
        add("tooltip.pasterdelight.molten_gold_cooking_pot.3", "§7§o--Too hot to handle.");
        add("tooltip.pasterdelight.限制外部输入堆叠上限为1", "Limit External Input Stack Size To 1");
        add("tooltip.pasterdelight.不限制外部输入堆叠上限", "Unlimit External Input Stack Size");

        add(ModBlocks.MOLTEN_GOLD_SKILLET.get(), "Molten Gold Skillet");
        add("tooltip.pasterdelight.molten_gold_skillet.1", "§7▪ §9Skillet pan that doesn’t need heat, you can use external logistics to input raw materials");
        add("tooltip.pasterdelight.molten_gold_skillet.2", "§7▪ §9The generated product won't come out as a drop; it will stay in the pan. Right-click to take it out");
        add("tooltip.pasterdelight.molten_gold_skillet.3", "§7▪ §9When there's a container below, automatically put the skillet pan's output into it");
        add("tooltip.pasterdelight.molten_gold_skillet.4", "§7▪ §9Applies a burning effect when hitting an entity, dealing 20% extra damage while the entity is on fire");
        add("tooltip.pasterdelight.molten_gold_skillet.5", "§7§o--A \"Kun Jin Kao\" in my left hand, a \"0xCC 0xCC 0xCC\" in my right");

        add(ModBlocks.DYEDREAM_ALLOY_SKILLET.get(), "Dyedream Alloy Skillet");
        add("tooltip.pasterdelight.dyedream_alloy_skillet.1", "§7▪ §9A special skillet that lets you input raw materials via external logistics.");
        add("tooltip.pasterdelight.dyedream_alloy_skillet.2", "§7▪ §9The generated product won't come out as a drop; it will stay in the skillet. Right-click to take it out.");
        add("tooltip.pasterdelight.dyedream_alloy_skillet.3", "§7▪ §9When there's a container below, automatically put the skillet's output into it.");
        add("tooltip.pasterdelight.dyedream_alloy_skillet.4", "§7▪ §9While cooking, restores sanity to nearby players.");
        add("tooltip.pasterdelight.dyedream_alloy_skillet.5", "§7§o--Patent pending, patent no. PD XXXX X XXXXXX, all rights reserved");

        add(ModBlocks.DYEDREAM_CABINET.get(), "Dyedream Cabinet");
        add(ModBlocks.SLUMBER_PALM_CABINET.get(), "Slumber Palm Cabinet");
        add(ModBlocks.SHADOW_CABINET.get(), "Shadow Cabinet");
        add(ModBlocks.WIND_MOOR_CABINET.get(), "Wind Moor Cabinet");

        add(ModBlocks.DYEDREAM_FRUIT_CRATE.get(), "Dyedream Fruit Crate");
        add(ModBlocks.FIG_CRATE.get(), "Fig Crate");
        add(ModBlocks.PINEAPPLE_CRATE.get(), "Pineapple Crate");

        add("itemGroup.pasterdelight.creative_mode_tab","PasterDelight");

    }
}
