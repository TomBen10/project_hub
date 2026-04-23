package me.tom.how_to_make_each_items.datagen;

import me.tom.how_to_make_each_items.How_to_make_each_items;
import me.tom.how_to_make_each_items.block.ModBlocks;
import me.tom.how_to_make_each_items.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, How_to_make_each_items.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.ALEXANDRITE_BLOCK.get())
                .add(ModBlocks.RAW_ALEXANDRITE_BLOCK.get())
                .add(ModBlocks.ALEXANDRITE_ORE.get())
                .add(ModBlocks.ALEXANDRITE_DEEPSLATE_ORE.get())
                .add(ModBlocks.MAGIC_BLOCK.get());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.ALEXANDRITE_DEEPSLATE_ORE.get());

        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.RAW_ALEXANDRITE_BLOCK.get());

        tag(BlockTags.FENCES).add(ModBlocks.ALEXANDRITE_FENCE.get());
        tag(BlockTags.FENCE_GATES).add(ModBlocks.ALEXANDRITE_FENCE_GATE.get());
        tag(BlockTags.WALLS).add(ModBlocks.ALEXANDRITE_WALL.get());

        tag(ModTags.Blocks.NEEDS_ALEXANDRITE_TOOL)
                .add(ModBlocks.RAW_ALEXANDRITE_BLOCK.get())
                .add(Blocks.OBSIDIAN)
                .addTag(BlockTags.NEEDS_IRON_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_ALEXANDRITE_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_IRON_TOOL)
                .remove(ModTags.Blocks.NEEDS_ALEXANDRITE_TOOL);

        tag(ModTags.Blocks.HAMMER_MINEABLE)
                .add(Blocks.NETHERRACK)

                // Ores using tags
                .addTag(BlockTags.COAL_ORES)
                .addTag(BlockTags.IRON_ORES)
                .addTag(BlockTags.COPPER_ORES)
                .addTag(BlockTags.GOLD_ORES)
                .addTag(BlockTags.REDSTONE_ORES)
                .addTag(BlockTags.EMERALD_ORES)
                .addTag(BlockTags.LAPIS_ORES)
                .addTag(BlockTags.DIAMOND_ORES)
                .add(Blocks.NETHER_QUARTZ_ORE)
                .add(Blocks.ANCIENT_DEBRIS)

                // Basic stone
                .add(Blocks.STONE)
                .add(Blocks.COBBLESTONE)
                .add(Blocks.MOSSY_COBBLESTONE)
                .add(Blocks.GRANITE)
                .add(Blocks.POLISHED_GRANITE)
                .add(Blocks.DIORITE)
                .add(Blocks.POLISHED_DIORITE)
                .add(Blocks.ANDESITE)
                .add(Blocks.POLISHED_ANDESITE)
                .add(Blocks.DEEPSLATE)
                .add(Blocks.COBBLED_DEEPSLATE)
                .add(Blocks.POLISHED_DEEPSLATE)
                .add(Blocks.TUFF)
                .add(Blocks.POLISHED_TUFF)

                // Prismarine
                .add(Blocks.PRISMARINE)
                .add(Blocks.PRISMARINE_BRICKS)
                .add(Blocks.DARK_PRISMARINE)

                // End Stone
                .add(Blocks.END_STONE)

                // Ice
                .add(Blocks.ICE)
                .add(Blocks.PACKED_ICE)
                .add(Blocks.BLUE_ICE)
                .add(Blocks.FROSTED_ICE)

                // Obsidian
                .add(Blocks.OBSIDIAN)

                // Blackstone variants
                .add(Blocks.BLACKSTONE)
                .add(Blocks.POLISHED_BLACKSTONE)
                .add(Blocks.POLISHED_BLACKSTONE_BRICKS)
                .add(Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS)
                .add(Blocks.CHISELED_POLISHED_BLACKSTONE)
                .add(Blocks.GILDED_BLACKSTONE)

                // Basalt variants
                .add(Blocks.BASALT)
                .add(Blocks.POLISHED_BASALT)
                .add(Blocks.SMOOTH_BASALT)

                // Sandstone variants
                .add(Blocks.SANDSTONE)
                .add(Blocks.CUT_SANDSTONE)
                .add(Blocks.CHISELED_SANDSTONE)
                .add(Blocks.SMOOTH_SANDSTONE)
                .add(Blocks.RED_SANDSTONE)
                .add(Blocks.CUT_RED_SANDSTONE)
                .add(Blocks.CHISELED_RED_SANDSTONE)
                .add(Blocks.SMOOTH_RED_SANDSTONE)

                // mod block
                .add(ModBlocks.ALEXANDRITE_ORE.get())
                .add(ModBlocks.ALEXANDRITE_DEEPSLATE_ORE.get());

        tag(ModTags.Blocks.EXCAVATOR_MINEABLE)
                // All vanilla shovel-mineable blocks
                .addTag(BlockTags.MINEABLE_WITH_SHOVEL)

                // Additional blocks that make sense for excavator
                .add(Blocks.CLAY)
                .add(Blocks.SOUL_SAND)
                .add(Blocks.SOUL_SOIL)
                .add(Blocks.MUD)
                .add(Blocks.MUDDY_MANGROVE_ROOTS)
                .add(Blocks.PACKED_MUD)

                // Path blocks (can be dug up)
                .add(Blocks.DIRT_PATH)

                // Snow layers (shovel clears snow)
                .add(Blocks.SNOW)
                .add(Blocks.SNOW_BLOCK);

                // mod block
    }
}
