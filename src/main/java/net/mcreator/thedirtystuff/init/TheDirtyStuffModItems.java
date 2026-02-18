
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedirtystuff.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.bus.api.IEventBus;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.thedirtystuff.item.TobaccoPackageItem;
import net.mcreator.thedirtystuff.item.TobaccoLeafsPackageItem;
import net.mcreator.thedirtystuff.item.TobaccoLeafsItem;
import net.mcreator.thedirtystuff.item.TobaccoLeafItem;
import net.mcreator.thedirtystuff.item.TobaccoItem;
import net.mcreator.thedirtystuff.item.OpiumPackageItem;
import net.mcreator.thedirtystuff.item.OpiumItem;
import net.mcreator.thedirtystuff.item.OpiumHeadsPackageItem;
import net.mcreator.thedirtystuff.item.OpiumHeadItem;
import net.mcreator.thedirtystuff.item.OpiumBottleItem;
import net.mcreator.thedirtystuff.item.MethamphetaminePackageItem;
import net.mcreator.thedirtystuff.item.MethamphetamineItem;
import net.mcreator.thedirtystuff.item.JointItem;
import net.mcreator.thedirtystuff.item.EphedraStemsPackageItem;
import net.mcreator.thedirtystuff.item.EphedraStemsItem;
import net.mcreator.thedirtystuff.item.EphedraBottleItem;
import net.mcreator.thedirtystuff.item.DriedTobaccoLeafsPackageItem;
import net.mcreator.thedirtystuff.item.DriedTobaccoLeafItem;
import net.mcreator.thedirtystuff.item.CocainePackageItem;
import net.mcreator.thedirtystuff.item.CocaineLeafsPackageItem;
import net.mcreator.thedirtystuff.item.CocaineLeafsItem;
import net.mcreator.thedirtystuff.item.CocaineItem;
import net.mcreator.thedirtystuff.item.CigaretteItem;
import net.mcreator.thedirtystuff.item.CigarItem;
import net.mcreator.thedirtystuff.item.CannabisPackageItem;
import net.mcreator.thedirtystuff.item.CannabisItem;
import net.mcreator.thedirtystuff.item.CannabisBudsPackageItem;
import net.mcreator.thedirtystuff.item.CannabisBudItem;
import net.mcreator.thedirtystuff.item.AmphetaminePackageItem;
import net.mcreator.thedirtystuff.item.AmphetamineItem;
import net.mcreator.thedirtystuff.TheDirtyStuffMod;

