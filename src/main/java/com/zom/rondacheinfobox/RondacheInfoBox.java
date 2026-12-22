package com.zom.rondacheinfobox;

import java.awt.Color;
import java.awt.image.BufferedImage;
import net.runelite.client.ui.overlay.infobox.InfoBox;

/**
 * The Rondache icon with its current charge count.
 */
class RondacheInfoBox extends InfoBox
{
	private static final Color READY_TEXT = new Color(255, 221, 105);
	private static final Color FULL_TEXT = new Color(255, 75, 75);

	private final RondachePlugin plugin;

	RondacheInfoBox(BufferedImage image, RondachePlugin plugin)
	{
		super(image, plugin);
		this.plugin = plugin;
	}

	@Override
	public String getText()
	{
		Integer charges = plugin.getCharges();
		return plugin.getState() == BashState.UNKNOWN || charges == null ? "?" : Integer.toString(charges);
	}

	@Override
	public Color getTextColor()
	{
		if (!plugin.isEquipped())
		{
			return Color.LIGHT_GRAY;
		}
		switch (plugin.getState())
		{
			case FULL:
				return FULL_TEXT;
			case READY:
				return READY_TEXT;
			default:
				return Color.LIGHT_GRAY;
		}
	}

	@Override
	public boolean render()
	{
		return plugin.getState() != BashState.HIDDEN;
	}

	@Override
	public String getTooltip()
	{
		BashState state = plugin.getState();
		Integer charges = plugin.getCharges();
		if (state == BashState.UNKNOWN || charges == null)
		{
			return "Rondache: charge unavailable";
		}
		if (!plugin.isEquipped())
		{
			return "Rondache (not equipped): " + charges + "/" + BashState.MAX_CHARGES + " charges";
		}
		return "Rondache: " + charges + "/" + BashState.MAX_CHARGES + " charges - Shield Bash "
			+ (state.isReady() ? "ready" : "not ready (needs " + BashState.MIN_READY_CHARGES + ")");
	}
}
