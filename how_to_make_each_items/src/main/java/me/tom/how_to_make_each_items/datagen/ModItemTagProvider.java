package me.tom.how_to_make_each_items.datagen;

import me.tom.how_to_make_each_items.How_to_make_each_items;
import me.tom.how_to_make_each_items.item.Moditems;
import me.tom.how_to_make_each_items.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> completableFuture,
                              CompletableFuture<TagLookup<Block>> lookupCompletableFuture, @Nullable ExistingFileHelper existingFileHelper) {
        super(packOutput, completableFuture, lookupCompletableFuture, How_to_make_each_items.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        tag(ModTags.Items.TRANSFORMABLE_ITEMS)
                .add(Moditems.ALEXANDRITE.get())
                .add(Moditems.RAW_ALEXANDRITE.get())
                .add(Items.COAL)
                .add(Items.STICK)
                .add(Items.COMPASS)
                .add(Items.DIAMOND_SHOVEL);

        tag(ItemTags.TRIMMABLE_ARMOR)
                .add(Moditems.ALEXANDRITE_HELMET.get())
                .add(Moditems.ALEXANDRITE_CHESTPLATE.get())
                .add(Moditems.ALEXANDRITE_LEGGINGS.get())
                .add(Moditems.ALEXANDRITE_BOOTS.get());
    }
}
