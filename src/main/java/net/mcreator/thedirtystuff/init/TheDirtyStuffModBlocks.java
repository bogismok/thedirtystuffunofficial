
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedirtystuff.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.thedirtystuff.block.WorkstationBlock;
import net.mcreator.thedirtystuff.block.TobaccoSeedsBlock;
import net.mcreator.thedirtystuff.block.OpiumSeedsBlock;
import net.mcreator.thedirtystuff.block.MortarAndPestleBlock;
import net.mcreator.thedirtystuff.block.EphedraSeedsBlock;
import net.mcreator.thedirtystuff.block.CocaineSeedsBlock;
import net.mcreator.thedirtystuff.block.CannabisSeedsBlock;
import net.mcreator.thedirtystuff.block.BoilingFlaskBlock;
import net.mcreator.thedirtystuff.TheDirtyStuffMod;

public class TheDirtyStuffModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK, TheDirtyStuffMod.MODID);
	public static final DeferredHolder<Block, Block> TOBACCO_SEEDS = REGISTRY.register("tobacco_seeds", () -> new TobaccoSeedsBlock());
	public static final DeferredHolder<Block, Block> CANNABIS_SEEDS = REGISTRY.register("cannabis_seeds", () -> new CannabisSeedsBlock());
	public static final DeferredHolder<Block, Block> COCAINE_SEEDS = REGISTRY.register("cocaine_seeds", () -> new CocaineSeedsBlock());
	public static final DeferredHolder<Block, Block> OPIUM_SEEDS = REGISTRY.register("opium_seeds", () -> new OpiumSeedsBlock());
	public static final DeferredHolder<Block, Block> EPHEDRA_SEEDS = REGISTRY.register("ephedra_seeds", () -> new EphedraSeedsBlock());
	public static final DeferredHolder<Block, Block> WORKSTATION = REGISTRY.register("workstation", () -> new WorkstationBlock());
	public static final DeferredHolder<Block, Block> MORTAR_AND_PESTLE = REGISTRY.register("mortar_and_pestle", () -> new MortarAndPestleBlock());
	public static final DeferredHolder<Block, Block> BOILING_FLASK = REGISTRY.register("boiling_flask", () -> new BoilingFlaskBlock());
	// Start of user code block custom blocks
	// End of user code block custom blocks
}
