/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.msat.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.msat.item.*;
import net.mcreator.msat.MsatMod;

public class MsatModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(MsatMod.MODID);
	public static final DeferredItem<Item> COPPER_SWORD;
	public static final DeferredItem<Item> RED_DIAMOND_SWORDS;
	public static final DeferredItem<Item> RED_DIAMOND_ORE;
	public static final DeferredItem<Item> RED_DIAMOND_BLOCK;
	public static final DeferredItem<Item> RED_DIAMOND;
	public static final DeferredItem<Item> DEEPSLATE_RED_DIAMOND_ORE;
	public static final DeferredItem<Item> RED_DIAMOND_PICKAXE;
	public static final DeferredItem<Item> RED_DIAMOND_AXE;
	public static final DeferredItem<Item> RED_DIAMONDHOE;
	public static final DeferredItem<Item> RED_DIAMONDSHOVEL;
	public static final DeferredItem<Item> COPPER_SHOVEL;
	public static final DeferredItem<Item> COPPER_AXE;
	public static final DeferredItem<Item> COPPER_PICKAXE;
	public static final DeferredItem<Item> COPPER_HOE;
	public static final DeferredItem<Item> BAUXITE_ORE;
	public static final DeferredItem<Item> DEEPSLATE_BAUXITE_ORE;
	public static final DeferredItem<Item> ALUMINIUM_INGOT;
	public static final DeferredItem<Item> ALUMINIUM_SHOVEL;
	public static final DeferredItem<Item> ALUMINIUM_SWORD;
	public static final DeferredItem<Item> ALUMINIUM_NUGGET;
	public static final DeferredItem<Item> ALUMINIUM_BLOCK;
	public static final DeferredItem<Item> ALUMINIUM_HOE;
	public static final DeferredItem<Item> RAW_BAUXITE_BLOCK;
	public static final DeferredItem<Item> ALUMINIUM_AXE;
	public static final DeferredItem<Item> ALUMINIUM_PICKAXE;
	public static final DeferredItem<Item> RAW_BAUXITE;
	public static final DeferredItem<Item> BRONZE_HELMET;
	public static final DeferredItem<Item> BRONZE_CHESTPLATE;
	public static final DeferredItem<Item> BRONZE_LEGGINGS;
	public static final DeferredItem<Item> BRONZE_BOOTS;
	public static final DeferredItem<Item> ALUMINIUM_DUST;
	public static final DeferredItem<Item> ALUMINIUM_BRONZE;
	public static final DeferredItem<Item> ALUMINIUM_BRONZE_DUST;
	public static final DeferredItem<Item> COPPER_DUST;
	static {
		COPPER_SWORD = REGISTRY.register("copper_sword", CopperSwordItem::new);
		RED_DIAMOND_SWORDS = REGISTRY.register("red_diamond_swords", RedDiamondSwordsItem::new);
		RED_DIAMOND_ORE = block(MsatModBlocks.RED_DIAMOND_ORE);
		RED_DIAMOND_BLOCK = block(MsatModBlocks.RED_DIAMOND_BLOCK);
		RED_DIAMOND = REGISTRY.register("red_diamond", RedDiamondItem::new);
		DEEPSLATE_RED_DIAMOND_ORE = block(MsatModBlocks.DEEPSLATE_RED_DIAMOND_ORE);
		RED_DIAMOND_PICKAXE = REGISTRY.register("red_diamond_pickaxe", RedDiamondPickaxeItem::new);
		RED_DIAMOND_AXE = REGISTRY.register("red_diamond_axe", RedDiamondAxeItem::new);
		RED_DIAMONDHOE = REGISTRY.register("red_diamondhoe", RedDiamondhoeItem::new);
		RED_DIAMONDSHOVEL = REGISTRY.register("red_diamondshovel", RedDiamondshovelItem::new);
		COPPER_SHOVEL = REGISTRY.register("copper_shovel", CopperShovelItem::new);
		COPPER_AXE = REGISTRY.register("copper_axe", CopperAxeItem::new);
		COPPER_PICKAXE = REGISTRY.register("copper_pickaxe", CopperpickaxeItem::new);
		COPPER_HOE = REGISTRY.register("copper_hoe", CopperhoeItem::new);
		BAUXITE_ORE = block(MsatModBlocks.BAUXITE_ORE);
		DEEPSLATE_BAUXITE_ORE = block(MsatModBlocks.DEEPSLATE_BAUXITE_ORE);
		ALUMINIUM_INGOT = REGISTRY.register("aluminium_ingot", AluminiumIngotItem::new);
		ALUMINIUM_SHOVEL = REGISTRY.register("aluminium_shovel", AluminiumShovelItem::new);
		ALUMINIUM_SWORD = REGISTRY.register("aluminium_sword", AluminiumSwordItem::new);
		ALUMINIUM_NUGGET = REGISTRY.register("aluminium_nugget", AluminiumNuggetItem::new);
		ALUMINIUM_BLOCK = block(MsatModBlocks.ALUMINIUM_BLOCK);
		ALUMINIUM_HOE = REGISTRY.register("aluminium_hoe", AluminiumHoeItem::new);
		RAW_BAUXITE_BLOCK = block(MsatModBlocks.RAW_BAUXITE_BLOCK);
		ALUMINIUM_AXE = REGISTRY.register("aluminium_axe", AluminiumAxeItem::new);
		ALUMINIUM_PICKAXE = REGISTRY.register("aluminium_pickaxe", AluminiumPickaxeItem::new);
		RAW_BAUXITE = REGISTRY.register("raw_bauxite", RawBauxiteItem::new);
		BRONZE_HELMET = REGISTRY.register("bronze_helmet", BronzeItem.Helmet::new);
		BRONZE_CHESTPLATE = REGISTRY.register("bronze_chestplate", BronzeItem.Chestplate::new);
		BRONZE_LEGGINGS = REGISTRY.register("bronze_leggings", BronzeItem.Leggings::new);
		BRONZE_BOOTS = REGISTRY.register("bronze_boots", BronzeItem.Boots::new);
		ALUMINIUM_DUST = REGISTRY.register("aluminium_dust", AluminiumdustItem::new);
		ALUMINIUM_BRONZE = REGISTRY.register("aluminium_bronze", AluminiumBronzeItem::new);
		ALUMINIUM_BRONZE_DUST = REGISTRY.register("aluminium_bronze_dust", AluminiumBronzeDustItem::new);
		COPPER_DUST = REGISTRY.register("copper_dust", CopperDustItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}
}