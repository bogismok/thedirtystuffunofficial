package net.mcreator.thedirtystuff.procedures;

import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.Entity;

import net.mcreator.thedirtystuff.network.TheDirtyStuffModVariables;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class MilkDetectProcedure {
	@SubscribeEvent
	public static void onUseItemFinish(LivingEntityUseItemEvent.Finish event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getEntity(), event.getItem());
		}
	}

	public static void execute(Entity entity, ItemStack itemstack) {
		execute(null, entity, itemstack);
	}

	private static void execute(@Nullable Event event, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (itemstack.getItem() == Items.MILK_BUCKET) {
			{
				TheDirtyStuffModVariables.PlayerVariables _vars = entity.getData(TheDirtyStuffModVariables.PLAYER_VARIABLES);
				_vars.joint = false;
				_vars.syncPlayerVariables(entity);
			}
			{
				TheDirtyStuffModVariables.PlayerVariables _vars = entity.getData(TheDirtyStuffModVariables.PLAYER_VARIABLES);
				_vars.cigarette = false;
				_vars.syncPlayerVariables(entity);
			}
			{
				TheDirtyStuffModVariables.PlayerVariables _vars = entity.getData(TheDirtyStuffModVariables.PLAYER_VARIABLES);
				_vars.cigar = false;
				_vars.syncPlayerVariables(entity);
			}
			{
				TheDirtyStuffModVariables.PlayerVariables _vars = entity.getData(TheDirtyStuffModVariables.PLAYER_VARIABLES);
				_vars.cocaine = false;
				_vars.syncPlayerVariables(entity);
			}
			{
				TheDirtyStuffModVariables.PlayerVariables _vars = entity.getData(TheDirtyStuffModVariables.PLAYER_VARIABLES);
				_vars.opium = false;
				_vars.syncPlayerVariables(entity);
			}
			{
				TheDirtyStuffModVariables.PlayerVariables _vars = entity.getData(TheDirtyStuffModVariables.PLAYER_VARIABLES);
				_vars.amphetamine = false;
				_vars.syncPlayerVariables(entity);
			}
			{
				TheDirtyStuffModVariables.PlayerVariables _vars = entity.getData(TheDirtyStuffModVariables.PLAYER_VARIABLES);
				_vars.methamphetamine = false;
				_vars.syncPlayerVariables(entity);
			}
		}
	}
}
