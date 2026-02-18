
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedirtystuff.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.thedirtystuff.block.entity.WorkstationBlockEntity;
import net.mcreator.thedirtystuff.block.entity.TobaccoSeedsBlockEntity;
import net.mcreator.thedirtystuff.block.entity.OpiumSeedsBlockEntity;
import net.mcreator.thedirtystuff.block.entity.MortarAndPestleBlockEntity;
import net.mcreator.thedirtystuff.block.entity.EphedraSeedsBlockEntity;
import net.mcreator.thedirtystuff.block.entity.CocaineSeedsBlockEntity;
import net.mcreator.thedirtystuff.block.entity.CannabisSeedsBlockEntity;
import net.mcreator.thedirtystuff.block.entity.BoilingFlaskBlockEntity;
import net.mcreator.thedirtystuff.TheDirtyStuffMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class TheDirtyStuffModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, TheDirtyStuffMod.MODID);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<?>> TOBACCO_SEEDS = register("tobacco_seeds", TheDirtyStuffModBlocks.TOBACCO_SEEDS, TobaccoSeedsBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<?>> CANNABIS_SEEDS = register("cannabis_seeds", TheDirtyStuffModBlocks.CANNABIS_SEEDS, CannabisSeedsBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<?>> COCAINE_SEEDS = register("cocaine_seeds", TheDirtyStuffModBlocks.COCAINE_SEEDS, CocaineSeedsBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<?>> OPIUM_SEEDS = register("opium_seeds", TheDirtyStuffModBlocks.OPIUM_SEEDS, OpiumSeedsBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<?>> EPHEDRA_SEEDS = register("ephedra_seeds", TheDirtyStuffModBlocks.EPHEDRA_SEEDS, EphedraSeedsBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<?>> WORKSTATION = register("workstation", TheDirtyStuffModBlocks.WORKSTATION, WorkstationBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<?>> MORTAR_AND_PESTLE = register("mortar_and_pestle", TheDirtyStuffModBlocks.MORTAR_AND_PESTLE, MortarAndPestleBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<?>> BOILING_FLASK = register("boiling_flask", TheDirtyStuffModBlocks.BOILING_FLASK, BoilingFlaskBlockEntity::new);

	private static DeferredHolder<BlockEntityType<?>, BlockEntityType<?>> register(String registryname, DeferredHolder<Block, Block> block, BlockEntityType.BlockEntitySupplier<?> supplier) {
		return REGISTRY.register(registryname, () -> BlockEntityType.Builder.of(supplier, block.get()).build(null));
	}

	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, TOBACCO_SEEDS.get(), (blockEntity, side) -> ((TobaccoSeedsBlockEntity) blockEntity).getItemHandler());
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, CANNABIS_SEEDS.get(), (blockEntity, side) -> ((CannabisSeedsBlockEntity) blockEntity).getItemHandler());
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, COCAINE_SEEDS.get(), (blockEntity, side) -> ((CocaineSeedsBlockEntity) blockEntity).getItemHandler());
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, OPIUM_SEEDS.get(), (blockEntity, side) -> ((OpiumSeedsBlockEntity) blockEntity).getItemHandler());
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, EPHEDRA_SEEDS.get(), (blockEntity, side) -> ((EphedraSeedsBlockEntity) blockEntity).getItemHandler());
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, WORKSTATION.get(), (blockEntity, side) -> ((WorkstationBlockEntity) blockEntity).getItemHandler());
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, MORTAR_AND_PESTLE.get(), (blockEntity, side) -> ((MortarAndPestleBlockEntity) blockEntity).getItemHandler());
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, BOILING_FLASK.get(), (blockEntity, side) -> ((BoilingFlaskBlockEntity) blockEntity).getItemHandler());
	}
}
