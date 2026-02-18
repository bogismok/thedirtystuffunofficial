
package net.mcreator.thedirtystuff.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class CannabisPackageItem extends Item {
	public CannabisPackageItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}
