package me.tom.how_to_make_each_items.item;

import me.tom.how_to_make_each_items.util.ModTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;

public class ModToolTiers {
    public static final Tier ALEXANDRITE = new ForgeTier(1400, 4, 3f, 20,
            ModTags.Blocks.NEEDS_ALEXANDRITE_TOOL, () -> Ingredient.of(Moditems.ALEXANDRITE.get()),
            ModTags.Blocks.INCORRECT_FOR_ALEXANDRITE_TOOL);

    //project_hub start
    public static final Tier DIVINE = new ForgeTier(4000, 12, 6f, 25,
            ModTags.Blocks.NEEDS_DIVINE_TOOL, () -> Ingredient.of(Moditems.DIVINE_ESSENCE.get()),
            ModTags.Blocks.INCORRECT_FOR_DIVINE_TOOL);
    //project_hub end

    public static final Tier WOOD = Tiers.WOOD;
    public static final Tier STONE = Tiers.STONE;
    public static final Tier IRON = Tiers.IRON;
    public static final Tier DIAMOND = Tiers.DIAMOND;
    public static final Tier NETHERITE = Tiers.NETHERITE;
    public static final Tier GOLD = Tiers.GOLD;
}
