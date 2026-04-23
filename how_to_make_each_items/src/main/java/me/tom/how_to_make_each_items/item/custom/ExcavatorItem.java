package me.tom.how_to_make_each_items.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public class ExcavatorItem extends DiggerItem {
    public ExcavatorItem(Tier pTier, Properties pProperties) {
        super(pTier, BlockTags.MINEABLE_WITH_SHOVEL, pProperties); // Shovel-mineable instead of pickaxe
    }

    // Static method for the event to use
    public static List<BlockPos> getBlocksToBeDestroyed(int range, BlockPos initialBlockPos, ServerPlayer player) {
        List<BlockPos> positions = new ArrayList<>();

        // Get the direction player is looking
        BlockHitResult traceResult = player.level().clip(new ClipContext(
                player.getEyePosition(1f),
                player.getEyePosition(1f).add(player.getViewVector(1f).scale(6f)),
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                player
        ));

        if(traceResult.getType() == HitResult.Type.MISS) {
            return positions;
        }

        Direction face = traceResult.getDirection();

        // Convert range to pattern type
        int patternType = getPatternTypeFromRange(range);

        return getBlocksToBeDestroyed(initialBlockPos, face, patternType);
    }

    // Helper to convert range to pattern type
    private static int getPatternTypeFromRange(int range) {
        switch(range) {
            case 0: return 0; // Single block
            case 1: return 1; // Small cross
            case 2: return 2; // 3x3
            case 3: return 3; // Diamond
            case 4: return 4; // 5x5
            case 5: return 5; // 5x5x2
            default: return 0;
        }
    }

    // Get pattern type based on tier
    public int getPatternRange() {
        Tier tier = this.getTier();
        if (tier == net.minecraft.world.item.Tiers.WOOD) return 0;      // Single block
        if (tier == net.minecraft.world.item.Tiers.STONE) return 1;     // Small cross (5 blocks)
        if (tier == net.minecraft.world.item.Tiers.IRON) return 2;      // 3x3 square (9 blocks)
        if (tier == net.minecraft.world.item.Tiers.GOLD) return 2;      // 3x3 square (9 blocks, but fast)
        if (tier == net.minecraft.world.item.Tiers.DIAMOND) return 3;   // Diamond shape (13 blocks)
        if (tier == net.minecraft.world.item.Tiers.NETHERITE) return 4; // 5x5 square (25 blocks)
        if (tier == me.tom.how_to_make_each_items.item.ModToolTiers.ALEXANDRITE) return 5; // 5x5x2 (50 blocks)
        return 0;
    }

    // Pattern generation methods (same as hammer)
    private static List<BlockPos> getBlocksToBeDestroyed(BlockPos initialBlockPos, Direction face, int patternType) {
        List<BlockPos> positions = new ArrayList<>();

        switch (patternType) {
            case 0: // Wood - Single block (1x1)
                positions.add(initialBlockPos);
                break;

            case 1: // Stone - Small cross (5 blocks)
                positions.addAll(getCrossPattern(initialBlockPos, face));
                break;

            case 2: // Iron/Gold - 3x3 square (9 blocks)
                positions.addAll(getSquarePattern(initialBlockPos, face, 1));
                break;

            case 3: // Diamond - Diamond shape (13 blocks)
                positions.addAll(getDiamondPattern(initialBlockPos, face, 2));
                break;

            case 4: // Netherite - 5x5 square (25 blocks)
                positions.addAll(getSquarePattern(initialBlockPos, face, 2));
                break;

            case 5: // Alexandrite - 5x5x2 (50 blocks)
                positions.addAll(get5x5x2Pattern(initialBlockPos, face));
                break;
        }

        return positions;
    }

    // Pattern 1: Small cross (5 blocks)
    private static List<BlockPos> getCrossPattern(BlockPos center, Direction face) {
        List<BlockPos> positions = new ArrayList<>();

        positions.add(center);

        if (face == Direction.DOWN || face == Direction.UP) {
            positions.add(center.offset(1, 0, 0));
            positions.add(center.offset(-1, 0, 0));
            positions.add(center.offset(0, 0, 1));
            positions.add(center.offset(0, 0, -1));
        } else if (face == Direction.NORTH || face == Direction.SOUTH) {
            positions.add(center.offset(1, 0, 0));
            positions.add(center.offset(-1, 0, 0));
            positions.add(center.offset(0, 1, 0));
            positions.add(center.offset(0, -1, 0));
        } else {
            positions.add(center.offset(0, 1, 0));
            positions.add(center.offset(0, -1, 0));
            positions.add(center.offset(0, 0, 1));
            positions.add(center.offset(0, 0, -1));
        }

        return positions;
    }

    // Pattern 2 & 4: Square (3x3 or 5x5)
    private static List<BlockPos> getSquarePattern(BlockPos center, Direction face, int range) {
        List<BlockPos> positions = new ArrayList<>();

        if (face == Direction.DOWN || face == Direction.UP) {
            for (int x = -range; x <= range; x++) {
                for (int z = -range; z <= range; z++) {
                    positions.add(center.offset(x, 0, z));
                }
            }
        } else if (face == Direction.NORTH || face == Direction.SOUTH) {
            for (int x = -range; x <= range; x++) {
                for (int y = -range; y <= range; y++) {
                    positions.add(center.offset(x, y, 0));
                }
            }
        } else {
            for (int z = -range; z <= range; z++) {
                for (int y = -range; y <= range; y++) {
                    positions.add(center.offset(0, y, z));
                }
            }
        }

        return positions;
    }

    // Pattern 3: Diamond shape (size 2 = 13 blocks)
    private static List<BlockPos> getDiamondPattern(BlockPos center, Direction face, int size) {
        List<BlockPos> positions = new ArrayList<>();

        if (face == Direction.DOWN || face == Direction.UP) {
            for (int x = -size; x <= size; x++) {
                for (int z = -size; z <= size; z++) {
                    if (Math.abs(x) + Math.abs(z) <= size) {
                        positions.add(center.offset(x, 0, z));
                    }
                }
            }
        } else if (face == Direction.NORTH || face == Direction.SOUTH) {
            for (int x = -size; x <= size; x++) {
                for (int y = -size; y <= size; y++) {
                    if (Math.abs(x) + Math.abs(y) <= size) {
                        positions.add(center.offset(x, y, 0));
                    }
                }
            }
        } else {
            for (int z = -size; z <= size; z++) {
                for (int y = -size; y <= size; y++) {
                    if (Math.abs(z) + Math.abs(y) <= size) {
                        positions.add(center.offset(0, y, z));
                    }
                }
            }
        }

        return positions;
    }

    // Pattern 5: Alexandrite - 5x5x2 (50 blocks)
    private static List<BlockPos> get5x5x2Pattern(BlockPos surfaceCenter, Direction face) {
        List<BlockPos> positions = new ArrayList<>();

        Direction intoSurface = face.getOpposite();

        for (int depth = 0; depth < 2; depth++) {
            BlockPos depthPos = surfaceCenter.relative(intoSurface, depth);

            for (int u = -2; u <= 2; u++) {
                for (int v = -2; v <= 2; v++) {
                    BlockPos pos;
                    if (face.getAxis() == Direction.Axis.Y) {
                        pos = depthPos.offset(u, 0, v);
                    } else if (face.getAxis() == Direction.Axis.Z) {
                        pos = depthPos.offset(u, v, 0);
                    } else {
                        pos = depthPos.offset(0, v, u);
                    }
                    positions.add(pos);
                }
            }
        }

        return positions;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        int patternRange = getPatternRange();

        switch (patternRange) {
            case 0:
                tooltip.add(Component.translatable("tooltip.how_to_make_each_items.excavator.wood"));
                break;
            case 1:
                tooltip.add(Component.translatable("tooltip.how_to_make_each_items.excavator.stone"));
                break;
            case 2:
                tooltip.add(Component.translatable("tooltip.how_to_make_each_items.excavator.iron_gold"));
                break;
            case 3:
                tooltip.add(Component.translatable("tooltip.how_to_make_each_items.excavator.diamond"));
                break;
            case 4:
                tooltip.add(Component.translatable("tooltip.how_to_make_each_items.excavator.netherite"));
                break;
            case 5:
                tooltip.add(Component.translatable("tooltip.how_to_make_each_items.excavator.alexandrite"));
                break;
        }

        super.appendHoverText(stack, context, tooltip, flag);
    }
}