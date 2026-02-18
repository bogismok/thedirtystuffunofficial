
package net.mcreator.thedirtystuff.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class OpiumPackageItem extends Item {
	public OpiumPackageItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}
