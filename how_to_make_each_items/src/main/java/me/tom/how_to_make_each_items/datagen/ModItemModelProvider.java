package me.tom.how_to_make_each_items.datagen;

import me.tom.how_to_make_each_items.How_to_make_each_items;
import me.tom.how_to_make_each_items.block.ModBlocks;
import me.tom.how_to_make_each_items.item.Moditems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.armortrim.TrimMaterial;
import net.minecraft.world.item.armortrim.TrimMaterials;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import java.util.LinkedHashMap;

public class ModItemModelProvider extends ItemModelProvider {
    private static LinkedHashMap<ResourceKey<TrimMaterial>, Float> trimMaterials = new LinkedHashMap<>();
    static {
        trimMaterials.put(TrimMaterials.QUARTZ, 0.1F);
        trimMaterials.put(TrimMaterials.IRON, 0.2F);
        trimMaterials.put(TrimMaterials.NETHERITE, 0.3F);
        trimMaterials.put(TrimMaterials.REDSTONE, 0.4F);
        trimMaterials.put(TrimMaterials.COPPER, 0.5F);
        trimMaterials.put(TrimMaterials.GOLD, 0.6F);
        trimMaterials.put(TrimMaterials.EMERALD, 0.7F);
        trimMaterials.put(TrimMaterials.DIAMOND, 0.8F);
        trimMaterials.put(TrimMaterials.LAPIS, 0.9F);
        trimMaterials.put(TrimMaterials.AMETHYST, 1.0F);
    }

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, How_to_make_each_items.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(Moditems.ALEXANDRITE.get());
        basicItem(Moditems.RAW_ALEXANDRITE.get());

        basicItem(Moditems.CHISEL.get());
        basicItem(Moditems.KOHLRABI.get());
        basicItem(Moditems.AURORA_ASHES.get());
        basicItem(Moditems.CODING_STYLE.get());

        buttonItem(ModBlocks.ALEXANDRITE_BUTTON, ModBlocks.ALEXANDRITE_BLOCK);
        fenceItem(ModBlocks.ALEXANDRITE_FENCE, ModBlocks.ALEXANDRITE_BLOCK);
        wallItem(ModBlocks.ALEXANDRITE_WALL, ModBlocks.ALEXANDRITE_BLOCK);

        simpleBlockItem(ModBlocks.ALEXANDRITE_DOOR);

        handheldItem(Moditems.ALEXANDRITE_SWORD);
        handheldItem(Moditems.ALEXANDRITE_PICKAXE);
        handheldItem(Moditems.ALEXANDRITE_SHOVEL);
        handheldItem(Moditems.ALEXANDRITE_AXE);
        handheldItem(Moditems.ALEXANDRITE_HOE);

        handheldItem(Moditems.WOODEN_HAMMER);
        handheldItem(Moditems.STONE_HAMMER);
        handheldItem(Moditems.IRON_HAMMER);
        handheldItem(Moditems.GOLDEN_HAMMER);
        handheldItem(Moditems.DIAMOND_HAMMER);
        handheldItem(Moditems.NETHERITE_HAMMER);
        handheldItem(Moditems.ALEXANDRITE_HAMMER);

        handheldItem(Moditems.WOODEN_EXCAVATOR);
        handheldItem(Moditems.STONE_EXCAVATOR);
        handheldItem(Moditems.IRON_EXCAVATOR);
        handheldItem(Moditems.GOLDEN_EXCAVATOR);
        handheldItem(Moditems.DIAMOND_EXCAVATOR);
        handheldItem(Moditems.NETHERITE_EXCAVATOR);
        handheldItem(Moditems.ALEXANDRITE_EXCAVATOR);

        trimmedArmorItem(Moditems.ALEXANDRITE_HELMET);
        trimmedArmorItem(Moditems.ALEXANDRITE_CHESTPLATE);
        trimmedArmorItem(Moditems.ALEXANDRITE_LEGGINGS);
        trimmedArmorItem(Moditems.ALEXANDRITE_BOOTS);

        //project_hub start
        basicItem(Moditems.DIVINE_ESSENCE.get());
        //project_hub end

    }

    // Texture color references for hammer items:
// ----------------------------------------------------------
// wooden_hammer.png - Brown color (RGB: 139, 69, 19) #8B4513
// File: src/main/resources/assets/how_to_make_each_items/textures/item/wooden_hammer.png
// Color: Dark brown (like oak wood tools)
// ----------------------------------------------------------

// stone_hammer.png - Gray color (RGB: 128, 128, 128) #808080
// File: src/main/resources/assets/how_to_make_each_items/textures/item/stone_hammer.png
// Color: Medium gray (like cobblestone)
// ----------------------------------------------------------

