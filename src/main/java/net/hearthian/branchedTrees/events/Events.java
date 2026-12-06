package net.hearthian.branchedTrees.events;

import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.hearthian.branchedTrees.blocks.BranchBlock;
import net.hearthian.branchedTrees.tags.BranchedTreesTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.block.state.BlockState;

public class Events {
    public static void registerBreakAfter() {
        PlayerBlockBreakEvents.AFTER.register((level, player, blockHit, state, _) -> {
            if (!player.isSpectator() && level instanceof ServerLevel serverWorld && state.is(BranchedTreesTags.BRANCHES)) {
                if (state.getBlock() instanceof BranchBlock && state.getValue(BranchBlock.LEAFED)) {
                    serverWorld.setBlockAndUpdate(blockHit, state.setValue(BranchBlock.LEAFED, false));
                    level.playSound(null, blockHit, SoundEvents.GRASS.breakSound().get(), SoundSource.BLOCKS, 1.0f, 1.0f); // level.getRandom().nextFloat() * 0.2f + 0.8f
                }
            }
        });
    }

    public static void registerAttackBlock() {
        AttackBlockCallback.EVENT.register((player, level, _, blockHit, _) -> {
            BlockState state = level.getBlockState(blockHit);

            if (!player.isSpectator() && state.is(BranchedTreesTags.BRANCHES)) {
                if (state.getBlock() instanceof BranchBlock && state.getValue(BranchBlock.LEAFED)) {
                    level.playSound(null, blockHit, SoundEvents.GRASS.hitSound().get(), SoundSource.BLOCKS, 1.0f, 1.0f);
                }
            }

            return InteractionResult.PASS;
        });
    }
}
