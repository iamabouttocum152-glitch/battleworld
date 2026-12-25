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

public class PemulungModel extends EntityModel<BwState> {
	private static final AnimationDefinition MOVE_0 = AnimationDefinition.Builder.withLength(1.3f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-8.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.65f, KeyframeAnimations.degreeVec(18.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, 0.0f, 3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.65f, KeyframeAnimations.posVec(0.0f, 0.0f, -6.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("lengan_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-160.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.65f, KeyframeAnimations.degreeVec(-20.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, 0.0f, 3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.65f, KeyframeAnimations.posVec(0.0f, 0.0f, -6.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, 0.0f, 3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.65f, KeyframeAnimations.posVec(0.0f, 0.0f, -6.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_1 = AnimationDefinition.Builder.withLength(1.8f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(-12.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.degreeVec(18.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.8f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.9f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.posVec(0.0f, 0.0f, -3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.8f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(-10.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.8f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("lengan_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(60.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.95f, KeyframeAnimations.degreeVec(-150.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.degreeVec(-40.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.8f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.9f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.posVec(0.0f, 0.0f, -3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.8f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.9f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.posVec(0.0f, 0.0f, -3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.8f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_2 = AnimationDefinition.Builder.withLength(2.4f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.degreeVec(18.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(18.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.posVec(0.0f, -5.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0.0f, -5.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("lengan_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.degreeVec(-90.0f, -40.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(-90.0f, -40.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.degreeVec(-60.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(-60.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.posVec(0.0f, -5.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0.0f, -5.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.degreeVec(45.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(45.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.posVec(0.0f, -5.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0.0f, -5.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private final KeyframeAnimation[] baked;

	public PemulungModel(ModelPart root) {
		super(root);
		baked = new KeyframeAnimation[] { MOVE_0.bake(root), MOVE_1.bake(root), MOVE_2.bake(root) };
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition badan = root.addOrReplaceChild("badan", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0f, -12.0f, -2.5f, 8f, 12f, 5f)
				.texOffs(26, 0).addBox(-4.0f, -12.5f, 2.5f, 8f, 11f, 5f)
				.texOffs(52, 0).addBox(-3.0f, -16.5f, 4.0f, 2f, 5f, 2f)
				.texOffs(60, 0).addBox(-4.2f, -2.0f, -2.7f, 8.4f, 2f, 5.4f)
				.texOffs(90, 0).addBox(-5.0f, -12.5f, -3.0f, 1f, 9f, 6f)
				.texOffs(104, 0).addBox(1.5f, -3.5f, -4.0f, 3f, 3f, 2f),
				PartPose.offset(0f, 12f, 0f));
		PartDefinition kaki_kiri = root.addOrReplaceChild("kaki_kiri", CubeListBuilder.create()
				.texOffs(172, 17).addBox(-2.0f, 0.0f, -2.0f, 4f, 12f, 4f),
				PartPose.offset(-2f, 12f, 0f));
		PartDefinition kaki_kanan = root.addOrReplaceChild("kaki_kanan", CubeListBuilder.create()
				.texOffs(188, 17).addBox(-2.0f, 0.0f, -2.0f, 4f, 12f, 4f),
				PartPose.offset(2f, 12f, 0f));
		PartDefinition kepala = badan.addOrReplaceChild("kepala", CubeListBuilder.create()
				.texOffs(114, 0).addBox(-4.0f, -8.0f, -4.0f, 8f, 8f, 8f)
				.texOffs(146, 0).addBox(-3.0f, -5.0f, -5.5f, 6f, 5f, 2f)
				.texOffs(162, 0).addBox(-3.5f, -6.5f, -4.7f, 7f, 2f, 1f)
				.texOffs(178, 0).addBox(-6.0f, -9.5f, -6.0f, 12f, 1f, 12f)
				.texOffs(0, 17).addBox(-4.0f, -12.5f, -4.0f, 8f, 3f, 8f)
				.texOffs(32, 17).addBox(-3.0f, -6.5f, -5.55f, 2f, 2f, 0.5f)
				.texOffs(38, 17).addBox(1.0f, -6.5f, -5.55f, 2f, 2f, 0.5f),
				PartPose.offset(0f, -12f, 0f));
		PartDefinition lengan_kiri = badan.addOrReplaceChild("lengan_kiri", CubeListBuilder.create()
				.texOffs(44, 17).addBox(-2.0f, -1.0f, -2.0f, 4f, 12f, 4f)
				.texOffs(60, 17).addBox(-4.0f, 2.0f, -7.0f, 2f, 12f, 12f)
				.texOffs(88, 17).addBox(-4.45f, 6.0f, -3.0f, 0.5f, 4f, 4f),
				PartPose.offset(-6f, -11f, 0f));
		PartDefinition lengan_kanan = badan.addOrReplaceChild("lengan_kanan", CubeListBuilder.create()
				.texOffs(98, 17).addBox(-2.0f, -1.0f, -2.0f, 4f, 12f, 4f)
				.texOffs(114, 17).addBox(-1.0f, 9.0f, -15.0f, 2f, 2f, 18f)
				.texOffs(154, 17).addBox(-3.0f, 7.5f, -17.5f, 6f, 5f, 3f),
				PartPose.offset(6f, -11f, 0f));
		kepala.addOrReplaceChild("a1", CubeListBuilder.create().texOffs(0, 40).addBox(-4.5f, -13f, -4.5f, 9f, 3f, 9f).texOffs(0, 52).addBox(-1.5f, -12.5f, -6.6f, 3f, 3f, 2f), PartPose.ZERO);
		kepala.addOrReplaceChild("a2", CubeListBuilder.create().texOffs(64, 40).addBox(-4.6f, -13.2f, -4.6f, 9f, 3f, 9f).texOffs(64, 52).addBox(-0.5f, -17f, -4f, 1f, 4f, 8f), PartPose.ZERO);
		badan.addOrReplaceChild("b2", CubeListBuilder.create().texOffs(100, 52).addBox(-7f, -13.5f, -3.5f, 14f, 3f, 7f), PartPose.ZERO);
		kepala.addOrReplaceChild("a3", CubeListBuilder.create().texOffs(128, 40).addBox(-8f, -9.8f, -8f, 16f, 1f, 16f).texOffs(192, 40).addBox(-3f, -14f, -3f, 6f, 4f, 6f), PartPose.ZERO);
		return LayerDefinition.create(mesh, 256, 64);
	}

	@Override
	public void setupAnim(BwState state) {
		super.setupAnim(state);
		root().getChild("badan").getChild("kepala").getChild("a1").visible = state.variant == 1;
		root().getChild("badan").getChild("kepala").getChild("a2").visible = state.variant == 2;
		root().getChild("badan").getChild("b2").visible = state.variant == 2;
		root().getChild("badan").getChild("kepala").getChild("a3").visible = state.variant == 3;
		root().getChild("badan").xRot += net.minecraft.util.Mth.sin(state.ageInTicks * 0.07f) * 0.02f;
		float swing = net.minecraft.util.Mth.cos(state.walkAnimationPos * 0.6f) * state.walkAnimationSpeed;
		root().getChild("kaki_kiri").xRot += swing;
		root().getChild("kaki_kanan").xRot -= swing;
		for (int i = 0; i < baked.length; i++) {
			baked[i].apply(state.anims[i], state.ageInTicks);
		}
	}
}
