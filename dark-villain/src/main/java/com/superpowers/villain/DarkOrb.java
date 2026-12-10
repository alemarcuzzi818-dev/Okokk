package com.superpowers.villain;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;

public class DarkOrb extends Item {
    public DarkOrb() { super(new Item.Properties().stacksTo(1)); }
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 20 * 20, 0));
            player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 20 * 45, 0));
            player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 20 * 20, 0));
            player.getCooldowns().addCooldown(this, 20 * 45);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}