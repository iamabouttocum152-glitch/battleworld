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

public class WAnakModel extends EntityModel<WargaState> {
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
			.addAnimation("tk", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 140.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.8f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 140.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tn", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -140.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.8f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -140.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("semua", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 6.8f, 0.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0f, KeyframeAnimations.posVec(0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.8f, KeyframeAnimations.posVec(0.0f, 6.8f, 0.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.3f, KeyframeAnimations.posVec(0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.LINEAR)))
			.build();
	private static final AnimationDefinition MOVE_2 = AnimationDefinition.Builder.withLength(3.2f)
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
	private final KeyframeAnimation[] baked;

	public WAnakModel(ModelPart root) {
		super(root);
		baked = new KeyframeAnimation[] { MOVE_0.bake(root), MOVE_1.bake(root), MOVE_2.bake(root) };
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition semua = root.addOrReplaceChild("semua", CubeListBuilder.create(), PartPose.offset(0f, 24f, 0f));
		PartDefinition badan = semua.addOrReplaceChild("badan", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.72f, -8.16f, -1.564f, 5.44f, 8.16f, 3.128f)
				.texOffs(20, 0).addBox(-2.856f, -0.816f, -1.7f, 5.712f, 0.952f, 3.4f)
				.texOffs(40, 0).addBox(-0.544f, -0.748f, -1.87f, 1.088f, 0.816f, 0.204f)
				.texOffs(46, 0).addBox(-1.02f, -8.228f, -1.768f, 2.04f, 0.952f, 0.272f)
				.texOffs(54, 0).addBox(-2.04f, -6.46f, 1.496f, 4.08f, 4.76f, 1.632f),
				PartPose.offset(0.0f, -8.16f, 0.0f));
		PartDefinition kk = semua.addOrReplaceChild("kk", CubeListBuilder.create()
				.texOffs(0, 13).addBox(-1.292f, 0.0f, -1.36f, 2.584f, 6.8f, 2.72f)
				.texOffs(12, 13).addBox(-1.428f, 6.528f, -2.04f, 2.856f, 1.632f, 3.4f)
				.texOffs(26, 13).addBox(-1.02f, 5.916f, -1.87f, 2.04f, 0.408f, 0.204f),
				PartPose.offset(-1.36f, -8.16f, 0.0f));
		PartDefinition kn = semua.addOrReplaceChild("kn", CubeListBuilder.create()
				.texOffs(34, 13).addBox(-1.292f, 0.0f, -1.36f, 2.584f, 6.8f, 2.72f)
				.texOffs(46, 13).addBox(-1.428f, 6.528f, -2.04f, 2.856f, 1.632f, 3.4f)
				.texOffs(60, 13).addBox(-1.02f, 5.916f, -1.87f, 2.04f, 0.408f, 0.204f),
				PartPose.offset(1.36f, -8.16f, 0.0f));
		PartDefinition kepala = badan.addOrReplaceChild("kepala", CubeListBuilder.create()
				.texOffs(68, 0).addBox(-2.72f, -5.44f, -2.72f, 5.44f, 5.44f, 5.44f)
				.texOffs(92, 0).addBox(-2.924f, -6.12f, -2.924f, 5.848f, 0.952f, 5.848f)
				.texOffs(116, 0).addBox(-2.924f, -5.78f, 2.55f, 5.848f, 4.76f, 0.612f)
				.texOffs(130, 0).addBox(-3.162f, -5.78f, -1.36f, 0.612f, 3.4f, 4.08f)
				.texOffs(142, 0).addBox(2.55f, -5.78f, -1.36f, 0.612f, 3.4f, 4.08f)
				.texOffs(154, 0).addBox(-3.06f, -6.46f, -4.08f, 6.12f, 0.952f, 6.8f),
				PartPose.offset(0.0f, -8.16f, 0.0f));
		PartDefinition tk = badan.addOrReplaceChild("tk", CubeListBuilder.create()
				.texOffs(182, 0).addBox(-1.224f, -0.68f, -1.36f, 2.584f, 6.8f, 2.72f)
				.texOffs(194, 0).addBox(-1.292f, 5.984f, -1.428f, 2.72f, 0.952f, 2.856f)
				.texOffs(206, 0).addBox(-1.02f, 6.936f, -1.156f, 2.176f, 1.632f, 2.312f),
				PartPose.offset(-4.08f, -7.48f, 0.0f));
		PartDefinition tn = badan.addOrReplaceChild("tn", CubeListBuilder.create()
				.texOffs(218, 0).addBox(-1.36f, -0.68f, -1.36f, 2.584f, 6.8f, 2.72f)
				.texOffs(230, 0).addBox(-1.428f, 5.984f, -1.428f, 2.72f, 0.952f, 2.856f)
				.texOffs(242, 0).addBox(-1.156f, 6.936f, -1.156f, 2.176f, 1.632f, 2.312f),
				PartPose.offset(4.08f, -7.48f, 0.0f));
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
