package net.flugi.whiteboards;

import com.mojang.serialization.MapCodec;
import net.fabricmc.api.ClientModInitializer;
import net.flugi.whiteboards.client.rendering.item.WhiteboardRenderer;
//? if >26.3 {
/*import net.minecraft.client.core.registries.ClientRegistries;
*///? }
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;



public class BigBoardsClient implements ClientModInitializer {


    @Override
    public void onInitializeClient() {
        //? if <26.4 {
        SpecialModelRenderers.ID_MAPPER.put(
                Identifier.fromNamespaceAndPath(BigBoards.MOD_ID, "test"),
                WhiteboardRenderer.Unbaked.MAP_CODEC);
        }
        //?} else {
        /*Registry.register(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, "test", WhiteboardRenderer.Unbaked.MAP_CODEC);
        *///?}
    }
}
