package me.tom.how_to_make_each_items.datagen;

import me.tom.how_to_make_each_items.How_to_make_each_items;
import me.tom.how_to_make_each_items.block.ModBlocks;
import me.tom.how_to_make_each_items.item.Moditems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pRegistries) {
        super(pOutput, pRegistries);
    }

    @Override
    protected void buildRecipes(RecipeOutput pRecipeOutput) {
        List<ItemLike> ALEXANDRITE_SMELTABLES = List.of(Moditems.RAW_ALEXANDRITE.get(),
                ModBlocks.ALEXANDRITE_ORE.get(), ModBlocks.ALEXANDRITE_DEEPSLATE_ORE.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.ALEXANDRITE_BLOCK.get())
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', Moditems.ALEXANDRITE.get())
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Moditems.ALEXANDRITE_SWORD.get())
                .pattern(" A ")
                .pattern(" A ")
                .pattern(" S ")
                .define('A', Moditems.ALEXANDRITE.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Moditems.ALEXANDRITE_PICKAXE.get())
                .pattern("AAA")
                .pattern(" S ")
                .pattern(" S ")
                .define('A', Moditems.ALEXANDRITE.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Moditems.ALEXANDRITE_AXE.get())
                .pattern("AA")
                .pattern("AS")
                .pattern(" S")
                .define('A', Moditems.ALEXANDRITE.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Moditems.ALEXANDRITE_SHOVEL.get())
                .pattern(" A ")
                .pattern(" S ")
                .pattern(" S ")
                .define('A', Moditems.ALEXANDRITE.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Moditems.ALEXANDRITE_HOE.get())
                .pattern("AA")
                .pattern(" S")
                .pattern(" S")
                .define('A', Moditems.ALEXANDRITE.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get())).save(pRecipeOutput);

        // Wooden Hammer
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Moditems.WOODEN_HAMMER.get())
                .pattern("PPP")
                .pattern("PPP")
                .pattern(" S ")
                .define('P', ItemTags.PLANKS)
                .define('S', Items.STICK)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(pRecipeOutput);

        // Stone Hammer
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Moditems.STONE_HAMMER.get())
                .pattern("CCC")
                .pattern("CCC")
                .pattern(" S ")
                .define('C', ItemTags.STONE_TOOL_MATERIALS)
                .define('S', Items.STICK)
                .unlockedBy("has_stone", has(Items.COBBLESTONE))
                .save(pRecipeOutput);

        // Iron Hammer
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Moditems.IRON_HAMMER.get())
                .pattern("III")
                .pattern("III")
                .pattern(" S ")
                .define('I', Items.IRON_INGOT)
                .define('S', Items.STICK)
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(pRecipeOutput);

        // Golden Hammer
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Moditems.GOLDEN_HAMMER.get())
                .pattern("GGG")
                .pattern("GGG")
                .pattern(" S ")
                .define('G', Items.GOLD_INGOT)
                .define('S', Items.STICK)
                .unlockedBy("has_gold_ingot", has(Items.GOLD_INGOT))
                .save(pRecipeOutput);

        // Diamond Hammer
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Moditems.DIAMOND_HAMMER.get())
                .pattern("DDD")
                .pattern("DDD")
                .pattern(" S ")
                .define('D', Items.DIAMOND)
                .define('S', Items.STICK)
                .unlockedBy("has_diamond", has(Items.DIAMOND))
                .save(pRecipeOutput);

        // Netherite Hammer (smithing upgrade)
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
                        Ingredient.of(Moditems.DIAMOND_HAMMER.get()),
                        Ingredient.of(Items.NETHERITE_INGOT),
                        RecipeCategory.TOOLS,
                        Moditems.NETHERITE_HAMMER.get()
                ).unlocks("has_netherite_ingot", has(Items.NETHERITE_INGOT))
                .save(pRecipeOutput, "netherite_hammer_smithing");

        // Alexandrite Hammer
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Moditems.ALEXANDRITE_HAMMER.get())
                .pattern("AAA")
                .pattern("AAA")
                .pattern(" S ")
                .define('A', Moditems.ALEXANDRITE.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get())).save(pRecipeOutput);

        // Wooden Excavator
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Moditems.WOODEN_EXCAVATOR.get())
                .pattern("PPP")
                .pattern("PSP")
                .pattern(" S ")
                .define('P', ItemTags.PLANKS)
                .define('S', Items.STICK)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(pRecipeOutput);

        // Stone Excavator
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Moditems.STONE_EXCAVATOR.get())
                .pattern("PPP")
                .pattern("PSP")
                .pattern(" S ")
                .define('P', ItemTags.STONE_TOOL_MATERIALS)
                .define('S', Items.STICK)
                .unlockedBy("has_cobblestone", has(Items.COBBLESTONE))
                .save(pRecipeOutput);

        // Iron Excavator
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Moditems.IRON_EXCAVATOR.get())
                .pattern("PPP")
                .pattern("PSP")
                .pattern(" S ")
                .define('P', Items.IRON_INGOT)
                .define('S', Items.STICK)
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(pRecipeOutput);

        // Golden Excavator
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Moditems.GOLDEN_EXCAVATOR.get())
                .pattern("PPP")
                .pattern("PSP")
                .pattern(" S ")
                .define('P', Items.GOLD_INGOT)
                .define('S', Items.STICK)
                .unlockedBy("has_gold_ingot", has(Items.GOLD_INGOT))
                .save(pRecipeOutput);

        // Diamond Excavator
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Moditems.DIAMOND_EXCAVATOR.get())
                .pattern("PPP")
                .pattern("PSP")
                .pattern(" S ")
                .define('P', Items.DIAMOND)
                .define('S', Items.STICK)
                .unlockedBy("has_diamond", has(Items.DIAMOND))
                .save(pRecipeOutput);

        // Netherite Excavator Upgrade (Smithing)
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
                        Ingredient.of(Moditems.DIAMOND_EXCAVATOR.get()),
                        Ingredient.of(Items.NETHERITE_INGOT),
                        RecipeCategory.TOOLS,
                        Moditems.NETHERITE_EXCAVATOR.get()
                ).unlocks("has_netherite_ingot", has(Items.NETHERITE_INGOT))
                .save(pRecipeOutput, ResourceLocation.fromNamespaceAndPath(How_to_make_each_items.MOD_ID, "netherite_excavator_upgrade"));

        // Alexandrite Excavator
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Moditems.ALEXANDRITE_EXCAVATOR.get())
                .pattern("PPP")
                .pattern("PSP")
                .pattern(" S ")
                .define('P', Moditems.ALEXANDRITE.get())
                .define('S', Items.STICK)
                .unlockedBy("has_alexandrite", has(Moditems.ALEXANDRITE.get()))
                .save(pRecipeOutput);

        // Alexandrite Helmet
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Moditems.ALEXANDRITE_HELMET.get())
                .pattern("AAA")
                .pattern("A A")
                .define('A', Moditems.ALEXANDRITE.get())
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get()))
                .save(pRecipeOutput);

        // Alexandrite Chestplate
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Moditems.ALEXANDRITE_CHESTPLATE.get())
                .pattern("A A")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', Moditems.ALEXANDRITE.get())
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get()))
                .save(pRecipeOutput);

        // Alexandrite Leggings
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Moditems.ALEXANDRITE_LEGGINGS.get())
                .pattern("AAA")
                .pattern("A A")
                .pattern("A A")
                .define('A', Moditems.ALEXANDRITE.get())
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get()))
                .save(pRecipeOutput);

        // Alexandrite Boots
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Moditems.ALEXANDRITE_BOOTS.get())
                .pattern("A A")
                .pattern("A A")
                .define('A', Moditems.ALEXANDRITE.get())
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get()))
                .save(pRecipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Moditems.ALEXANDRITE.get(), 9)
                .requires(ModBlocks.ALEXANDRITE_BLOCK.get())
                .unlockedBy(getHasName(ModBlocks.ALEXANDRITE_BLOCK.get()), has(ModBlocks.ALEXANDRITE_BLOCK.get())).save(pRecipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Moditems.ALEXANDRITE.get(), 32)
                .requires(ModBlocks.MAGIC_BLOCK.get())
                .unlockedBy(getHasName(ModBlocks.ALEXANDRITE_BLOCK.get()), has(ModBlocks.ALEXANDRITE_BLOCK.get()))
                .save(pRecipeOutput, How_to_make_each_items.MOD_ID + ":alexandrite_from_magic_block");

        oreSmelting(pRecipeOutput, ALEXANDRITE_SMELTABLES, RecipeCategory.MISC, Moditems.ALEXANDRITE.get(), 0.25f, 200, "alexandrite");
        oreBlasting(pRecipeOutput, ALEXANDRITE_SMELTABLES, RecipeCategory.MISC, Moditems.ALEXANDRITE.get(), 0.25f, 100, "alexandrite");

        stairBuilder(ModBlocks.ALEXANDRITE_STAIRS.get(), Ingredient.of(Moditems.ALEXANDRITE.get())).group("alexandrite")
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get())).save(pRecipeOutput);
        slab(pRecipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.ALEXANDRITE_SLAB.get(), Moditems.ALEXANDRITE.get());

        buttonBuilder(ModBlocks.ALEXANDRITE_BUTTON.get(), Ingredient.of(Moditems.ALEXANDRITE.get())).group("alexandrite")
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get())).save(pRecipeOutput);
        pressurePlate(pRecipeOutput, ModBlocks.ALEXANDRITE_PRESSURE_PLATE.get(), Moditems.ALEXANDRITE.get());

        fenceBuilder(ModBlocks.ALEXANDRITE_FENCE.get(), Ingredient.of(Moditems.ALEXANDRITE.get())).group("alexandrite")
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get())).save(pRecipeOutput);
        fenceGateBuilder(ModBlocks.ALEXANDRITE_FENCE_GATE.get(), Ingredient.of(Moditems.ALEXANDRITE.get())).group("alexandrite")
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get())).save(pRecipeOutput);
        wall(pRecipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.ALEXANDRITE_WALL.get(), Moditems.ALEXANDRITE.get());

        doorBuilder(ModBlocks.ALEXANDRITE_DOOR.get(), Ingredient.of(Moditems.ALEXANDRITE.get())).group("alexandrite")
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get())).save(pRecipeOutput);
        trapdoorBuilder(ModBlocks.ALEXANDRITE_TRAPDOOR.get(), Ingredient.of(Moditems.ALEXANDRITE.get())).group("alexandrite")
                .unlockedBy(getHasName(Moditems.ALEXANDRITE.get()), has(Moditems.ALEXANDRITE.get())).save(pRecipeOutput);
    }

    protected static void oreSmelting(RecipeOutput recipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
                                      float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.SMELTING_RECIPE, SmeltingRecipe::new, pIngredients, pCategory, pResult,
                pExperience, pCookingTIme, pGroup, "_from_smelting");
    }

    protected static void oreBlasting(RecipeOutput recipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
                                      float pExperience, int pCookingTime, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.BLASTING_RECIPE, BlastingRecipe::new, pIngredients, pCategory, pResult,
                pExperience, pCookingTime, pGroup, "_from_blasting");
    }

    protected static <T extends AbstractCookingRecipe> void oreCooking(RecipeOutput recipeOutput, RecipeSerializer<T> pCookingSerializer, AbstractCookingRecipe.Factory<T> factory,
                                                                       List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
        for (ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult, pExperience, pCookingTime, pCookingSerializer, factory).group(pGroup).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(recipeOutput, How_to_make_each_items.MOD_ID + ":" + getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike));
        }
    }
}
