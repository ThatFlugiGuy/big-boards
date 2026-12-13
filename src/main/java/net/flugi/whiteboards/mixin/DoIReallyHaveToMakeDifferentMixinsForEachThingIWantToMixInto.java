package net.flugi.whiteboards.mixin;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.flugi.whiteboards.item.custom.WhiteboardItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin (ItemInHandLayer.class)
public class DoIReallyHaveToMakeDifferentMixinsForEachThingIWantToMixInto<S extends ArmedEntityRenderState, M extends EntityModel<S> & ArmedModel> {
    @Inject(
            method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/ArmedEntityRenderState;FF)V",
            at = @At("HEAD")
    )
    public void render(PoseStack matrixStack, SubmitNodeCollector orderedRenderCommandQueue, int i, S armedEntityRenderState, float f, float g, CallbackInfo ci) {
        HumanoidArm OFFARM = switch (armedEntityRenderState.mainArm) {
            case LEFT -> HumanoidArm.RIGHT;
            case RIGHT -> HumanoidArm.LEFT;
        };

        ItemStack heldStack = armedEntityRenderState.getMainHandItemStack();
        ItemStack offStack = armedEntityRenderState.getUseItemStackForArm(OFFARM);

        //? if <26.3 {
        if (heldStack.getItem() instanceof WhiteboardItem && armedEntityRenderState.ticksUsingItem(armedEntityRenderState.mainArm) > 0 && !armedEntityRenderState.isDiscrete) {
            matrixStack.mulPose(Axis.XP.rotationDegrees(135f));
            matrixStack.mulPose(Axis.YP.rotationDegrees(10F));
            matrixStack.mulPose(Axis.ZN.rotationDegrees(17.0f));
            matrixStack.translate(-0.40, 0.95, 0.5f);
        } else if (offStack.getItem() instanceof WhiteboardItem && !armedEntityRenderState.isDiscrete) {
            matrixStack.mulPose(Axis.XP.rotationDegrees(135f));
            matrixStack.mulPose(Axis.YP.rotationDegrees(-10f));
            matrixStack.mulPose(Axis.ZN.rotationDegrees(-17.0f));
            matrixStack.translate(0.5, 0.95, 0.5f);

        }
        //? } else {

        /*if (heldStack.getItem() instanceof WhiteboardItem && armedEntityRenderState.ticksUsingItem(armedEntityRenderState.mainArm) > 0 && !armedEntityRenderState.isDiscrete) {
            matrixStack.rotate(Axis.XP, 135 * (float) (Math.PI / 180.0));
            matrixStack.rotate(Axis.YP, 10 * (float) (Math.PI / 180.0));
            matrixStack.rotate(Axis.ZN, 17 * (float) (Math.PI / 180.0));
            matrixStack.translate(-0.40, 0.95, 0.5f);
        } else if (offStack.getItem() instanceof WhiteboardItem && !armedEntityRenderState.isDiscrete) {
            matrixStack.rotate(Axis.XP, 135 * (float) (Math.PI / 180.0));
            matrixStack.rotate(Axis.YP, -10 * (float) (Math.PI / 180.0));
            matrixStack.rotate(Axis.ZN, -17 * (float) (Math.PI / 180.0));
            matrixStack.translate(0.5, 0.95, 0.5f);

        }
        *///? }

    }

}
