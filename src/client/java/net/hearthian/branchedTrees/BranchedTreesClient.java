package net.hearthian.branchedTrees;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.hearthian.branchedTrees.blocks.BranchBlock;
import net.hearthian.branchedTrees.blocks.enums.LeafType;
import net.hearthian.branchedTrees.events.ClientEvents;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.NonNull;

import java.util.List;

import static net.hearthian.branchedTrees.utils.initializer.*;

public class BranchedTreesClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.

		List<BlockTintSource> tintSources = List.of(new BlockTintSource() {
			@Override
			public int color(@NonNull BlockState state) {
				return BlockTintSources.foliage().color(state);
			}

			public int colorInWorld(final @NonNull BlockState state, final @NonNull BlockAndTintGetter level, final @NonNull BlockPos pos) {
				LeafType type = state.getValue(BranchBlock.LEAF_TYPE);
				if (state.getBlock() instanceof BranchBlock) {
					if (type.equals(LeafType.OAK) || type.equals(LeafType.MANGROVE) || type.equals(LeafType.ACACIA) || type.equals(LeafType.JUNGLE) || type.equals(LeafType.DARK_OAK)) {
						return BlockTintSources.foliage().colorInWorld(state, level, pos);
					}
					if (type.equals(LeafType.SPRUCE)) {
						return ARGB.color(255,97, 153, 97);
					}
					if (type.equals(LeafType.BIRCH)) {
						return ARGB.color(255,128, 167, 85);
					}
				}

				return ARGB.color(255,255,255,255);
			}
		});

		BlockColorRegistry.register(tintSources, OAK_BRANCH);
		BlockColorRegistry.register(tintSources, STRIPPED_OAK_BRANCH);
		BlockColorRegistry.register(tintSources, BIRCH_BRANCH);
		BlockColorRegistry.register(tintSources, STRIPPED_BIRCH_BRANCH);
		BlockColorRegistry.register(tintSources, ACACIA_BRANCH);
		BlockColorRegistry.register(tintSources, STRIPPED_ACACIA_BRANCH);
		BlockColorRegistry.register(tintSources, CHERRY_BRANCH);
		BlockColorRegistry.register(tintSources, STRIPPED_CHERRY_BRANCH);
		BlockColorRegistry.register(tintSources, DARK_OAK_BRANCH);
		BlockColorRegistry.register(tintSources, STRIPPED_DARK_OAK_BRANCH);
		BlockColorRegistry.register(tintSources, PALE_OAK_BRANCH);
		BlockColorRegistry.register(tintSources, STRIPPED_PALE_OAK_BRANCH);
		BlockColorRegistry.register(tintSources, SPRUCE_BRANCH);
		BlockColorRegistry.register(tintSources, STRIPPED_SPRUCE_BRANCH);
		BlockColorRegistry.register(tintSources, MANGROVE_BRANCH);
		BlockColorRegistry.register(tintSources, STRIPPED_MANGROVE_BRANCH);
		BlockColorRegistry.register(tintSources, JUNGLE_BRANCH);
		BlockColorRegistry.register(tintSources, STRIPPED_JUNGLE_BRANCH);
		BlockColorRegistry.register(tintSources, CRIMSON_BRANCH);
		BlockColorRegistry.register(tintSources, STRIPPED_CRIMSON_BRANCH);
		BlockColorRegistry.register(tintSources, WARPED_BRANCH);
		BlockColorRegistry.register(tintSources, STRIPPED_WARPED_BRANCH);
		BlockColorRegistry.register(tintSources, POPLAR_BRANCH);
		BlockColorRegistry.register(tintSources, STRIPPED_POPLAR_BRANCH);

		ClientEvents.registerClientBreakAfter();
	}
}