package net.flugi.whiteboards.sounds;

import net.flugi.whiteboards.BigBoards;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class CustomSounds {
    private CustomSounds() {}

    public static final SoundEvent WRITE = registerSound("write");
    public static final SoundEvent ERASE = registerSound("erase");


    private static SoundEvent registerSound(String id) {
        Identifier identifier = BigBoards.id(id);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }

    public static void init() {
        BigBoards.LOGGER.info("registering sounds or something");
    }
}
