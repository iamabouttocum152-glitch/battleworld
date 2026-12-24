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

public class TiranModel extends EntityModel<BwState> {
	private static final AnimationDefinition MOVE_0 = AnimationDefinition.Builder.withLength(2.0f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(-10.0f, 30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.95f, KeyframeAnimations.degreeVec(22.0f, -30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(0.0f, -25.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.95f, KeyframeAnimations.degreeVec(0.0f, 15.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("lengan_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(-170.0f, -0.0f, 40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.95f, KeyframeAnimations.degreeVec(-55.0f, -0.0f, -20.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.4f, KeyframeAnimations.degreeVec(-30.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_1 = AnimationDefinition.Builder.withLength(2.0f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(18.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(-15.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.4f, KeyframeAnimations.degreeVec(-15.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(20.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(-35.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.4f, KeyframeAnimations.degreeVec(-35.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("lengan_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(20.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(-30.0f, -0.0f, 70.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.4f, KeyframeAnimations.degreeVec(-30.0f, -0.0f, 70.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("lengan_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(20.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(-30.0f, -0.0f, -70.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.4f, KeyframeAnimations.degreeVec(-30.0f, -0.0f, -70.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_2 = AnimationDefinition.Builder.withLength(2.6f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(14.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.degreeVec(14.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(25.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.degreeVec(25.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("lengan_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-90.0f, -45.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.degreeVec(-90.0f, -45.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("lengan_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-90.0f, 45.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.degreeVec(-90.0f, 45.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private final KeyframeAnimation[] baked;

	public TiranModel(ModelPart root) {
		super(root);
		baked = new KeyframeAnimation[] { MOVE_0.bake(root), MOVE_1.bake(root), MOVE_2.bake(root) };
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition badan = root.addOrReplaceChild("badan", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-10.0f, -13.5f, -6.0f, 20f, 15f, 12f)
				.texOffs(64, 0).addBox(-6.0f, 1.0f, -4.5f, 12f, 6f, 9f)
				.texOffs(106, 0).addBox(-6.0f, -11.5f, -7.5f, 12f, 9f, 2f)
				.texOffs(134, 0).addBox(-2.0f, -9.0f, -8.5f, 4f, 4f, 1f)
				.texOffs(144, 0).addBox(-16.5f, -18.0f, -6.5f, 9f, 6f, 13f)
				.texOffs(188, 0).addBox(7.5f, -18.0f, -6.5f, 9f, 6f, 13f)
				.texOffs(232, 0).addBox(-13.0f, -22.5f, -1.0f, 2f, 5f, 2f)
				.texOffs(240, 0).addBox(11.0f, -22.5f, -1.0f, 2f, 5f, 2f)
				.texOffs(0, 27).addBox(-5.0f, -14.0f, 5.5f, 10f, 12f, 5f)
				.texOffs(30, 27).addBox(-4.5f, -22.5f, 6.5f, 3f, 9f, 3f)
				.texOffs(42, 27).addBox(1.5f, -22.5f, 6.5f, 3f, 9f, 3f),
				PartPose.offset(0f, 2f, 0f));
		PartDefinition kaki_kiri = root.addOrReplaceChild("kaki_kiri", CubeListBuilder.create()
				.texOffs(24, 67).addBox(-4.0f, 0.0f, -4.0f, 7f, 12f, 8f)
				.texOffs(54, 67).addBox(-5.0f, 11.0f, -7.5f, 9f, 4f, 11f),
				PartPose.offset(-5f, 9f, 0f));
		PartDefinition kaki_kanan = root.addOrReplaceChild("kaki_kanan", CubeListBuilder.create()
				.texOffs(94, 67).addBox(-3.0f, 0.0f, -4.0f, 7f, 12f, 8f)
				.texOffs(124, 67).addBox(-4.0f, 11.0f, -7.5f, 9f, 4f, 11f),
				PartPose.offset(5f, 9f, 0f));
		PartDefinition kepala = badan.addOrReplaceChild("kepala", CubeListBuilder.create()
				.texOffs(54, 27).addBox(-4.5f, -8.5f, -5.5f, 9f, 9f, 9f)
				.texOffs(90, 27).addBox(-3.5f, -5.5f, -6.5f, 7f, 2f, 1f)
				.texOffs(106, 27).addBox(-4.0f, -1.5f, -6.5f, 8f, 3f, 3f)
				.texOffs(128, 27).addBox(-1.0f, -12.5f, -4.5f, 2f, 5f, 7f),
				PartPose.offset(0f, -14f, -3f));
		PartDefinition lengan_kiri = badan.addOrReplaceChild("lengan_kiri", CubeListBuilder.create()
				.texOffs(146, 27).addBox(-6.5f, -0.5f, -4.0f, 7f, 11f, 8f)
				.texOffs(176, 27).addBox(-8.0f, 9.5f, -5.5f, 8f, 11f, 9f)
				.texOffs(210, 27).addBox(-8.5f, 20.0f, -7.0f, 9f, 6f, 10f)
				.texOffs(0, 47).addBox(-5.5f, 25.5f, -5.5f, 3f, 3f, 3f)
				.texOffs(12, 47).addBox(-5.5f, 28.5f, -6.5f, 3f, 3f, 2f)
				.texOffs(22, 47).addBox(-5.5f, 31.5f, -8.5f, 3f, 3f, 3f)
				.texOffs(34, 47).addBox(-5.5f, 34.5f, -9.5f, 3f, 3f, 2f)
				.texOffs(44, 47).addBox(-5.5f, 37.5f, -11.5f, 3f, 3f, 3f)
				.texOffs(56, 47).addBox(-7.0f, 39.0f, -15.0f, 6f, 6f, 6f),
				PartPose.offset(-12f, -12f, 0f));
		PartDefinition lengan_kanan = badan.addOrReplaceChild("lengan_kanan", CubeListBuilder.create()
				.texOffs(80, 47).addBox(-0.5f, -0.5f, -4.0f, 7f, 11f, 8f)
				.texOffs(110, 47).addBox(0.0f, 9.5f, -5.5f, 8f, 11f, 9f)
				.texOffs(144, 47).addBox(-0.5f, 20.0f, -7.0f, 9f, 6f, 10f)
				.texOffs(182, 47).addBox(2.5f, 25.5f, -5.5f, 3f, 3f, 3f)
				.texOffs(194, 47).addBox(2.5f, 28.5f, -6.5f, 3f, 3f, 2f)
				.texOffs(204, 47).addBox(2.5f, 31.5f, -8.5f, 3f, 3f, 3f)
				.texOffs(216, 47).addBox(2.5f, 34.5f, -9.5f, 3f, 3f, 2f)
				.texOffs(226, 47).addBox(2.5f, 37.5f, -11.5f, 3f, 3f, 3f)
				.texOffs(0, 67).addBox(1.0f, 39.0f, -15.0f, 6f, 6f, 6f),
				PartPose.offset(12f, -12f, 0f));
		return LayerDefinition.create(mesh, 256, 128);
	}

	@Override
	public void setupAnim(BwState state) {
		super.setupAnim(state);
		float swing = net.minecraft.util.Mth.cos(state.walkAnimationPos * 0.6f) * state.walkAnimationSpeed;
		root().getChild("kaki_kiri").xRot += swing;
		root().getChild("kaki_kanan").xRot -= swing;
		for (int i = 0; i < baked.length; i++) {
			baked[i].apply(state.anims[i], state.ageInTicks);
		}
	}
}