public class TheDirtyStuffModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(BuiltInRegistries.ITEM, TheDirtyStuffMod.MODID);
	public static final DeferredHolder<Item, Item> TOBACCO_SEEDS = block(TheDirtyStuffModBlocks.TOBACCO_SEEDS);
	public static final DeferredHolder<Item, Item> CANNABIS_SEEDS = block(TheDirtyStuffModBlocks.CANNABIS_SEEDS);
	public static final DeferredHolder<Item, Item> COCAINE_SEEDS = block(TheDirtyStuffModBlocks.COCAINE_SEEDS);
	public static final DeferredHolder<Item, Item> OPIUM_SEEDS = block(TheDirtyStuffModBlocks.OPIUM_SEEDS);
	public static final DeferredHolder<Item, Item> EPHEDRA_SEEDS = block(TheDirtyStuffModBlocks.EPHEDRA_SEEDS);
	public static final DeferredHolder<Item, Item> TOBACCO_LEAF = REGISTRY.register("tobacco_leaf", () -> new TobaccoLeafItem());
	public static final DeferredHolder<Item, Item> TOBACCO_LEAFS = REGISTRY.register("tobacco_leafs", () -> new TobaccoLeafsItem());
	public static final DeferredHolder<Item, Item> DRIED_TOBACCO_LEAF = REGISTRY.register("dried_tobacco_leaf", () -> new DriedTobaccoLeafItem());
	public static final DeferredHolder<Item, Item> TOBACCO = REGISTRY.register("tobacco", () -> new TobaccoItem());
	public static final DeferredHolder<Item, Item> CANNABIS_BUD = REGISTRY.register("cannabis_bud", () -> new CannabisBudItem());
	public static final DeferredHolder<Item, Item> CANNABIS = REGISTRY.register("cannabis", () -> new CannabisItem());
	public static final DeferredHolder<Item, Item> COCAINE_LEAFS = REGISTRY.register("cocaine_leafs", () -> new CocaineLeafsItem());
	public static final DeferredHolder<Item, Item> OPIUM_HEAD = REGISTRY.register("opium_head", () -> new OpiumHeadItem());
	public static final DeferredHolder<Item, Item> OPIUM_BOTTLE = REGISTRY.register("opium_bottle", () -> new OpiumBottleItem());
	public static final DeferredHolder<Item, Item> EPHEDRA_STEMS = REGISTRY.register("ephedra_stems", () -> new EphedraStemsItem());
	public static final DeferredHolder<Item, Item> EPHEDRA_BOTTLE = REGISTRY.register("ephedra_bottle", () -> new EphedraBottleItem());
	public static final DeferredHolder<Item, Item> CIGARETTE = REGISTRY.register("cigarette", () -> new CigaretteItem());
	public static final DeferredHolder<Item, Item> CIGAR = REGISTRY.register("cigar", () -> new CigarItem());
	public static final DeferredHolder<Item, Item> JOINT = REGISTRY.register("joint", () -> new JointItem());
	public static final DeferredHolder<Item, Item> COCAINE = REGISTRY.register("cocaine", () -> new CocaineItem());
	public static final DeferredHolder<Item, Item> OPIUM = REGISTRY.register("opium", () -> new OpiumItem());
	public static final DeferredHolder<Item, Item> AMPHETAMINE = REGISTRY.register("amphetamine", () -> new AmphetamineItem());
	public static final DeferredHolder<Item, Item> METHAMPHETAMINE = REGISTRY.register("methamphetamine", () -> new MethamphetamineItem());
	public static final DeferredHolder<Item, Item> TOBACCO_LEAFS_PACKAGE = REGISTRY.register("tobacco_leafs_package", () -> new TobaccoLeafsPackageItem());
	public static final DeferredHolder<Item, Item> DRIED_TOBACCO_LEAFS_PACKAGE = REGISTRY.register("dried_tobacco_leafs_package", () -> new DriedTobaccoLeafsPackageItem());
	public static final DeferredHolder<Item, Item> TOBACCO_PACKAGE = REGISTRY.register("tobacco_package", () -> new TobaccoPackageItem());
	public static final DeferredHolder<Item, Item> CANNABIS_BUDS_PACKAGE = REGISTRY.register("cannabis_buds_package", () -> new CannabisBudsPackageItem());
	public static final DeferredHolder<Item, Item> CANNABIS_PACKAGE = REGISTRY.register("cannabis_package", () -> new CannabisPackageItem());
	public static final DeferredHolder<Item, Item> OPIUM_HEADS_PACKAGE = REGISTRY.register("opium_heads_package", () -> new OpiumHeadsPackageItem());
	public static final DeferredHolder<Item, Item> OPIUM_PACKAGE = REGISTRY.register("opium_package", () -> new OpiumPackageItem());
	public static final DeferredHolder<Item, Item> COCAINE_LEAFS_PACKAGE = REGISTRY.register("cocaine_leafs_package", () -> new CocaineLeafsPackageItem());
	public static final DeferredHolder<Item, Item> COCAINE_PACKAGE = REGISTRY.register("cocaine_package", () -> new CocainePackageItem());
	public static final DeferredHolder<Item, Item> EPHEDRA_STEMS_PACKAGE = REGISTRY.register("ephedra_stems_package", () -> new EphedraStemsPackageItem());
	public static final DeferredHolder<Item, Item> AMPHETAMINE_PACKAGE = REGISTRY.register("amphetamine_package", () -> new AmphetaminePackageItem());
	public static final DeferredHolder<Item, Item> METHAMPHETAMINE_PACKAGE = REGISTRY.register("methamphetamine_package", () -> new MethamphetaminePackageItem());
	public static final DeferredHolder<Item, Item> WORKSTATION = block(TheDirtyStuffModBlocks.WORKSTATION);
	public static final DeferredHolder<Item, Item> MORTAR_AND_PESTLE = block(TheDirtyStuffModBlocks.MORTAR_AND_PESTLE);
	public static final DeferredHolder<Item, Item> BOILING_FLASK = block(TheDirtyStuffModBlocks.BOILING_FLASK);

	// Start of user code block custom items
	// End of user code block custom items
	public static void register(IEventBus bus) {
		REGISTRY.register(bus);
	}

	private static DeferredHolder<Item, Item> block(DeferredHolder<Block, Block> block) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
	}
}
