package net.flugi.whiteboards.client.rendering.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.flugi.whiteboards.BigBoards;
import net.flugi.whiteboards.component.ModDataComponentTypes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.SubmitNodeCollector;
//import net.minecraft.client.renderer.special.BedSpecialRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.properties.BedPart;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.function.Consumer;

public class WhiteboardRenderer implements SpecialModelRenderer<String> {
    public static final WhiteboardRenderer INSTANCE = new WhiteboardRenderer();
    private final Minecraft client = Minecraft.getInstance();

    //? if <26.1 {
    /*public record Unbaked(Identifier texture) implements SpecialModelRenderer.Unbaked {
    *///?} else {
    public record Unbaked(Identifier texture) implements SpecialModelRenderer.Unbaked<String> {
    //?}

        public static final MapCodec<WhiteboardRenderer.Unbaked> MAP_CODEC = Identifier.CODEC.fieldOf("texture")
                .xmap(WhiteboardRenderer.Unbaked::new, WhiteboardRenderer.Unbaked::texture);


        @Override
        //? if <26.1 {
        /*public @Nullable SpecialModelRenderer bake(BakingContext context) {
        *///?} else {
        public @Nullable SpecialModelRenderer<String> bake(BakingContext context) {
        //?}

            return new WhiteboardRenderer();
        }

        @Override
        public MapCodec<WhiteboardRenderer.Unbaked> type() {
            return MAP_CODEC;
        }
    }

    //? if >1.21.11 {
    @Override
    public void submit(@org.jspecify.annotations.Nullable String object, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, int overlayCoords, boolean hasFoil, int outlineColor) {

        //? } else {

    /*@Override
    public void submit(@org.jspecify.annotations.Nullable String object, ItemDisplayContext itemDisplayContext, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, int overlayCoords, boolean hasFoil, int outlineColor) {


        *///? }

        poseStack.pushPose();
        //matrices.scale(-1/10.8f,-1/10.8f,1/16f);
        //matrices.translate(-17/16f*10.8,-14/16f*10.8,7.49);

        float s = 40/27f; //  size for width == 9  aka x1/0.675
        int width = Minecraft.getInstance().font.width(object);
        if (width > 10) {
            s=  9f /(width/2f);
        }
        poseStack.scale(-1/16f*s,-1/16f*s,1/16f);
        poseStack.translate(-17/s,-8/s-4,7.49f);
        // max width = 18 btw :D

        submitNodeCollector.submitText(
                poseStack,
                0,0,
                Component.literal(object).getVisualOrderText(),
                false,
                Font.DisplayMode.NORMAL,
                lightCoords,
                0xff231e1e,
                0,
                0
        );
        poseStack.popPose();
    }


    @Nullable
    @Override
    public String extractArgument(ItemStack stack) {
        return stack.getOrDefault(ModDataComponentTypes.WHITEBOARD_TEXT,"");
    }

    @Override
    public void getExtents(Consumer consumer) {

    }
}
