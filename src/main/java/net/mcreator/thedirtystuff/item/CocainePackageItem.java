
package net.mcreator.thedirtystuff.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class CocainePackageItem extends Item {
	public CocainePackageItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}
