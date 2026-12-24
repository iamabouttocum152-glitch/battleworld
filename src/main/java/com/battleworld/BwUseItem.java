package com.battleworld;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class BwUseItem extends Item {
	private final boolean ration;

	public BwUseItem(Item.Properties properties, boolean ration) {
		super(properties);
		this.ration = ration;
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		if (!level.isClientSide()) {
			if (ration) {
				player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 0));
				player.addEffect(new MobEffectInstance(MobEffects.SPEED, 600, 0));
			} else {
				player.removeEffect(MobEffects.POISON);
				player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 600, 0));
			}
			player.getItemInHand(hand).consume(1, player);
		}
		return InteractionResult.SUCCESS;
	}
}
