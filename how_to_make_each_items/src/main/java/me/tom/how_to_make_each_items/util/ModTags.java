package me.tom.how_to_make_each_items.util;

import me.tom.how_to_make_each_items.How_to_make_each_items;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> NEEDS_ALEXANDRITE_TOOL = createTag("needs_alexandrite_tool");
        public static final TagKey<Block> INCORRECT_FOR_ALEXANDRITE_TOOL = createTag("incorrect_for_alexandrite_tool");
        public static final TagKey<Block> HAMMER_MINEABLE = createTag("hammer_mineable");
        public static final TagKey<Block> EXCAVATOR_MINEABLE = createTag("excavator_mineable");

        //project_hub start
        public static final TagKey<Block> NEEDS_DIVINE_TOOL = createTag("needs_divine_tool");
        public static final TagKey<Block> INCORRECT_FOR_DIVINE_TOOL = createTag("incorrect_for_divine_tool");
        //project_hub end

        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(How_to_make_each_items.MOD_ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> TRANSFORMABLE_ITEMS = createTag("transformable_items");

        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(How_to_make_each_items.MOD_ID, name));
        }
    }
}