// iron_hammer.png - Light gray color (RGB: 192, 192, 192) #C0C0C0
// File: src/main/resources/assets/how_to_make_each_items/textures/item/iron_hammer.png
// Color: Silver/metallic gray (like iron tools)
// ----------------------------------------------------------

// golden_hammer.png - Yellow color (RGB: 255, 215, 0) #FFD700
// File: src/main/resources/assets/how_to_make_each_items/textures/item/golden_hammer.png
// Color: Gold/yellow (like gold tools)
// ----------------------------------------------------------

// diamond_hammer.png - Cyan color (RGB: 0, 255, 255) #00FFFF
// File: src/main/resources/assets/how_to_make_each_items/textures/item/diamond_hammer.png
// Color: Bright cyan (like diamond tools)
// ----------------------------------------------------------

// netherite_hammer.png - Dark gray/black color (RGB: 26, 26, 26) #1A1A1A
// File: src/main/resources/assets/how_to_make_each_items/textures/item/netherite_hammer.png
// Color: Very dark gray, almost black (like netherite tools)
// ----------------------------------------------------------

// alexandrite_hammer.png - Your existing color/texture
// File: src/main/resources/assets/how_to_make_each_items/textures/item/alexandrite_hammer.png
// Color: Use your existing alexandrite color
// ----------------------------------------------------------

// Texture size: 16x16 pixels (standard Minecraft item texture size)
// Format: PNG with transparency (RGBA)
// Location: src/main/resources/assets/how_to_make_each_items/textures/item/

    // Shoutout to El_Redstoniano for making this
    private void trimmedArmorItem(RegistryObject<Item> itemRegistryObject) {
        final String MOD_ID = How_to_make_each_items.MOD_ID; // Change this to your mod id

        if(itemRegistryObject.get() instanceof ArmorItem armorItem) {
            trimMaterials.forEach((trimMaterial, value) -> {
                float trimValue = value;

                String armorType = switch (armorItem.getEquipmentSlot()) {
                    case HEAD -> "helmet";
                    case CHEST -> "chestplate";
                    case LEGS -> "leggings";
                    case FEET -> "boots";
                    default -> "";
                };

                String armorItemPath = armorItem.toString();
                String trimPath = "trims/items/" + armorType + "_trim_" + trimMaterial.location().getPath();
                String currentTrimName = armorItemPath + "_" + trimMaterial.location().getPath() + "_trim";
                ResourceLocation armorItemResLoc = ResourceLocation.parse(armorItemPath);
                ResourceLocation trimResLoc = ResourceLocation.parse(trimPath); // minecraft namespace
                ResourceLocation trimNameResLoc = ResourceLocation.parse(currentTrimName);

                // This is used for making the ExistingFileHelper acknowledge that this texture exist, so this will
                // avoid an IllegalArgumentException
                existingFileHelper.trackGenerated(trimResLoc, PackType.CLIENT_RESOURCES, ".png", "textures");

                // Trimmed armorItem files
                getBuilder(currentTrimName)
                        .parent(new ModelFile.UncheckedModelFile("item/generated"))
                        .texture("layer0", armorItemResLoc.getNamespace() + ":item/" + armorItemResLoc.getPath())
                        .texture("layer1", trimResLoc);

                // Non-trimmed armorItem file (normal variant)
                this.withExistingParent(itemRegistryObject.getId().getPath(),
                                mcLoc("item/generated"))
                        .override()
                        .model(new ModelFile.UncheckedModelFile(trimNameResLoc.getNamespace()  + ":item/" + trimNameResLoc.getPath()))
                        .predicate(mcLoc("trim_type"), trimValue).end()
                        .texture("layer0",
                                ResourceLocation.fromNamespaceAndPath(MOD_ID,
                                        "item/" + itemRegistryObject.getId().getPath()));
            });
        }
    }


    private ItemModelBuilder handheldItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/handheld")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(How_to_make_each_items.MOD_ID,"item/" + item.getId().getPath()));
    }

    public void buttonItem(RegistryObject<? extends Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(How_to_make_each_items.MOD_ID,
                        "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    public void fenceItem(RegistryObject<? extends Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/fence_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(How_to_make_each_items.MOD_ID,
                        "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    public void wallItem(RegistryObject<? extends Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  ResourceLocation.fromNamespaceAndPath(How_to_make_each_items.MOD_ID,
                        "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    private ItemModelBuilder simpleBlockItem(RegistryObject<? extends Block> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(How_to_make_each_items.MOD_ID,"item/" + item.getId().getPath()));
    }
}
