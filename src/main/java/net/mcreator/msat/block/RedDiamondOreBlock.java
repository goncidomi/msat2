package net.mcreator.msat.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class RedDiamondOreBlock extends Block {
	public RedDiamondOreBlock() {
		super(BlockBehaviour.Properties.of().strength(3f, 10f).requiresCorrectToolForDrops());
	}
}