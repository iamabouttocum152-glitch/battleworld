package com.battleworld.client;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class WargaState extends LivingEntityRenderState {
	public final AnimationState[] anims = { new AnimationState(), new AnimationState(), new AnimationState(), new AnimationState() };
}
