package net.mcreator.thedirtystuff.procedures;

import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.common.extensions.ILevelExtension;
import net.neoforged.neoforge.capabilities.Capabilities;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;

public class BoilingFlaskOnRandomClientDisplayTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (new Object() {
			public int getAmount(LevelAccessor world, BlockPos pos, int slotid) {
				if (world instanceof ILevelExtension _ext) {
					IItemHandler _itemHandler = _ext.getCapability(Capabilities.ItemHandler.BLOCK, pos, null);
					if (_itemHandler != null)
						return _itemHandler.getStackInSlot(slotid).getCount();
				}
				return 0;
			}
		}.getAmount(world, BlockPos.containing(x, y, z), 0) > 0) {
			world.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, (x + 0.5), (y + 1), (z + 0.5), (Mth.nextDouble(RandomSource.create(), 0, 0.01)), 0.05, (Mth.nextDouble(RandomSource.create(), 0, 0.01)));
			world.addParticle(ParticleTypes.FLAME, (x + 0.5), (y + 0.1), (z + 0.5), 0, 0, 0);
		}
	}
}
