package net.flugi.whiteboards.item.custom;

import net.flugi.whiteboards.component.ModDataComponentTypes;
import net.flugi.whiteboards.sounds.CustomSounds;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.Level;
import java.util.Objects;
import java.util.Random;

public class WhiteboardItem extends Item {
    public WhiteboardItem(Properties settings) {super(settings);}



    @Override
    public int getUseDuration(ItemStack stack, LivingEntity user) {
        return 1200;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.NONE;
    }

    @Override
    public InteractionResult use(Level world, Player user, InteractionHand hand) {
        if (user.isShiftKeyDown() && hand != InteractionHand.OFF_HAND
                && !(Objects.equals(user.getItemInHand(hand).get(ModDataComponentTypes.WHITEBOARD_TEXT), ""))) {


            user.getItemInHand(hand).set(ModDataComponentTypes.WHITEBOARD_TEXT,"");

            Random r = new Random();
            user.playSound(CustomSounds.ERASE, 0.5f, (8 - r.nextInt(3)) / 10f);

        }
        return ItemUtils.startUsingInstantly(world, user, hand);
    }



}
