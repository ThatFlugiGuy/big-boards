package net.flugi.whiteboards.mixin;


import net.flugi.whiteboards.BigBoards;
import net.flugi.whiteboards.item.custom.WhiteboardItem;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
//import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidModel.class)
public abstract class TheMixThatHold<T extends HumanoidRenderState> {

    @Shadow public ModelPart rightArm;
    @Shadow public ModelPart leftArm;


    @Shadow public abstract ModelPart getArm(HumanoidArm arm);

    @Inject(
            method = "poseRightArm(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V",
            at = @At("TAIL")
    )
    private void beholdMyConfusion(T state, CallbackInfo ci)  {

        HumanoidArm OFFARM = switch (state.mainArm) {
            case LEFT -> HumanoidArm.RIGHT;
            case RIGHT -> HumanoidArm.LEFT;
        };

        ItemStack heldStack = state.getMainHandItemStack();
        ItemStack offStack = state.getUseItemStackForArm(OFFARM);
        if (heldStack.getItem() instanceof WhiteboardItem) {

            if (state.isUsingItem && !state.isCrouching) {
                this.rightArm.xRot =  (float) Math.PI;
                this.rightArm.yRot =  0f;
                this.rightArm.zRot = -(45/360f) * (float) Math.PI;

                this.leftArm.xRot = (float) Math.PI;
                this.leftArm.yRot = 0f;
                this.leftArm.zRot = (45/360f) * (float) Math.PI;

                return;
            }
            this.rightArm.xRot = -51f;
            this.rightArm.yRot = 38f;
            this.rightArm.zRot = -12f;

            this.leftArm.xRot = -51f;
            this.leftArm.yRot = -38f;
            this.leftArm.zRot = 12f;
        } else if (offStack.getItem() instanceof WhiteboardItem && !state.isCrouching) {
            this.getArm(OFFARM).xRot = (float) Math.PI;
            this.getArm(OFFARM).yRot = 0f;
            this.getArm(OFFARM).zRot = (OFFARM == HumanoidArm.RIGHT ? -1 : 1) * (45/360f) * (float) Math.PI;
        }


    }


    @Inject(
            method = "setupAttackAnimation(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    protected void setAngles(T state, CallbackInfo ci) {
        HumanoidArm OFFARM = switch (state.mainArm) {
            case LEFT -> HumanoidArm.RIGHT;
            case RIGHT -> HumanoidArm.LEFT;
        };

        ItemStack heldStack = state.getMainHandItemStack();
        ItemStack offStack = state.getUseItemStackForArm(OFFARM);

        if ( heldStack.getItem() instanceof WhiteboardItem || offStack.getItem() instanceof WhiteboardItem ) {
            ci.cancel();
        }
    }
}
