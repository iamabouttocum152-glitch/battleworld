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

public class GergasiModel extends EntityModel<BwState> {
	private static final AnimationDefinition MOVE_0 = AnimationDefinition.Builder.withLength(2.0f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(15.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.degreeVec(-15.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.degreeVec(35.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.4f, KeyframeAnimations.degreeVec(30.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.posVec(0.0f, 14.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.posVec(0.0f, -4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("lengan_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(30.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.degreeVec(-170.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.degreeVec(-30.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.4f, KeyframeAnimations.degreeVec(-30.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("lengan_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(30.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.degreeVec(-170.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.degreeVec(-30.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.4f, KeyframeAnimations.degreeVec(-30.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.posVec(0.0f, 14.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.posVec(0.0f, -4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.posVec(0.0f, 14.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.posVec(0.0f, -4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_1 = AnimationDefinition.Builder.withLength(2.2f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(40.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.degreeVec(-20.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.degreeVec(25.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.posVec(0.0f, -4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.posVec(0.0f, 0.0f, -5.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(-20.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("lengan_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(-45.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.degreeVec(-175.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.degreeVec(-50.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("lengan_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(-45.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.degreeVec(-175.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.degreeVec(-50.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.posVec(0.0f, -4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.posVec(0.0f, 0.0f, -5.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.posVec(0.0f, -4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.posVec(0.0f, 0.0f, -5.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_2 = AnimationDefinition.Builder.withLength(2.8f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(12.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(12.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.8f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.8f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(25.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(25.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.8f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("lengan_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-95.0f, -45.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(-95.0f, -45.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.8f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("lengan_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-95.0f, 45.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(-95.0f, 45.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.8f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.8f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.8f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private final KeyframeAnimation[] baked;

	public GergasiModel(ModelPart root) {
		super(root);
		baked = new KeyframeAnimation[] { MOVE_0.bake(root), MOVE_1.bake(root), MOVE_2.bake(root) };
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition badan = root.addOrReplaceChild("badan", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-11.0f, -16.0f, -6.5f, 22f, 16f, 13f)
				.texOffs(70, 0).addBox(-7.0f, -1.0f, -5.0f, 14f, 8f, 10f)
				.texOffs(118, 0).addBox(-9.5f, -23.5f, 0.5f, 5f, 9f, 5f)
				.texOffs(138, 0).addBox(-1.0f, -27.5f, 3.0f, 4f, 13f, 4f)
				.texOffs(154, 0).addBox(5.5f, -21.5f, 0.5f, 5f, 7f, 5f)
				.texOffs(174, 0).addBox(-4.0f, -10.0f, -7.5f, 8f, 6f, 1f)
				.texOffs(192, 0).addBox(-10.5f, -14.0f, -8.0f, 7f, 6f, 2f)
				.texOffs(210, 0).addBox(3.5f, -14.0f, -8.0f, 7f, 6f, 2f)
				.texOffs(228, 0).addBox(-5.0f, -2.0f, -6.0f, 10f, 2f, 1f)
				.texOffs(0, 29).addBox(-5.0f, -5.0f, -6.0f, 10f, 2f, 1f)
				.texOffs(22, 29).addBox(-8.0f, 4.5f, -5.5f, 16f, 3f, 11f)
				.texOffs(76, 29).addBox(-6.5f, 7.0f, -6.5f, 5f, 8f, 1f)
				.texOffs(88, 29).addBox(-1.5f, -28.5f, 3.5f, 3f, 7f, 3f)
				.texOffs(100, 29).addBox(-14.0f, -20.0f, -4.0f, 6f, 4f, 8f)
				.texOffs(128, 29).addBox(8.0f, -20.0f, -4.0f, 6f, 4f, 8f),
				PartPose.offset(0f, 4f, 0f));
		PartDefinition kaki_kiri = root.addOrReplaceChild("kaki_kiri", CubeListBuilder.create()
				.texOffs(210, 70).addBox(-5.0f, 0.0f, -4.5f, 8f, 10f, 9f)
				.texOffs(0, 93).addBox(-5.5f, 10.0f, -8.0f, 9f, 4f, 12f),
				PartPose.offset(-5f, 10f, 0f));
		PartDefinition kaki_kanan = root.addOrReplaceChild("kaki_kanan", CubeListBuilder.create()
				.texOffs(42, 93).addBox(-3.0f, 0.0f, -4.5f, 8f, 10f, 9f)
				.texOffs(76, 93).addBox(-3.5f, 10.0f, -8.0f, 9f, 4f, 12f),
				PartPose.offset(5f, 10f, 0f));
		PartDefinition kepala = badan.addOrReplaceChild("kepala", CubeListBuilder.create()
				.texOffs(156, 29).addBox(-5.0f, -8.5f, -6.5f, 10f, 9f, 9f)
				.texOffs(194, 29).addBox(-5.5f, -1.5f, -7.5f, 11f, 3f, 5f)
				.texOffs(226, 29).addBox(-3.5f, -6.75f, -6.85f, 2f, 1.5f, 0.5f)
				.texOffs(232, 29).addBox(1.5f, -6.75f, -6.85f, 2f, 1.5f, 0.5f)
				.texOffs(0, 47).addBox(-5.5f, -9.0f, -7.0f, 11f, 2f, 6f)
				.texOffs(34, 47).addBox(-4.0f, -0.5f, -7.5f, 2f, 3f, 1f)
				.texOffs(40, 47).addBox(2.0f, -0.5f, -7.5f, 2f, 3f, 1f)
				.texOffs(46, 47).addBox(-6.5f, -12.5f, -2.0f, 2f, 5f, 2f)
				.texOffs(54, 47).addBox(4.5f, -12.5f, -2.0f, 2f, 5f, 2f),
				PartPose.offset(0f, -15f, -4f));
		PartDefinition lengan_kiri = badan.addOrReplaceChild("lengan_kiri", CubeListBuilder.create()
				.texOffs(62, 47).addBox(-6.0f, -3.0f, -4.5f, 8f, 10f, 9f)
				.texOffs(96, 47).addBox(-8.5f, 6.5f, -6.0f, 9f, 13f, 10f)
				.texOffs(134, 47).addBox(-10.0f, 18.5f, -8.0f, 12f, 9f, 12f)
				.texOffs(182, 47).addBox(-9.5f, 26.5f, -8.0f, 11f, 3f, 4f)
				.texOffs(212, 47).addBox(-8.5f, -6.5f, -1.5f, 3f, 7f, 3f)
				.texOffs(224, 47).addBox(-9.0f, 17.5f, -8.0f, 10f, 3f, 2f)
				.texOffs(248, 47).addBox(-1.0f, 28.5f, -9.0f, 2f, 3f, 2f)
				.texOffs(0, 70).addBox(-7.0f, 28.5f, -9.0f, 2f, 3f, 2f),
				PartPose.offset(-13f, -14f, 0f));
		PartDefinition lengan_kanan = badan.addOrReplaceChild("lengan_kanan", CubeListBuilder.create()
				.texOffs(8, 70).addBox(-2.0f, -3.0f, -4.5f, 8f, 10f, 9f)
				.texOffs(42, 70).addBox(-0.5f, 6.5f, -6.0f, 9f, 13f, 10f)
				.texOffs(80, 70).addBox(-2.0f, 18.5f, -8.0f, 12f, 9f, 12f)
				.texOffs(128, 70).addBox(-1.5f, 26.5f, -8.0f, 11f, 3f, 4f)
				.texOffs(158, 70).addBox(5.5f, -6.5f, -1.5f, 3f, 7f, 3f)
				.texOffs(170, 70).addBox(-1.0f, 17.5f, -8.0f, 10f, 3f, 2f)
				.texOffs(194, 70).addBox(-1.0f, 28.5f, -9.0f, 2f, 3f, 2f)
				.texOffs(202, 70).addBox(5.0f, 28.5f, -9.0f, 2f, 3f, 2f),
				PartPose.offset(13f, -14f, 0f));
		return LayerDefinition.create(mesh, 256, 128);
	}

	@Override
	public void setupAnim(BwState state) {
		super.setupAnim(state);
		root().getChild("badan").xRot += net.minecraft.util.Mth.sin(state.ageInTicks * 0.06f) * 0.03f;
		float swing = net.minecraft.util.Mth.cos(state.walkAnimationPos * 0.6f) * state.walkAnimationSpeed;
		root().getChild("kaki_kiri").xRot += swing;
		root().getChild("kaki_kanan").xRot -= swing;
		for (int i = 0; i < baked.length; i++) {
			baked[i].apply(state.anims[i], state.ageInTicks);
		}
	}
}
