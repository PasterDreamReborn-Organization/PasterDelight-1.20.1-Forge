package com.garam.pasterdelight.datagen.lang;

import com.garam.pasterdelight.PasterDelight;
import com.garam.pasterdelight.init.ModBlocks;
import com.garam.pasterdelight.init.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModZhCnProvider extends LanguageProvider {
    public ModZhCnProvider(PackOutput packOutput)  {
        super(packOutput, PasterDelight.MOD_ID, "zh_cn");
    }
    @Override
    protected void addTranslations() {
        add(ModItems.TITANIUM_KNIFE.get(),"钛金刀");
        add(ModItems.COPPER_KNIFE.get(),"铜刀");

        //染梦系列刀
        add(ModItems.DYEDREAM_KNIFE.get(),"染梦合金刀");
        add(ModItems.MELT_DREAM_KNIFE.get(),"融梦水晶刀");
        add("tooltip.pasterdelight.melt_dream_knife.quick_cutting","§7▪ §9使用该刀在砧板处理菜品时，一次处理4个，潜行右键以开关该功能");
        add("tooltip.pasterdelight.melt_dream_knife.skill_name","战技：§b碎梦刺击");
        add("tooltip.pasterdelight.melt_dream_knife.desc1","§7▪ §9攻击时，击中一次实体，额外造成150%的魔法伤害");
        add("tooltip.pasterdelight.melt_dream_knife.desc2","§7▪ §9冷却：2秒");

        //风旅系列刀
        add(ModItems.CONGEAL_WIND_IRON_KNIFE.get(),"凝风铁刀");
        add("tooltip.pasterdelight.congeal_wind_iron_knife.quick_cutting","§7▪ §9使用该刀在砧板处理菜品时，一次处理8个，潜行右键以开关该功能");
        add(ModItems.FLUFFY_WIND_ALLOY_KNIFE.get(),"萦风合金刀");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.quick_cutting","§7▪ §9使用该刀在砧板处理菜品时，一次处理16个，潜行右键以开关该功能");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.skill_name","战技：§b风袭速攻");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.desc1","§7▪ §9攻击时，击中一次实体，额外造成2次伤害");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.desc2","§7▪ §9冷却：3秒");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.passive_name","被动：§b其疾如风");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.passive1","§7▪ §9该工具自带抢夺II效果，可以和附魔叠加");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.passive2","§7▪ §9攻击附带雷电伤害");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.passive3","§7▪ §9移动速度越快，挖掘速度越快，攻击伤害越高");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.passive4","§7▪ §9破坏方块或击杀生物时，掉落物会被风卷至身边");
        add("tooltip.pasterdelight.fluffy_wind_alloy_knife.custom_tip","§7§o--疾如风，徐如林，掠如火，难知如阴");

        //灯影系列刀
        add(ModItems.SHADOW_EROSION_KNIFE.get(),"影蚀刀");
        add("tooltip.pasterdelight.shadow_erosion_knife.quick_cutting","§7▪ §9使用该刀在砧板处理菜品时，一次处理8个，潜行右键以开关该功能");
        add(ModItems.SHADOW_ALLOY_KNIFE.get(),"暗影合金刀");
        add("tooltip.pasterdelight.shadow_alloy_knife.skill_name","战技：§b影袭背刺");
        add("tooltip.pasterdelight.shadow_alloy_knife.quick_cutting","§7▪ §9使用该刀在砧板处理菜品时，一次处理32个，潜行右键以开关该功能");
        add("tooltip.pasterdelight.shadow_alloy_knife.desc1","§7▪ §9攻击命中时，该次攻击造成200%伤害并视为背刺攻击");
        add("tooltip.pasterdelight.shadow_alloy_knife.desc2","§7▪ §9冷却：2秒");
        add("tooltip.pasterdelight.shadow_alloy_tool.backstabbing","§7▪ §9该武器自带背刺II效果，可以和附魔叠加");

        add("message.pasterdelight.cutting_recipe_multiplying_enable", "§a[批量砧板配方处理] 开启");
        add("message.pasterdelight.cutting_recipe_multiplying_disable", "§c[批量砧板配方处理] 关闭");

        // 食物
        add(ModItems.GLASS_CUP_OF_BARLEY_TEA.get(),"大麦茶");
        add("fluid.pasterdelight.barley_tea","大麦茶（流体）");
        add(ModItems.GLASS_CUP_OF_FIG_JUICE.get(),"无花果汁");
        add("fluid.pasterdelight.fig_juice","无花果汁（流体）");
        add(ModItems.MARTINI_GLASS_OF_AXOLOTL_SPECIAL_DRINK.get(),"美西螈特饮");
        add("fluid.pasterdelight.axolotl_special_drink","美西螈特饮（流体）");
        add("tooltip.pasterdelight.martini_glass_of_axolotl_special_drink","§7§o--不用担心，美西螈只是到杯子里洗了个蔚蓝露滴澡");
        add("effect.pasterdelight.axolotl_grace", "美西螈的恩惠");
        add("effect.pasterdelight.axolotl_grace.description", "拥有该效果时，在雨天或雷雨天提高移动速度，并提升在水中的游泳速度。");
        add(ModItems.MARTINI_GLASS_OF_DYEDREAM_SMOOTHIE.get(),"梦染冰沙");
        add("tooltip.pasterdelight.martini_glass_of_dyedream_smoothie","§7▪ §9食用后，减少玩家3秒燃烧时间。");
        add("fluid.pasterdelight.dyedream_smoothie","梦染冰沙（流体）");
        add(ModItems.MARTINI_GLASS_OF_SNOW_LOTUS_ICE_CREAM.get(),"雪莲冰淇淋");
        add("tooltip.pasterdelight.martini_glass_of_snow_lotus_ice_cream.1","§7▪ §9食用后，立刻熄灭玩家身上的火。");
        add("tooltip.pasterdelight.martini_glass_of_snow_lotus_ice_cream.2","§7▪ §9如果玩家现在在梦境，立刻将玩家送回主世界。");
        add("tooltip.pasterdelight.martini_glass_of_snow_lotus_ice_cream.3","§7▪ §9在现实食用时，冰冻5格范围内的所有生物。");
        add("fluid.pasterdelight.snow_lotus_ice_cream","雪莲冰淇淋（流体）");
        add(ModItems.SHROOMCLAW_ENERGY.get(),"蘑爪");
        add("fluid.pasterdelight.shroomclaw_energy","蘑爪（流体）");
        add("tooltip.pasterdelight.shroomclaw_energy","§7§o--释放暗影怪");
        add(ModItems.LIGHT_BALL_FLUORESCENT_SAUCE.get(),"流明荧光酱");
        add(ModItems.STEAMED_RICE_WITH_FRESH_MUSHROOMS.get(),"鲜菇炊饭");
        add(ModItems.DREAMING_LOTUS_SEED.get(),"染梦莲子");
        add(ModItems.MISTY_DREAMING_LOTUS_SEED.get(),"迷梦莲子");
        add(ModItems.CLOUD_DREAM_LOTUS_SEED_SOUP.get(),"云梦莲子汤");
        add("effect.pasterdelight.cloud_stepping", "踏云");
        add("effect.pasterdelight.cloud_stepping.description", "获得跳跃提升II的跳跃能力，免疫摔落伤害，并获得瞬身术冷却缩减。");
        add(ModItems.DYEDREAM_FRUIT_COOKIE.get(),"染梦果曲奇");
        add(ModItems.FIG_COOKIE.get(),"无花果曲奇");
        add(ModItems.DYEDREAM_FRUIT_PIE_SLICE.get(),"染梦果派切片");
        add(ModItems.DYEDREAM_FRUIT_PIE.get(),"染梦果派");
        add(ModItems.FIG_PIE_SLICE.get(),"无花果派切片");
        add(ModItems.FIG_PIE.get(),"无花果派");
        add("tooltip.pasterdelight.fig_pie","§7§o--有一丝丝粘嘴，但不失无花果的酸甜");
        add(ModItems.PINEAPPLE.get(),"凤梨");
        add(ModItems.PINEAPPLE_SUCKER.get(),"凤梨吸芽");
        add(ModItems.PINEAPPLE_WITH_WOLF_TAIL.get(),"狼尾凤梨");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail","§7§o--凤梨驱复读机，输入凤梨可走哪读哪");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_1","§e此狼初雪 · 冰，是一直喊咩咩的白狼。");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_2","§e此狼相识友人，亦皆会称其为咩咩狼。");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_3","§e1.7.10 钉子户，热衷农业相关之模组。");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_4","§e其嗜好有羊肉，咖啡与第三狼称记事。");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_5","§e尤其热衷凤梨，亦会称凤梨为金狼果。");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_6","§e此狼目不识丁，称世间万物皆为画作。");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_7","§e记事微存强迫，自是有意使句段整齐。");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_8","§e凤梨驱复读机，输入凤梨可走哪读哪。");
        add("tooltip.pasterdelight.pineapple_with_wolf_tail.easter_egg_9","§e忌勿伸手触摸，望汝能珍爱生命可贵。");

        // 工具类方块
        add(ModBlocks.MOLTEN_GOLD_COOKING_POT.get(), "炙焰金厨锅");
        add("tooltip.pasterdelight.molten_gold_cooking_pot.1", "§7▪ §9无需热源并提升所有菜肴和饮品的烹饪速度的厨锅");
        add("tooltip.pasterdelight.molten_gold_cooking_pot.2", "§7▪ §9允许调整外部输入堆叠上限");
        add("tooltip.pasterdelight.molten_gold_cooking_pot.3", "§7§o--炙手可热");
        add("tooltip.pasterdelight.限制外部输入堆叠上限为1", "限制外部输入堆叠上限为1");
        add("tooltip.pasterdelight.不限制外部输入堆叠上限", "不限制外部输入堆叠上限");

        add(ModBlocks.MOLTEN_GOLD_SKILLET.get(), "炙焰金煎锅");
        add("tooltip.pasterdelight.molten_gold_skillet.1", "§7▪ §9无需热源的煎锅，可使用外部物流输入原材料");
        add("tooltip.pasterdelight.molten_gold_skillet.2", "§7▪ §9生成的产物不会以掉落物的形式调出来，而是仍然留在煎锅中，右键以取出");
        add("tooltip.pasterdelight.molten_gold_skillet.3", "§7▪ §9下方有容器时，自动将煎锅输出物放入其中");
        add("tooltip.pasterdelight.molten_gold_skillet.4", "§7▪ §9击中实体时施加燃烧效果，当实体在燃烧时，造成20%额外伤害");
        add("tooltip.pasterdelight.molten_gold_skillet.5", "§7§o--左手一个锟斤拷，右手直呼烫烫烫");

        add(ModBlocks.DYEDREAM_ALLOY_SKILLET.get(), "染梦合金煎锅");
        add("tooltip.pasterdelight.dyedream_alloy_skillet.1", "§7▪ §9可使用外部物流输入原材料的特殊煎锅");
        add("tooltip.pasterdelight.dyedream_alloy_skillet.2", "§7▪ §9生成的产物不会以掉落物的形式调出来，而是仍然留在煎锅中，右键以取出");
        add("tooltip.pasterdelight.dyedream_alloy_skillet.3", "§7▪ §9下方有容器时，自动将煎锅输出物放入其中");
        add("tooltip.pasterdelight.dyedream_alloy_skillet.4", "§7▪ §9处于烹饪状态时，为周围玩家回复理智");
        add("tooltip.pasterdelight.dyedream_alloy_skillet.5", "§7§o--已申请专利，专利号PDX X XXX，保留所有权利");

        add(ModBlocks.DYEDREAM_CABINET.get(), "染梦木橱柜");
        add(ModBlocks.SLUMBER_PALM_CABINET.get(), "眠椰木橱柜");
        add(ModBlocks.SHADOW_CABINET.get(), "阴影木橱柜");
        add(ModBlocks.WIND_MOOR_CABINET.get(), "风泊木橱柜");

        add(ModBlocks.DYEDREAM_FRUIT_CRATE.get(), "箱装染梦果");
        add(ModBlocks.FIG_CRATE.get(), "箱装无花果");
        add(ModBlocks.PINEAPPLE_CRATE.get(), "箱装凤梨");

        //创造模式物品栏
        add("itemGroup.pasterdelight.creative_mode_tab","帕斯特乐事");
    }
}
