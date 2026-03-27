package net.hearthian.betterTrees.events;

import net.fabricmc.fabric.api.event.client.player.ClientPlayerBlockBreakEvents;
import net.hearthian.betterTrees.blocks.BranchBlock;
import net.hearthian.betterTrees.tags.BetterTreesTags;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

public class ClientEvents {
    public static void registerClientBreakAfter() {
        ClientPlayerBlockBreakEvents.AFTER.register((level, _, blockHit, state) -> {
            if (state.is(BetterTreesTags.BRANCHES)) {
                if (state.getBlock() instanceof BranchBlock && state.getValue(BranchBlock.LEAFED)) {
                    level.setBlockAndUpdate(blockHit, state.setValue(BranchBlock.LEAFED, false));
                    level.playSound(null, blockHit, SoundEvents.GRASS_BREAK, SoundSource.BLOCKS, 1.0f, 1.0f);
                }
            }
        });
    }
}
