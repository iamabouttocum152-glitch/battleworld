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

public class WIlmuwanModel extends EntityModel<WargaState> {
	private static final AnimationDefinition MOVE_0 = AnimationDefinition.Builder.withLength(3.2f)
			.addAnimation("tk", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-70.0f, -20.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5f, KeyframeAnimations.degreeVec(-70.0f, -20.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tn", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-80.0f, 20.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.9f, KeyframeAnimations.degreeVec(-95.0f, 5.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.4f, KeyframeAnimations.degreeVec(-80.0f, 20.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.9f, KeyframeAnimations.degreeVec(-95.0f, 5.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5f, KeyframeAnimations.degreeVec(-80.0f, 20.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(18.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5f, KeyframeAnimations.degreeVec(18.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.build();
	private static final AnimationDefinition MOVE_1 = AnimationDefinition.Builder.withLength(3.2f)
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0f, KeyframeAnimations.degreeVec(0.0f, -25.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0.0f, 25.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tk", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.5f, KeyframeAnimations.degreeVec(-8.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tn", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.5f, KeyframeAnimations.degreeVec(8.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.build();
	private static final AnimationDefinition MOVE_2 = AnimationDefinition.Builder.withLength(3.2f)
			.addAnimation("kk", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(35.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2f, KeyframeAnimations.degreeVec(-35.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(35.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.6f, KeyframeAnimations.degreeVec(-35.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("kn", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-35.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2f, KeyframeAnimations.degreeVec(35.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(-35.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.6f, KeyframeAnimations.degreeVec(35.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tk", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-28.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2f, KeyframeAnimations.degreeVec(28.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(-28.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.6f, KeyframeAnimations.degreeVec(28.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tn", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(28.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2f, KeyframeAnimations.degreeVec(-28.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(28.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.6f, KeyframeAnimations.degreeVec(-28.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.build();
	private final KeyframeAnimation[] baked;

	public WIlmuwanModel(ModelPart root) {
		super(root);
		baked = new KeyframeAnimation[] { MOVE_0.bake(root), MOVE_1.bake(root), MOVE_2.bake(root) };
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition semua = root.addOrReplaceChild("semua", CubeListBuilder.create(), PartPose.offset(0f, 24f, 0f));
		PartDefinition badan = semua.addOrReplaceChild("badan", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0f, -12.0f, -2.3f, 8f, 12f, 4.6f)
				.texOffs(26, 0).addBox(-4.2f, -1.2f, -2.5f, 8.4f, 1.4f, 5f)
				.texOffs(54, 0).addBox(-0.8f, -1.1f, -2.75f, 1.6f, 1.2f, 0.3f)
				.texOffs(60, 0).addBox(-1.5f, -12.1f, -2.6f, 3f, 1.4f, 0.4f)
				.texOffs(68, 0).addBox(-4.4f, -1.5f, -2.6f, 8.8f, 7f, 5.2f)
				.texOffs(98, 0).addBox(-1.5f, -11.5f, -2.55f, 3f, 9f, 0.2f),
				PartPose.offset(0f, -12f, 0f));
		PartDefinition kk = semua.addOrReplaceChild("kk", CubeListBuilder.create()
				.texOffs(230, 17).addBox(-1.9f, 0.0f, -2.0f, 3.8f, 10f, 4f)
				.texOffs(0, 31).addBox(-2.1f, 9.6f, -3.0f, 4.2f, 2.4f, 5f)
				.texOffs(20, 31).addBox(-1.5f, 8.7f, -2.75f, 3f, 0.6f, 0.3f),
				PartPose.offset(-2f, -12f, 0f));
		PartDefinition kn = semua.addOrReplaceChild("kn", CubeListBuilder.create()
				.texOffs(28, 31).addBox(-1.9f, 0.0f, -2.0f, 3.8f, 10f, 4f)
				.texOffs(44, 31).addBox(-2.1f, 9.6f, -3.0f, 4.2f, 2.4f, 5f)
				.texOffs(64, 31).addBox(-1.5f, 8.7f, -2.75f, 3f, 0.6f, 0.3f),
				PartPose.offset(2f, -12f, 0f));
		PartDefinition kepala = badan.addOrReplaceChild("kepala", CubeListBuilder.create()
				.texOffs(106, 0).addBox(-4.0f, -8.0f, -4.0f, 8f, 8f, 8f)
				.texOffs(138, 0).addBox(-4.3f, -9.0f, -4.3f, 8.6f, 1.4f, 8.6f)
				.texOffs(174, 0).addBox(-4.3f, -8.5f, 3.75f, 8.6f, 7f, 0.9f)
				.texOffs(194, 0).addBox(-4.65f, -8.5f, -2.0f, 0.9f, 5f, 6f)
				.texOffs(208, 0).addBox(3.75f, -8.5f, -2.0f, 0.9f, 5f, 6f)
				.texOffs(222, 0).addBox(-3.5f, -5.4f, -4.65f, 3f, 2.8f, 0.6f)
				.texOffs(230, 0).addBox(-3.0f, -4.9f, -4.85f, 2f, 1.8f, 0.2f)
				.texOffs(236, 0).addBox(0.5f, -5.4f, -4.65f, 3f, 2.8f, 0.6f)
				.texOffs(244, 0).addBox(1.0f, -4.9f, -4.85f, 2f, 1.8f, 0.2f)
				.texOffs(0, 17).addBox(-4.9f, -10.9f, -1.5f, 1.8f, 2.6f, 5f)
				.texOffs(14, 17).addBox(-2.9f, -11.9f, -1.5f, 1.8f, 2.6f, 5f)
				.texOffs(28, 17).addBox(-0.9f, -10.9f, -1.5f, 1.8f, 2.6f, 5f)
				.texOffs(42, 17).addBox(1.1f, -11.9f, -1.5f, 1.8f, 2.6f, 5f)
				.texOffs(56, 17).addBox(3.1f, -10.9f, -1.5f, 1.8f, 2.6f, 5f),
				PartPose.offset(0f, -12f, 0f));
		PartDefinition tk = badan.addOrReplaceChild("tk", CubeListBuilder.create()
				.texOffs(70, 17).addBox(-1.8f, -1.0f, -2.0f, 3.8f, 10f, 4f)
				.texOffs(86, 17).addBox(-1.9f, 8.8f, -2.1f, 4f, 1.4f, 4.2f)
				.texOffs(104, 17).addBox(-1.5f, 10.2f, -1.7f, 3.2f, 2.4f, 3.4f)
				.texOffs(120, 17).addBox(-2.9f, 10.7f, -6.2f, 6f, 0.6f, 4.4f)
				.texOffs(142, 17).addBox(-2.4f, 10.35f, -5.8f, 5f, 0.3f, 3.6f),
				PartPose.offset(-6f, -11f, 0f));
		PartDefinition tn = badan.addOrReplaceChild("tn", CubeListBuilder.create()
				.texOffs(160, 17).addBox(-2.0f, -1.0f, -2.0f, 3.8f, 10f, 4f)
				.texOffs(176, 17).addBox(-2.1f, 8.8f, -2.1f, 4f, 1.4f, 4.2f)
				.texOffs(194, 17).addBox(-1.7f, 10.2f, -1.7f, 3.2f, 2.4f, 3.4f)
				.texOffs(210, 17).addBox(-0.6f, 11.5f, -5.5f, 1f, 1f, 5f)
				.texOffs(222, 17).addBox(-1.1f, 11.0f, -7.0f, 2f, 2f, 2f),
				PartPose.offset(6f, -11f, 0f));
		return LayerDefinition.create(mesh, 256, 64);
	}

	@Override
	public void setupAnim(WargaState state) {
		super.setupAnim(state);
		float swing = net.minecraft.util.Mth.cos(state.walkAnimationPos * 0.6f) * state.walkAnimationSpeed;
		root().getChild("semua").getChild("kk").xRot += swing;
		root().getChild("semua").getChild("kn").xRot -= swing;
		for (int i = 0; i < baked.length; i++) {
			baked[i].apply(state.anims[i], state.ageInTicks);
		}
	}
}
