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

public class TabibModel extends EntityModel<BwState> {
	private static final AnimationDefinition MOVE_0 = AnimationDefinition.Builder.withLength(1.6f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(-10.0f, 20.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.degreeVec(15.0f, -15.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("lengan_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(60.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.degreeVec(-140.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0f, KeyframeAnimations.degreeVec(-60.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_1 = AnimationDefinition.Builder.withLength(1.6f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(-8.0f, -20.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.9f, KeyframeAnimations.degreeVec(15.0f, 15.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("lengan_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(50.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.degreeVec(-120.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.degreeVec(-30.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_2 = AnimationDefinition.Builder.withLength(2.2f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(25.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.7f, KeyframeAnimations.degreeVec(25.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.7f, KeyframeAnimations.posVec(0.0f, -40.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0f, KeyframeAnimations.posVec(0.0f, -40.0f, 30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.posVec(0.0f, 0.0f, 30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-35.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.7f, KeyframeAnimations.posVec(0.0f, -40.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0f, KeyframeAnimations.posVec(0.0f, -40.0f, 30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.posVec(0.0f, 0.0f, 30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(25.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.7f, KeyframeAnimations.posVec(0.0f, -40.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0f, KeyframeAnimations.posVec(0.0f, -40.0f, 30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.posVec(0.0f, 0.0f, 30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private final KeyframeAnimation[] baked;

	public TabibModel(ModelPart root) {
		super(root);
		baked = new KeyframeAnimation[] { MOVE_0.bake(root), MOVE_1.bake(root), MOVE_2.bake(root) };
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition badan = root.addOrReplaceChild("badan", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0f, -12.0f, -2.5f, 8f, 12f, 5f)
				.texOffs(26, 0).addBox(-2.0f, -7.6f, -2.9f, 4f, 1.2f, 0.4f)
				.texOffs(36, 0).addBox(-0.6f, -9.0f, -2.95f, 1.2f, 4f, 0.5f)
				.texOffs(42, 0).addBox(-3.5f, -10.5f, 3.0f, 7f, 9f, 4f)
				.texOffs(64, 0).addBox(-4.2f, -2.0f, -2.7f, 8.4f, 2f, 5.4f),
				PartPose.offset(0f, 12f, 0f));
		PartDefinition kaki_kiri = root.addOrReplaceChild("kaki_kiri", CubeListBuilder.create()
				.texOffs(16, 17).addBox(-2.0f, 0.0f, -2.0f, 4f, 12f, 4f),
				PartPose.offset(-2f, 12f, 0f));
		PartDefinition kaki_kanan = root.addOrReplaceChild("kaki_kanan", CubeListBuilder.create()
				.texOffs(32, 17).addBox(-2.0f, 0.0f, -2.0f, 4f, 12f, 4f),
				PartPose.offset(2f, 12f, 0f));
		PartDefinition kepala = badan.addOrReplaceChild("kepala", CubeListBuilder.create()
				.texOffs(94, 0).addBox(-4.0f, -8.0f, -4.0f, 8f, 8f, 8f)
				.texOffs(126, 0).addBox(-4.5f, -8.5f, -4.5f, 9f, 3f, 9f)
				.texOffs(162, 0).addBox(-4.0f, -3.5f, -4.6f, 8f, 3f, 0.8f)
				.texOffs(180, 0).addBox(-2.75f, -5.0f, -4.4f, 1.5f, 1f, 0.4f)
				.texOffs(186, 0).addBox(1.25f, -5.0f, -4.4f, 1.5f, 1f, 0.4f),
				PartPose.offset(0f, -12f, 0f));
		PartDefinition lengan_kiri = badan.addOrReplaceChild("lengan_kiri", CubeListBuilder.create()
				.texOffs(192, 0).addBox(-2.0f, -1.0f, -2.0f, 4f, 12f, 4f)
				.texOffs(208, 0).addBox(-1.5f, 10.5f, -1.5f, 3f, 3f, 3f),
				PartPose.offset(-6f, -11f, 0f));
		PartDefinition lengan_kanan = badan.addOrReplaceChild("lengan_kanan", CubeListBuilder.create()
				.texOffs(220, 0).addBox(-2.0f, -1.0f, -2.0f, 4f, 12f, 4f)
				.texOffs(236, 0).addBox(-1.5f, 10.5f, -1.5f, 3f, 3f, 3f)
				.texOffs(0, 17).addBox(-2.0f, 11.0f, -5.0f, 4f, 4f, 4f),
				PartPose.offset(6f, -11f, 0f));
		badan.addOrReplaceChild("a1", CubeListBuilder.create().texOffs(0, 40).addBox(4.2f, -6f, -2f, 3f, 6f, 4f).texOffs(0, 52).addBox(-4.5f, -12.5f, -3.2f, 9f, 1f, 6f), PartPose.ZERO);
		kepala.addOrReplaceChild("a2", CubeListBuilder.create().texOffs(64, 40).addBox(-4f, -15f, -4f, 8f, 6f, 8f).texOffs(64, 54).addBox(-4.8f, -17f, -4.8f, 9f, 2f, 9f), PartPose.ZERO);
		badan.addOrReplaceChild("b2", CubeListBuilder.create().texOffs(100, 52).addBox(-3.5f, -8f, -3.6f, 7f, 9f, 1f), PartPose.ZERO);
		kepala.addOrReplaceChild("a3", CubeListBuilder.create().texOffs(128, 40).addBox(-4f, -5.6f, -5.2f, 8f, 2f, 1f), PartPose.ZERO);
		badan.addOrReplaceChild("b3", CubeListBuilder.create().texOffs(192, 40).addBox(-4.6f, -12.2f, -2.9f, 9f, 11f, 6f), PartPose.ZERO);
		return LayerDefinition.create(mesh, 256, 64);
	}

	@Override
	public void setupAnim(BwState state) {
		super.setupAnim(state);
		root().getChild("badan").getChild("a1").visible = state.variant == 1;
		root().getChild("badan").getChild("kepala").getChild("a2").visible = state.variant == 2;
		root().getChild("badan").getChild("b2").visible = state.variant == 2;
		root().getChild("badan").getChild("kepala").getChild("a3").visible = state.variant == 3;
		root().getChild("badan").getChild("b3").visible = state.variant == 3;
		float swing = net.minecraft.util.Mth.cos(state.walkAnimationPos * 0.6f) * state.walkAnimationSpeed;
		root().getChild("kaki_kiri").xRot += swing;
		root().getChild("kaki_kanan").xRot -= swing;
		for (int i = 0; i < baked.length; i++) {
			baked[i].apply(state.anims[i], state.ageInTicks);
		}
	}
}
