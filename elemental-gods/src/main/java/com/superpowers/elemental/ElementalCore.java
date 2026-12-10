package com.superpowers.elemental;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;

public class ElementalCore extends Item {
    public ElementalCore() { super(new Item.Properties().stacksTo(1)); }
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 30, 1));
            player.addEffect(new MobEffectInstance(MobEffects.JUMP, 20 * 30, 1));
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 30, 0));
            player.getCooldowns().addCooldown(this, 20 * 30);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}