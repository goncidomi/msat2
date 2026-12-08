package net.mcreator.msat.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class DeepslateRedDiamondOreBlock extends Block {
	public DeepslateRedDiamondOreBlock() {
		super(BlockBehaviour.Properties.of().strength(4f, 10f).requiresCorrectToolForDrops());
	}
}