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

public class WWargaModel extends EntityModel<WargaState> {
	private static final AnimationDefinition MOVE_0 = AnimationDefinition.Builder.withLength(3.2f)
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
			.addAnimation("tn", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -150.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -120.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.2f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -150.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.6f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -120.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.2f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -150.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.build();
	private final KeyframeAnimation[] baked;

	public WWargaModel(ModelPart root) {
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
				.texOffs(60, 0).addBox(-1.5f, -12.1f, -2.6f, 3f, 1.4f, 0.4f),
				PartPose.offset(0f, -12f, 0f));
		PartDefinition kk = semua.addOrReplaceChild("kk", CubeListBuilder.create()
				.texOffs(66, 17).addBox(-1.9f, 0.0f, -2.0f, 3.8f, 10f, 4f)
				.texOffs(82, 17).addBox(-2.1f, 9.6f, -3.0f, 4.2f, 2.4f, 5f)
				.texOffs(102, 17).addBox(-1.5f, 8.7f, -2.75f, 3f, 0.6f, 0.3f),
				PartPose.offset(-2f, -12f, 0f));
		PartDefinition kn = semua.addOrReplaceChild("kn", CubeListBuilder.create()
				.texOffs(110, 17).addBox(-1.9f, 0.0f, -2.0f, 3.8f, 10f, 4f)
				.texOffs(126, 17).addBox(-2.1f, 9.6f, -3.0f, 4.2f, 2.4f, 5f)
				.texOffs(146, 17).addBox(-1.5f, 8.7f, -2.75f, 3f, 0.6f, 0.3f),
				PartPose.offset(2f, -12f, 0f));
		PartDefinition kepala = badan.addOrReplaceChild("kepala", CubeListBuilder.create()
				.texOffs(68, 0).addBox(-4.0f, -8.0f, -4.0f, 8f, 8f, 8f)
				.texOffs(100, 0).addBox(-4.3f, -9.0f, -4.3f, 8.6f, 1.4f, 8.6f)
				.texOffs(136, 0).addBox(-4.3f, -8.5f, 3.75f, 8.6f, 7f, 0.9f)
				.texOffs(156, 0).addBox(-4.65f, -8.5f, -2.0f, 0.9f, 5f, 6f)
				.texOffs(170, 0).addBox(3.75f, -8.5f, -2.0f, 0.9f, 5f, 6f)
				.texOffs(184, 0).addBox(-4.5f, -9.8f, -5.6f, 9f, 1.6f, 10f),
				PartPose.offset(0f, -12f, 0f));
		PartDefinition tk = badan.addOrReplaceChild("tk", CubeListBuilder.create()
				.texOffs(222, 0).addBox(-1.8f, -1.0f, -2.0f, 3.8f, 10f, 4f)
				.texOffs(238, 0).addBox(-1.9f, 8.8f, -2.1f, 4f, 1.4f, 4.2f)
				.texOffs(0, 17).addBox(-1.5f, 10.2f, -1.7f, 3.2f, 2.4f, 3.4f),
				PartPose.offset(-6f, -11f, 0f));
		PartDefinition tn = badan.addOrReplaceChild("tn", CubeListBuilder.create()
				.texOffs(16, 17).addBox(-2.0f, -1.0f, -2.0f, 3.8f, 10f, 4f)
				.texOffs(32, 17).addBox(-2.1f, 8.8f, -2.1f, 4f, 1.4f, 4.2f)
				.texOffs(50, 17).addBox(-1.7f, 10.2f, -1.7f, 3.2f, 2.4f, 3.4f),
				PartPose.offset(6f, -11f, 0f));
		return LayerDefinition.create(mesh, 256, 32);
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
