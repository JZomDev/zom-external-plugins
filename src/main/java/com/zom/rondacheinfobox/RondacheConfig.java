package com.zom.rondacheinfobox;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup("rondacheinfobox")
public interface RondacheConfig extends Config
{
	@ConfigItem(
		keyName = "showUnequipped",
		name = "Show when not equipped",
		description = "Keep showing the shield's charges while the Rondache is not equipped. Hidden when it has no charges.",
		position = 0)
	default boolean showUnequipped()
	{
		return true;
	}
}
