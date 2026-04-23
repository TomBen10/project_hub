package me.tom.how_to_make_each_items.event;

import me.tom.how_to_make_each_items.How_to_make_each_items;
import me.tom.how_to_make_each_items.item.custom.HammerItem;
import me.tom.how_to_make_each_items.item.custom.ExcavatorItem;
import me.tom.how_to_make_each_items.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Mod.EventBusSubscriber(modid = How_to_make_each_items.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModEvents {
    private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();

    @SubscribeEvent
    public static void onAreaToolUsage(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        ItemStack mainHandItem = player.getMainHandItem();

        // Handle Hammer
        if (mainHandItem.getItem() instanceof HammerItem hammer && player instanceof ServerPlayer serverPlayer) {
            handleToolUsage(event, hammer, serverPlayer, mainHandItem, ModTags.Blocks.HAMMER_MINEABLE);
        }
        // Handle Excavator
        else if (mainHandItem.getItem() instanceof ExcavatorItem excavator && player instanceof ServerPlayer serverPlayer) {
            handleToolUsage(event, excavator, serverPlayer, mainHandItem, ModTags.Blocks.EXCAVATOR_MINEABLE);
        }
    }

    private static void handleToolUsage(BlockEvent.BreakEvent event, Object tool, ServerPlayer serverPlayer,
                                        ItemStack mainHandItem, net.minecraft.tags.TagKey<net.minecraft.world.level.block.Block> mineableTag) {
        BlockPos initialBlockPos = event.getPos();
        BlockState initialBlockState = event.getState();

        // Check if this position is already being processed
        if(HARVESTED_BLOCKS.contains(initialBlockPos)) {
            return;
        }

        // Check if tool can mine the initial block
        boolean canMineInitial = false;
        if (tool instanceof HammerItem hammer) {
            canMineInitial = hammer.isCorrectToolForDrops(mainHandItem, initialBlockState);
        } else if (tool instanceof ExcavatorItem excavator) {
            canMineInitial = excavator.isCorrectToolForDrops(mainHandItem, initialBlockState);
        }

        if (!canMineInitial) {
            return; // Tool can't mine the initial block
        }

        // Check if the initial block is mineable with this tool's tag
        if (!initialBlockState.is(mineableTag)) {
            return;
        }

        // Store original block type
        var originalBlock = initialBlockState.getBlock();

        // Get the pattern range from the tool
        int range = 0;
        List<BlockPos> positions;

        if (tool instanceof HammerItem hammer) {
            range = hammer.getPatternRange();
            positions = HammerItem.getBlocksToBeDestroyed(range, initialBlockPos, serverPlayer);
        } else if (tool instanceof ExcavatorItem excavator) {
            range = excavator.getPatternRange();
            positions = ExcavatorItem.getBlocksToBeDestroyed(range, initialBlockPos, serverPlayer);
        } else {
            return;
        }

        int blocksBroken = 0;

        for(BlockPos pos : positions) {
            // Skip the center block (it's being broken by the event)
            if(pos.equals(initialBlockPos)) {
                continue;
            }

            // Check if this position is already being processed
            if(HARVESTED_BLOCKS.contains(pos)) {
                continue;
            }

            // Get the block state at this position
            BlockState targetState = event.getLevel().getBlockState(pos);

            // CRITICAL: Check if block is the SAME TYPE as the original
            if (targetState.getBlock() != originalBlock) {
                continue; // Skip different block types
            }

            // Check if block is mineable with this tool's tag
            if (!targetState.is(mineableTag)) {
                continue;
            }

            // Check if tool can mine this block
            boolean canMine = false;
            if (tool instanceof HammerItem hammer) {
                canMine = hammer.isCorrectToolForDrops(mainHandItem, targetState);
            } else if (tool instanceof ExcavatorItem excavator) {
                canMine = excavator.isCorrectToolForDrops(mainHandItem, targetState);
            }

            if(!canMine) {
                continue;
            }

            // Check if player can actually break this block
            if (!serverPlayer.hasCorrectToolForDrops(targetState)) {
                continue;
            }

            // Check if block is actually breakable (not bedrock, etc.)
            if (targetState.getDestroySpeed((Level) event.getLevel(), pos) < 0.0F) {
                continue;
            }

            // Process the block
            HARVESTED_BLOCKS.add(pos);

            // Use destroyBlock with dropItems = true to ensure drops
            ((Level) event.getLevel()).destroyBlock(pos, true, serverPlayer);

            HARVESTED_BLOCKS.remove(pos);
            blocksBroken++;
        }

        // Apply durability damage for extra blocks broken (if not creative)
        if (blocksBroken > 0 && !serverPlayer.isCreative()) {
            // Use the EquipmentSlot version of hurtAndBreak
            mainHandItem.hurtAndBreak(blocksBroken, serverPlayer,
                    net.minecraft.world.entity.EquipmentSlot.MAINHAND);
        }
    }
}