package com.battleworld.client;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class AnjingModel extends EntityModel<BwState> {
	private static final AnimationDefinition MOVE_0 = AnimationDefinition.Builder.withLength(1.2f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.35f, KeyframeAnimations.posVec(0.0f, 0.0f, 4.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.posVec(0.0f, 0.0f, -7.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.35f, KeyframeAnimations.degreeVec(-25.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(12.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.35f, KeyframeAnimations.posVec(0.0f, 0.0f, 4.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.posVec(0.0f, 0.0f, -7.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("rahang", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.35f, KeyframeAnimations.degreeVec(45.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(-4.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("rahang", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.35f, KeyframeAnimations.posVec(0.0f, 0.0f, 4.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.posVec(0.0f, 0.0f, -7.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ekor", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.35f, KeyframeAnimations.posVec(0.0f, 0.0f, 4.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.posVec(0.0f, 0.0f, -7.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_dl", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.35f, KeyframeAnimations.posVec(0.0f, 0.0f, 4.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.posVec(0.0f, 0.0f, -7.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_dr", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.35f, KeyframeAnimations.posVec(0.0f, 0.0f, 4.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.posVec(0.0f, 0.0f, -7.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_bl", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.35f, KeyframeAnimations.posVec(0.0f, 0.0f, 4.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.posVec(0.0f, 0.0f, -7.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_br", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.35f, KeyframeAnimations.posVec(0.0f, 0.0f, 4.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.posVec(0.0f, 0.0f, -7.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_1 = AnimationDefinition.Builder.withLength(2.0f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-8.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.degreeVec(-25.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.degreeVec(18.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.posVec(0.0f, 18.0f, -16.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.posVec(0.0f, 0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.posVec(0.0f, 0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.posVec(0.0f, 18.0f, -16.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.posVec(0.0f, 0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.posVec(0.0f, 0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("rahang", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.degreeVec(40.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("rahang", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.posVec(0.0f, 18.0f, -16.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.posVec(0.0f, 0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.posVec(0.0f, 0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ekor", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.posVec(0.0f, 18.0f, -16.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.posVec(0.0f, 0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.posVec(0.0f, 0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_dl", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(30.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.degreeVec(-70.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.degreeVec(10.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_dl", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.posVec(0.0f, 18.0f, -16.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.posVec(0.0f, 0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.posVec(0.0f, 0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_dr", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(30.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.degreeVec(-70.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.degreeVec(10.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_dr", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.posVec(0.0f, 18.0f, -16.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.posVec(0.0f, 0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.posVec(0.0f, 0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_bl", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-20.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.degreeVec(65.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_bl", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.posVec(0.0f, 18.0f, -16.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.posVec(0.0f, 0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.posVec(0.0f, 0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_br", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-20.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.degreeVec(65.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_br", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.posVec(0.0f, 18.0f, -16.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.posVec(0.0f, 0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.posVec(0.0f, 0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_2 = AnimationDefinition.Builder.withLength(2.0f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(-12.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.degreeVec(-12.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(-70.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.degreeVec(-70.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("rahang", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(35.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.degreeVec(35.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("rahang", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ekor", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(40.0f, -25.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.9f, KeyframeAnimations.degreeVec(40.0f, 25.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.degreeVec(40.0f, -25.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ekor", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_dl", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_dr", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_bl", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_br", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private final KeyframeAnimation[] baked;

	public AnjingModel(ModelPart root) {
		super(root);
		baked = new KeyframeAnimation[] { MOVE_0.bake(root), MOVE_1.bake(root), MOVE_2.bake(root) };
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition badan = root.addOrReplaceChild("badan", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.5f, -5.0f, -7.0f, 9f, 8f, 10f)
				.texOffs(38, 0).addBox(-3.5f, -3.0f, 2.0f, 7f, 6f, 8f)
				.texOffs(68, 0).addBox(-1.0f, -7.5f, -7.0f, 2f, 3f, 12f)
				.texOffs(96, 0).addBox(4.5f, -3.5f, -5.0f, 1f, 5f, 6f),
				PartPose.offset(0f, 13f, 0f));
		PartDefinition kepala = root.addOrReplaceChild("kepala", CubeListBuilder.create()
				.texOffs(110, 0).addBox(-3.5f, -5.5f, -6.0f, 7f, 7f, 6f)
				.texOffs(136, 0).addBox(-2.0f, -1.5f, -10.5f, 4f, 3f, 5f)
				.texOffs(154, 0).addBox(-3.5f, -9.0f, -3.0f, 2f, 4f, 2f)
				.texOffs(162, 0).addBox(1.5f, -9.0f, -3.0f, 2f, 4f, 2f)
				.texOffs(170, 0).addBox(-2.75f, -3.75f, -6.45f, 1.5f, 1.5f, 0.5f)
				.texOffs(176, 0).addBox(1.25f, -3.75f, -6.45f, 1.5f, 1.5f, 0.5f),
				PartPose.offset(0f, 10f, -7f));
		PartDefinition rahang = root.addOrReplaceChild("rahang", CubeListBuilder.create()
				.texOffs(182, 0).addBox(-2.0f, 0.75f, -7.0f, 4f, 1.5f, 6f)
				.texOffs(202, 0).addBox(-1.85f, -0.75f, -6.35f, 0.7f, 1.5f, 0.7f)
				.texOffs(206, 0).addBox(1.15f, -0.75f, -6.35f, 0.7f, 1.5f, 0.7f),
				PartPose.offset(0f, 11f, -11f));
		PartDefinition ekor = root.addOrReplaceChild("ekor", CubeListBuilder.create()
				.texOffs(210, 0).addBox(-1.5f, -2.5f, -0.5f, 3f, 3f, 9f)
				.texOffs(234, 0).addBox(-1.0f, -4.0f, 6.5f, 2f, 2f, 5f),
				PartPose.offset(0f, 11f, 9f));
		PartDefinition kaki_dl = root.addOrReplaceChild("kaki_dl", CubeListBuilder.create()
				.texOffs(0, 18).addBox(-1.5f, -0.5f, -1.5f, 3f, 9f, 3f)
				.texOffs(12, 18).addBox(-1.75f, 7.0f, -3.25f, 3.5f, 2f, 4.5f),
				PartPose.offset(-3.5f, 15f, -5f));
		PartDefinition kaki_dr = root.addOrReplaceChild("kaki_dr", CubeListBuilder.create()
				.texOffs(30, 18).addBox(-1.5f, -0.5f, -1.5f, 3f, 9f, 3f)
				.texOffs(42, 18).addBox(-1.75f, 7.0f, -3.25f, 3.5f, 2f, 4.5f),
				PartPose.offset(3.5f, 15f, -5f));
		PartDefinition kaki_bl = root.addOrReplaceChild("kaki_bl", CubeListBuilder.create()
				.texOffs(60, 18).addBox(-1.5f, -0.5f, -1.5f, 3f, 9f, 3f)
				.texOffs(72, 18).addBox(-1.75f, 7.0f, -3.25f, 3.5f, 2f, 4.5f),
				PartPose.offset(-3f, 15f, 7f));
		PartDefinition kaki_br = root.addOrReplaceChild("kaki_br", CubeListBuilder.create()
				.texOffs(90, 18).addBox(-1.5f, -0.5f, -1.5f, 3f, 9f, 3f)
				.texOffs(102, 18).addBox(-1.75f, 7.0f, -3.25f, 3.5f, 2f, 4.5f),
				PartPose.offset(3f, 15f, 7f));
		return LayerDefinition.create(mesh, 256, 32);
	}

	@Override
	public void setupAnim(BwState state) {
		super.setupAnim(state);
		float a2 = net.minecraft.util.Mth.cos(state.walkAnimationPos * 0.8f) * state.walkAnimationSpeed;
		root().getChild("kaki_dl").xRot += a2;
		root().getChild("kaki_br").xRot += a2;
		root().getChild("kaki_dr").xRot -= a2;
		root().getChild("kaki_bl").xRot -= a2;
		root().getChild("ekor").yRot += net.minecraft.util.Mth.sin(state.ageInTicks * 0.3f) * 0.3f;
		for (int i = 0; i < baked.length; i++) {
			baked[i].apply(state.anims[i], state.ageInTicks);
		}
	}
}
