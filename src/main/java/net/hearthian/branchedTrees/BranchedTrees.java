package net.hearthian.branchedTrees;

import net.fabricmc.api.ModInitializer;

import net.hearthian.branchedTrees.events.Events;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.hearthian.branchedTrees.utils.initializer.initBlockItems;
import static net.hearthian.branchedTrees.utils.initializer.initCreativePlacement;

public class BranchedTrees implements ModInitializer {
	public static final String MOD_ID = "branched-trees";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Branching trees...");
		initBlockItems();
		initCreativePlacement();
//		Events.registerBreak();
		Events.registerBreakAfter();
		Events.registerAttackBlock();
	}
}