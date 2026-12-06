package net.hearthian.branchedTrees.utils;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.hearthian.branchedTrees.blocks.BranchBlock;
import net.hearthian.branchedTrees.blocks.enums.LeafType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.NotNull;

import static net.hearthian.branchedTrees.BranchedTrees.MOD_ID;

public class initializer {
    public static final Block OAK_BRANCH = new BranchBlock(
            LeafType.OAK,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().ignitedByLava().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "oak_branch")))
    );
    public static final Block STRIPPED_OAK_BRANCH = new BranchBlock(
            LeafType.OAK,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "stripped_oak_branch")))
    );
    public static final Block BIRCH_BRANCH = new BranchBlock(
            LeafType.BIRCH,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().ignitedByLava().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "birch_branch")))
    );
    public static final Block STRIPPED_BIRCH_BRANCH = new BranchBlock(
            LeafType.BIRCH,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "stripped_birch_branch")))
    );
    public static final Block ACACIA_BRANCH = new BranchBlock(
            LeafType.ACACIA,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().ignitedByLava().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "acacia_branch")))
    );
    public static final Block STRIPPED_ACACIA_BRANCH = new BranchBlock(
            LeafType.ACACIA,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "stripped_acacia_branch")))
    );
    public static final Block CHERRY_BRANCH = new BranchBlock(
            LeafType.CHERRY,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().ignitedByLava().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "cherry_branch")))
    );
    public static final Block STRIPPED_CHERRY_BRANCH = new BranchBlock(
            LeafType.CHERRY,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "stripped_cherry_branch")))
    );
    public static final Block DARK_OAK_BRANCH = new BranchBlock(
            LeafType.DARK_OAK,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().ignitedByLava().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "dark_oak_branch")))
    );
    public static final Block STRIPPED_DARK_OAK_BRANCH = new BranchBlock(
            LeafType.DARK_OAK,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "stripped_dark_oak_branch")))
    );
    public static final Block PALE_OAK_BRANCH = new BranchBlock(
            LeafType.PALE_OAK,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().ignitedByLava().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "pale_oak_branch")))
    );
    public static final Block STRIPPED_PALE_OAK_BRANCH = new BranchBlock(
            LeafType.PALE_OAK,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "stripped_pale_oak_branch")))
    );
    public static final Block SPRUCE_BRANCH = new BranchBlock(
            LeafType.SPRUCE,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().ignitedByLava().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "spruce_branch")))
    );
    public static final Block STRIPPED_SPRUCE_BRANCH = new BranchBlock(
            LeafType.SPRUCE,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "stripped_spruce_branch")))
    );
    public static final Block MANGROVE_BRANCH = new BranchBlock(
            LeafType.MANGROVE,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().ignitedByLava().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "mangrove_branch")))
    );
    public static final Block STRIPPED_MANGROVE_BRANCH = new BranchBlock(
            LeafType.MANGROVE,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "stripped_mangrove_branch")))
    );
    public static final Block JUNGLE_BRANCH = new BranchBlock(
            LeafType.JUNGLE,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().ignitedByLava().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "jungle_branch")))
    );
    public static final Block STRIPPED_JUNGLE_BRANCH = new BranchBlock(
            LeafType.JUNGLE,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.WOOD).noOcclusion().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "stripped_jungle_branch")))
    );
    public static final Block CRIMSON_BRANCH = new BranchBlock(
            LeafType.NONE,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.STEM).noOcclusion().ignitedByLava().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "crimson_branch")))
    );
    public static final Block STRIPPED_CRIMSON_BRANCH = new BranchBlock(
            LeafType.NONE,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.STEM).noOcclusion().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "stripped_crimson_branch")))
    );
    public static final Block WARPED_BRANCH = new BranchBlock(
            LeafType.NONE,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.STEM).noOcclusion().ignitedByLava().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "warped_branch")))
    );
    public static final Block STRIPPED_WARPED_BRANCH = new BranchBlock(
            LeafType.NONE,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.STEM).noOcclusion().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "stripped_warped_branch")))
    );
    public static final Block POPLAR_BRANCH = new BranchBlock(
            LeafType.NONE,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.STEM).noOcclusion().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "poplar_branch")))
    );
    public static final Block STRIPPED_POPLAR_BRANCH = new BranchBlock(
            LeafType.NONE,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(BlockSoundSets.STEM).noOcclusion().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "stripped_poplar_branch")))
    );

    private static void registerBlockItem(String path, Block block) {
        ResourceKey<@NotNull Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, path));
        ResourceKey<@NotNull Block> blockKey = ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, path));

        Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
        Registry.register(BuiltInRegistries.ITEM, itemKey, new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(itemKey)));
    }

    public static void initBlockItems() {
        registerBlockItem("oak_branch", OAK_BRANCH);
        registerBlockItem("stripped_oak_branch", STRIPPED_OAK_BRANCH);
        registerBlockItem("birch_branch", BIRCH_BRANCH);
        registerBlockItem("stripped_birch_branch", STRIPPED_BIRCH_BRANCH);
        registerBlockItem("acacia_branch", ACACIA_BRANCH);
        registerBlockItem("stripped_acacia_branch", STRIPPED_ACACIA_BRANCH);
        registerBlockItem("cherry_branch", CHERRY_BRANCH);
        registerBlockItem("stripped_cherry_branch", STRIPPED_CHERRY_BRANCH);
        registerBlockItem("dark_oak_branch", DARK_OAK_BRANCH);
        registerBlockItem("stripped_dark_oak_branch", STRIPPED_DARK_OAK_BRANCH);
        registerBlockItem("pale_oak_branch", PALE_OAK_BRANCH);
        registerBlockItem("stripped_pale_oak_branch", STRIPPED_PALE_OAK_BRANCH);
        registerBlockItem("spruce_branch", SPRUCE_BRANCH);
        registerBlockItem("stripped_spruce_branch", STRIPPED_SPRUCE_BRANCH);
        registerBlockItem("mangrove_branch", MANGROVE_BRANCH);
        registerBlockItem("stripped_mangrove_branch", STRIPPED_MANGROVE_BRANCH);
        registerBlockItem("jungle_branch", JUNGLE_BRANCH);
        registerBlockItem("stripped_jungle_branch", STRIPPED_JUNGLE_BRANCH);
        registerBlockItem("crimson_branch", CRIMSON_BRANCH);
        registerBlockItem("stripped_crimson_branch", STRIPPED_CRIMSON_BRANCH);
        registerBlockItem("warped_branch", WARPED_BRANCH);
        registerBlockItem("stripped_warped_branch", STRIPPED_WARPED_BRANCH);
        registerBlockItem("poplar_branch", POPLAR_BRANCH);
        registerBlockItem("stripped_poplar_branch", STRIPPED_POPLAR_BRANCH);
    }

    public static void initCreativePlacement() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(content -> {
            content.insertAfter(Items.OAK_LOG, OAK_BRANCH);
            content.insertAfter(Items.BIRCH_LOG, BIRCH_BRANCH);
            content.insertAfter(Items.ACACIA_LOG, ACACIA_BRANCH);
            content.insertAfter(Items.CHERRY_LOG, CHERRY_BRANCH);
            content.insertAfter(Items.DARK_OAK_LOG, DARK_OAK_BRANCH);
            content.insertAfter(Items.PALE_OAK_LOG, PALE_OAK_BRANCH);
            content.insertAfter(Items.SPRUCE_LOG, SPRUCE_BRANCH);
            content.insertAfter(Items.MANGROVE_LOG, MANGROVE_BRANCH);
            content.insertAfter(Items.JUNGLE_LOG, JUNGLE_BRANCH);
            content.insertAfter(Items.CRIMSON_STEM, CRIMSON_BRANCH);
            content.insertAfter(Items.WARPED_STEM, WARPED_BRANCH);
            content.insertAfter(Items.POPLAR_LOG, POPLAR_BRANCH);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(content -> {
            content.insertAfter(Items.STRIPPED_OAK_LOG, OAK_BRANCH);
            content.insertAfter(OAK_BRANCH, STRIPPED_OAK_BRANCH);
            content.insertAfter(Items.STRIPPED_BIRCH_LOG, BIRCH_BRANCH);
            content.insertAfter(BIRCH_BRANCH, STRIPPED_BIRCH_BRANCH);
            content.insertAfter(Items.STRIPPED_ACACIA_LOG, ACACIA_BRANCH);
            content.insertAfter(ACACIA_BRANCH, STRIPPED_ACACIA_BRANCH);
            content.insertAfter(Items.STRIPPED_CHERRY_LOG, CHERRY_BRANCH);
            content.insertAfter(CHERRY_BRANCH, STRIPPED_CHERRY_BRANCH);
            content.insertAfter(Items.STRIPPED_DARK_OAK_LOG, DARK_OAK_BRANCH);
            content.insertAfter(DARK_OAK_BRANCH, STRIPPED_DARK_OAK_BRANCH);
            content.insertAfter(Items.STRIPPED_PALE_OAK_LOG, PALE_OAK_BRANCH);
            content.insertAfter(PALE_OAK_BRANCH, STRIPPED_PALE_OAK_BRANCH);
            content.insertAfter(Items.STRIPPED_SPRUCE_LOG, SPRUCE_BRANCH);
            content.insertAfter(SPRUCE_BRANCH, STRIPPED_SPRUCE_BRANCH);
            content.insertAfter(Items.STRIPPED_MANGROVE_LOG, MANGROVE_BRANCH);
            content.insertAfter(MANGROVE_BRANCH, STRIPPED_MANGROVE_BRANCH);
            content.insertAfter(Items.STRIPPED_JUNGLE_LOG, JUNGLE_BRANCH);
            content.insertAfter(JUNGLE_BRANCH, STRIPPED_JUNGLE_BRANCH);
            content.insertAfter(Items.CRIMSON_STEM, CRIMSON_BRANCH);
            content.insertAfter(CRIMSON_BRANCH, STRIPPED_CRIMSON_BRANCH);
            content.insertAfter(Items.WARPED_STEM, WARPED_BRANCH);
            content.insertAfter(WARPED_BRANCH, STRIPPED_WARPED_BRANCH);
            content.insertAfter(Items.WARPED_STEM, POPLAR_BRANCH);
            content.insertAfter(POPLAR_BRANCH, STRIPPED_POPLAR_BRANCH);
        });
    }
}
