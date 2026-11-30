package com.garam.pasterdelight.datagen.common;

import com.garam.pasterdelight.PasterDelight;
import com.garam.pasterdelight.init.ModBlocks;
import com.garam.pasterdelight.init.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider
{
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper)
    {
        super(output, lookupProvider, PasterDelight.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider)
    {
        tag(TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("farmersdelight", "pies")))
                .add(ModBlocks.DYEDREAM_FRUIT_PIE.get())
                .add(ModBlocks.FIG_PIE.get());
        tag(TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("create", "brittle")))
                .add(ModBlocks.DYEDREAM_FRUIT_PIE.get())
                .add(ModBlocks.FIG_PIE.get());
        tag(TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("farmersdelight", "mineable/knife")))
                .add(ModBlocks.DYEDREAM_FRUIT_PIE.get())
                .add(ModBlocks.FIG_PIE.get());

        tag(TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("farmersdelight", "cabinets")))
                .add(ModBlocks.DYEDREAM_CABINET.get())
                .add(ModBlocks.SLUMBER_PALM_CABINET.get())
                .add(ModBlocks.SHADOW_CABINET.get())
                .add(ModBlocks.WIND_MOOR_CABINET.get());

        tag(TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("farmersdelight", "cabinets/wooden")))
                .add(ModBlocks.DYEDREAM_CABINET.get())
                .add(ModBlocks.SLUMBER_PALM_CABINET.get())
                .add(ModBlocks.SHADOW_CABINET.get())
                .add(ModBlocks.WIND_MOOR_CABINET.get());

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.DYEDREAM_CABINET.get())
                .add(ModBlocks.SLUMBER_PALM_CABINET.get())
                .add(ModBlocks.SHADOW_CABINET.get())
                .add(ModBlocks.WIND_MOOR_CABINET.get())
                .add(ModBlocks.DYEDREAM_FRUIT_CRATE.get())
                .add(ModBlocks.FIG_CRATE.get())
                .add(ModBlocks.PINEAPPLE_CRATE.get());

        tag(TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("farmersdelight", "cabinets")))
                .add(ModBlocks.DYEDREAM_CABINET.get())
                .add(ModBlocks.SLUMBER_PALM_CABINET.get())
                .add(ModBlocks.SHADOW_CABINET.get())
                .add(ModBlocks.WIND_MOOR_CABINET.get());

        tag(TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("forge", "storage_blocks/dyedream_fruit")))
                .add(ModBlocks.DYEDREAM_FRUIT_CRATE.get());
        tag(TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("forge", "storage_blocks/fig")))
                .add(ModBlocks.FIG_CRATE.get());
        tag(TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("forge", "storage_blocks/pineapple")))
                .add(ModBlocks.PINEAPPLE_CRATE.get());
    }
}
