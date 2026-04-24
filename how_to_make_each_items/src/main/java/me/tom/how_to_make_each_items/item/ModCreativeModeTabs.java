package me.tom.how_to_make_each_items.item;

import me.tom.how_to_make_each_items.How_to_make_each_items;
import me.tom.how_to_make_each_items.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, How_to_make_each_items.MOD_ID);

    public static final RegistryObject<CreativeModeTab> ALEXANDRITE_ITEMS_TAB = CREATIVE_MODE_TABS.register("alexanderite_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Moditems.ALEXANDRITE.get()))
                    .title(Component.translatable("creativetab.how_to_make_each_items.alexandrite_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(Moditems.ALEXANDRITE.get());
                        output.accept(Moditems.RAW_ALEXANDRITE.get());

                        output.accept(Moditems.KOHLRABI.get());
                        output.accept(Moditems.AURORA_ASHES.get());

                        output.accept(Moditems.CHISEL.get());

                        output.accept(Moditems.ALEXANDRITE_SWORD.get());
                        output.accept(Moditems.ALEXANDRITE_PICKAXE.get());
                        output.accept(Moditems.ALEXANDRITE_SHOVEL.get());
                        output.accept(Moditems.ALEXANDRITE_AXE.get());
                        output.accept(Moditems.ALEXANDRITE_HOE.get());

                        output.accept(Moditems.WOODEN_HAMMER.get());
                        output.accept(Moditems.STONE_HAMMER.get());
                        output.accept(Moditems.IRON_HAMMER.get());
                        output.accept(Moditems.GOLDEN_HAMMER.get());
                        output.accept(Moditems.DIAMOND_HAMMER.get());
                        output.accept(Moditems.NETHERITE_HAMMER.get());
                        output.accept(Moditems.ALEXANDRITE_HAMMER.get());
                        output.accept(Moditems.ALEXANDRITE_HAMMER.get());

                        output.accept(Moditems.ALEXANDRITE_HELMET.get());
                        output.accept(Moditems.ALEXANDRITE_CHESTPLATE.get());
                        output.accept(Moditems.ALEXANDRITE_LEGGINGS.get());
                        output.accept(Moditems.ALEXANDRITE_BOOTS.get());

                    }).build());

    public static final RegistryObject<CreativeModeTab> ALEXANDRITE_BLOCKS_TAB = CREATIVE_MODE_TABS.register("alexanderite_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.ALEXANDRITE_BLOCK.get()))
                    .withTabsBefore(ALEXANDRITE_ITEMS_TAB.getId())
                    .title(Component.translatable("creativetab.how_to_make_each_items.alexandrite_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.ALEXANDRITE_BLOCK.get());
                        output.accept(ModBlocks.RAW_ALEXANDRITE_BLOCK.get());

                        output.accept(ModBlocks.ALEXANDRITE_ORE.get());
                        output.accept(ModBlocks.ALEXANDRITE_DEEPSLATE_ORE.get());

                        output.accept(ModBlocks.MAGIC_BLOCK.get());

                        output.accept(ModBlocks.ALEXANDRITE_STAIRS.get());
                        output.accept(ModBlocks.ALEXANDRITE_SLAB.get());

                        output.accept(ModBlocks.ALEXANDRITE_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.ALEXANDRITE_BUTTON.get());

                        output.accept(ModBlocks.ALEXANDRITE_FENCE.get());
                        output.accept(ModBlocks.ALEXANDRITE_FENCE_GATE.get());
                        output.accept(ModBlocks.ALEXANDRITE_WALL.get());

                        output.accept(ModBlocks.ALEXANDRITE_DOOR.get());
                        output.accept(ModBlocks.ALEXANDRITE_TRAPDOOR.get());

                        output.accept(ModBlocks.ALEXANDRITE_LAMP.get());

                    }).build());

    public static final RegistryObject<CreativeModeTab> PROJECT_HUB_TAB = CREATIVE_MODE_TABS.register("project_hub_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Moditems.CODING_STYLE.get()))
                    .withTabsBefore(ALEXANDRITE_BLOCKS_TAB.getId())
                    .title(Component.translatable("creativetab.how_to_make_each_items.projecthub_item_and_block"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(Moditems.CODING_STYLE.get());
                        output.accept(Moditems.WOODEN_EXCAVATOR.get());
                        output.accept(Moditems.STONE_EXCAVATOR.get());
                        output.accept(Moditems.IRON_EXCAVATOR.get());
                        output.accept(Moditems.GOLDEN_EXCAVATOR.get());
                        output.accept(Moditems.DIAMOND_EXCAVATOR.get());
                        output.accept(Moditems.NETHERITE_EXCAVATOR.get());
                        output.accept(Moditems.ALEXANDRITE_EXCAVATOR.get());

                    }).build());

    //project_hub start
    public static final RegistryObject<CreativeModeTab> PANTHEON_TAB  = CREATIVE_MODE_TABS.register("pantheon_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Moditems.CODING_STYLE.get()))
                    .withTabsBefore(PROJECT_HUB_TAB.getId())
                    .title(Component.translatable("creativetab.how_to_make_each_items.pantheon_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(Moditems.DIVINE_ESSENCE.get());
                    }).build());
    //project_hub end

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
