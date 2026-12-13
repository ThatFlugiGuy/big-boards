package net.flugi.whiteboards;

import net.fabricmc.api.ModInitializer;

import net.flugi.whiteboards.component.ModDataComponentTypes;
import net.flugi.whiteboards.event.ModEvents;
import net.flugi.whiteboards.item.ModItems;
import net.flugi.whiteboards.sounds.CustomSounds;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BigBoards implements ModInitializer {
	public static final String MOD_ID = "big-boards";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModItems.init();
		CustomSounds.init();
		ModEvents.init();

		LOGGER.info("big chat is listening");
	}



	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
