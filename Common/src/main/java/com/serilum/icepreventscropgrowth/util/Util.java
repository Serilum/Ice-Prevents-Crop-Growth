package com.serilum.icepreventscropgrowth.util;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class Util {
	public static BlockPos getPlantBottomPos(Level level, BlockPos pos, BlockState state) {
		BlockPos plantBottomPos = pos;

		while (level.getBlockState(plantBottomPos.below()).is(state.getBlock())) {
			plantBottomPos = plantBottomPos.below();
		}

		return plantBottomPos;
	}
}
