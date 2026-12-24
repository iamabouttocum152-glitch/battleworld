package com.battleworld.client;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class BwState extends LivingEntityRenderState {
	public int variant;
	public final AnimationState[] anims = { new AnimationState(), new AnimationState(), new AnimationState() };
}
