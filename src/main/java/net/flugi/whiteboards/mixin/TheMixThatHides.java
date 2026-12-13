package net.flugi.whiteboards.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.flugi.whiteboards.item.custom.WhiteboardItem;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
//? if >1.21.11 {
/*import net.minecraft.client.renderer.state.level.CameraRenderState;
*///? } else {
import net.minecraft.client.renderer.state.CameraRenderState;
//? }
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public class TheMixThatHides {

    @Inject(
            //? if >1.21.11 {
            /*method = "Lnet/minecraft/client/renderer/entity/player/AvatarRenderer;submitNameDisplay(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
            *///?} else{
            method = "Lnet/minecraft/client/renderer/entity/player/AvatarRenderer;submitNameTag(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
            //? }
            at = @At("HEAD"),
            cancellable = true)
            //? if >1.21.11 {
    /*protected void submitNameDisplay(
            *///?} else{
    protected void submitNameTag(
            //? }
            AvatarRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera, CallbackInfo ci
    ) {
        HumanoidArm OFFARM = switch (state.mainArm) {
            case LEFT -> HumanoidArm.RIGHT;
            case RIGHT -> HumanoidArm.LEFT;
        };

        ItemStack heldStack = state.getMainHandItemStack();
        ItemStack offStack = state.getUseItemStackForArm(OFFARM);

        if (((heldStack.getItem() instanceof WhiteboardItem && state.isUsingItem) || offStack.getItem() instanceof WhiteboardItem ) && !state.isCrouching ) {
            ci.cancel();
        }
    }

}
