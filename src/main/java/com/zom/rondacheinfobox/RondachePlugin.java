package com.zom.rondacheinfobox;

import com.google.inject.Provides;
import javax.inject.Inject;
import lombok.AccessLevel;
import lombok.Getter;
import net.runelite.api.Client;
import net.runelite.api.EquipmentInventorySlot;
import net.runelite.api.Item;
import net.runelite.api.ItemContainer;
import net.runelite.api.events.GameTick;
import net.runelite.api.gameval.InventoryID;
import net.runelite.api.gameval.ItemID;
import net.runelite.api.gameval.VarbitID;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.game.ItemManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.infobox.InfoBoxManager;

@PluginDescriptor(
	name = "Rondache Infobox",
	description = "Shows an infobox with the Rondache's Shield Bash charges",
	tags = {"shield", "rondache", "bash", "charges", "infobox"})
public class RondachePlugin extends Plugin
{
	@Inject
	private Client client;
	@Inject
	private RondacheConfig config;
	@Inject
	private InfoBoxManager infoBoxes;
	@Inject
	private ItemManager items;
	private RondacheInfoBox infoBox;

	@Getter(AccessLevel.PACKAGE)
	private volatile BashState state = BashState.HIDDEN;
	@Getter(AccessLevel.PACKAGE)
	private volatile Integer charges;
	@Getter(AccessLevel.PACKAGE)
	private volatile boolean equipped;

	@Provides
	RondacheConfig provideConfig(ConfigManager manager)
	{
		return manager.getConfig(RondacheConfig.class);
	}

	@Override
	protected void startUp()
	{
		infoBox = new RondacheInfoBox(items.getImage(ItemID.RONDACHE), this);
		infoBoxes.addInfoBox(infoBox);
	}

	@Override
	protected void shutDown()
	{
		infoBoxes.removeInfoBox(infoBox);
		infoBox = null;
	}

	@Subscribe
	public void onGameTick(GameTick event)
	{
		ItemContainer equipment = client.getItemContainer(InventoryID.WORN);
		Item shield = equipment == null ? null : equipment.getItem(EquipmentInventorySlot.SHIELD.getSlotIdx());
		equipped = shield != null && shield.getId() == ItemID.RONDACHE;
		int value = client.getVarbitValue(VarbitID.RONDACHE_CHARGES);
		boolean show = equipped || (config.showUnequipped() && value > 0);
		charges = show ? value : null;
		state = BashState.fromCharges(show, charges);
	}
}
