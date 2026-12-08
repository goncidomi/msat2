/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.msat.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import net.mcreator.msat.block.*;
import net.mcreator.msat.MsatMod;

public class MsatModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(MsatMod.MODID);
	public static final DeferredBlock<Block> RED_DIAMOND_ORE;
	public static final DeferredBlock<Block> RED_DIAMOND_BLOCK;
	public static final DeferredBlock<Block> DEEPSLATE_RED_DIAMOND_ORE;
	public static final DeferredBlock<Block> BAUXITE_ORE;
	public static final DeferredBlock<Block> DEEPSLATE_BAUXITE_ORE;
	public static final DeferredBlock<Block> ALUMINIUM_BLOCK;
	public static final DeferredBlock<Block> RAW_BAUXITE_BLOCK;
	static {
		RED_DIAMOND_ORE = REGISTRY.register("red_diamond_ore", RedDiamondOreBlock::new);
		RED_DIAMOND_BLOCK = REGISTRY.register("red_diamond_block", RedDiamondBlockBlock::new);
		DEEPSLATE_RED_DIAMOND_ORE = REGISTRY.register("deepslate_red_diamond_ore", DeepslateRedDiamondOreBlock::new);
		BAUXITE_ORE = REGISTRY.register("bauxite_ore", BauxiteoreBlock::new);
		DEEPSLATE_BAUXITE_ORE = REGISTRY.register("deepslate_bauxite_ore", DeepslateBauxiteOreBlock::new);
		ALUMINIUM_BLOCK = REGISTRY.register("aluminium_block", AluminiumBlockBlock::new);
		RAW_BAUXITE_BLOCK = REGISTRY.register("raw_bauxite_block", RawBauxiteBlockBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}