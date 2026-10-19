package net.flugi.whiteboards.event;

import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.flugi.whiteboards.BigBoards;
import net.flugi.whiteboards.component.ModDataComponentTypes;
import net.flugi.whiteboards.item.custom.WhiteboardItem;
import net.flugi.whiteboards.sounds.CustomSounds;

import java.util.Random;

public class ModEvents {


    public static void init() {
        Random r = new Random();

        ServerMessageEvents.ALLOW_CHAT_MESSAGE.register((message, sender, params) ->{

            if (sender.getMainHandStack().getItem() instanceof WhiteboardItem ) {
                sender.getMainHandStack().set(ModDataComponentTypes.WHITEBOARD_TEXT, message.getContent().getLiteralString());
                sender.playSound(CustomSounds.WRITE, 0.5f, (8-r.nextInt(3))/10f);

                BigBoards.LOGGER.info("["+sender.getName().getString()+"]: "+ message.getContent().getString());

                return false;
            }



            return true;
        });

    }


}
