package com.zom.rondacheinfobox;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class RondachePluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(RondachePlugin.class);
		RuneLite.main(args);
	}
}
