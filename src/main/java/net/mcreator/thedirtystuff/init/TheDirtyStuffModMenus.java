
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedirtystuff.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;

import net.minecraft.world.inventory.MenuType;
import net.minecraft.core.registries.Registries;

import net.mcreator.thedirtystuff.world.inventory.WorkstationGUIMenu;
import net.mcreator.thedirtystuff.TheDirtyStuffMod;

public class TheDirtyStuffModMenus {
	public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(Registries.MENU, TheDirtyStuffMod.MODID);
	public static final DeferredHolder<MenuType<?>, MenuType<WorkstationGUIMenu>> WORKSTATION_GUI = REGISTRY.register("workstation_gui", () -> IMenuTypeExtension.create(WorkstationGUIMenu::new));
}
