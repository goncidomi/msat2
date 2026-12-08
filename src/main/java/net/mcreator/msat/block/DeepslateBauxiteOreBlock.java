package net.mcreator.msat.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class DeepslateBauxiteOreBlock extends Block {
	public DeepslateBauxiteOreBlock() {
		super(BlockBehaviour.Properties.of().strength(4f, 10f).requiresCorrectToolForDrops());
	}
}