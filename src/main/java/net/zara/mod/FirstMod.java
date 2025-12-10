package net.zara.mod;

import net.fabricmc.api.ModInitializer;

import net.zara.mod.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FirstMod implements ModInitializer {
	public static final String MOD_ID = "firstmod";


	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

        ModItems.registerModItems();
		LOGGER.info("Hello Fabric world!");
	}
}