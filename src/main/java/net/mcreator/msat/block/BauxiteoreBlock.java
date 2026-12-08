package net.mcreator.msat.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class BauxiteoreBlock extends Block {
	public BauxiteoreBlock() {
		super(BlockBehaviour.Properties.of().strength(3f, 10f).requiresCorrectToolForDrops());
	}
}