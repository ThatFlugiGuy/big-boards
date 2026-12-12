package net.flugi.whiteboards;

import com.mojang.serialization.MapCodec;
import net.fabricmc.api.ClientModInitializer;
import net.flugi.whiteboards.client.rendering.item.WhiteboardRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraft.resources.Identifier;

public class BigBoardsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        SpecialModelRenderers.ID_MAPPER.put(
                Identifier.fromNamespaceAndPath(BigBoards.MOD_ID, "test"),
                WhiteboardRenderer.Unbaked.MAP_CODEC);
        }
}
