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

public class WPenjagaModel extends EntityModel<WargaState> {
	private static final AnimationDefinition MOVE_0 = AnimationDefinition.Builder.withLength(3.2f)
			.addAnimation("tn", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-90.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5f, KeyframeAnimations.degreeVec(-90.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tk", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-75.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5f, KeyframeAnimations.degreeVec(-75.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(4.0f, 8.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5f, KeyframeAnimations.degreeVec(4.0f, 8.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.build();
	private static final AnimationDefinition MOVE_1 = AnimationDefinition.Builder.withLength(3.2f)
			.addAnimation("tn", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-82.0f, 18.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.4f, KeyframeAnimations.degreeVec(-82.0f, -20.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(-82.0f, 18.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tk", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-75.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5f, KeyframeAnimations.degreeVec(-75.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(6.0f, 18.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.4f, KeyframeAnimations.degreeVec(6.0f, -18.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(6.0f, 18.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("kk", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-20.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5f, KeyframeAnimations.degreeVec(-20.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("kn", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(18.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.5f, KeyframeAnimations.degreeVec(18.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.build();
	private static final AnimationDefinition MOVE_2 = AnimationDefinition.Builder.withLength(3.2f)
			.addAnimation("tn", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(-90.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(-90.0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tk", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(-75.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(-75.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.build();
	private static final AnimationDefinition MOVE_3 = AnimationDefinition.Builder.withLength(3.2f)
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.0f, KeyframeAnimations.degreeVec(0.0f, -40.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0.0f, 40.0f, 0f), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)))
			.build();
	private final KeyframeAnimation[] baked;

	public WPenjagaModel(ModelPart root) {
		super(root);
		baked = new KeyframeAnimation[] { MOVE_0.bake(root), MOVE_1.bake(root), MOVE_2.bake(root), MOVE_3.bake(root) };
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
				.texOffs(68, 0).addBox(-4.5f, -11.5f, -2.8f, 9f, 9f, 5.6f)
				.texOffs(98, 0).addBox(-1.2f, -8.2f, -3.1f, 2.4f, 2.4f, 0.3f),
				PartPose.offset(0f, -12f, 0f));
		PartDefinition kk = semua.addOrReplaceChild("kk", CubeListBuilder.create()
				.texOffs(204, 17).addBox(-1.9f, 0.0f, -2.0f, 3.8f, 10f, 4f)
				.texOffs(220, 17).addBox(-2.1f, 9.6f, -3.0f, 4.2f, 2.4f, 5f)
				.texOffs(240, 17).addBox(-1.5f, 8.7f, -2.75f, 3f, 0.6f, 0.3f),
				PartPose.offset(-2f, -12f, 0f));
		PartDefinition kn = semua.addOrReplaceChild("kn", CubeListBuilder.create()
				.texOffs(0, 31).addBox(-1.9f, 0.0f, -2.0f, 3.8f, 10f, 4f)
				.texOffs(16, 31).addBox(-2.1f, 9.6f, -3.0f, 4.2f, 2.4f, 5f)
				.texOffs(36, 31).addBox(-1.5f, 8.7f, -2.75f, 3f, 0.6f, 0.3f),
				PartPose.offset(2f, -12f, 0f));
		PartDefinition kepala = badan.addOrReplaceChild("kepala", CubeListBuilder.create()
				.texOffs(106, 0).addBox(-4.0f, -8.0f, -4.0f, 8f, 8f, 8f)
				.texOffs(138, 0).addBox(-4.3f, -9.0f, -4.3f, 8.6f, 1.4f, 8.6f)
				.texOffs(174, 0).addBox(-4.3f, -8.5f, 3.75f, 8.6f, 7f, 0.9f)
				.texOffs(194, 0).addBox(-4.65f, -8.5f, -2.0f, 0.9f, 5f, 6f)
				.texOffs(208, 0).addBox(3.75f, -8.5f, -2.0f, 0.9f, 5f, 6f)
				.texOffs(0, 17).addBox(-4.5f, -9.5f, -4.5f, 9f, 4f, 9f)
				.texOffs(36, 17).addBox(-4.0f, -6.4f, -4.7f, 8f, 1.6f, 0.6f),
				PartPose.offset(0f, -12f, 0f));
		PartDefinition tk = badan.addOrReplaceChild("tk", CubeListBuilder.create()
				.texOffs(54, 17).addBox(-1.8f, -1.0f, -2.0f, 3.8f, 10f, 4f)
				.texOffs(70, 17).addBox(-1.9f, 8.8f, -2.1f, 4f, 1.4f, 4.2f)
				.texOffs(88, 17).addBox(-1.5f, 10.2f, -1.7f, 3.2f, 2.4f, 3.4f),
				PartPose.offset(-6f, -11f, 0f));
		PartDefinition tn = badan.addOrReplaceChild("tn", CubeListBuilder.create()
				.texOffs(104, 17).addBox(-2.0f, -1.0f, -2.0f, 3.8f, 10f, 4f)
				.texOffs(120, 17).addBox(-2.1f, 8.8f, -2.1f, 4f, 1.4f, 4.2f)
				.texOffs(138, 17).addBox(-1.7f, 10.2f, -1.7f, 3.2f, 2.4f, 3.4f)
				.texOffs(154, 17).addBox(-1.4f, 10.0f, -3.7f, 2.6f, 5f, 3.4f)
				.texOffs(168, 17).addBox(-1.1f, 13.0f, -3.2f, 2f, 7f, 2.4f)
				.texOffs(178, 17).addBox(-0.4f, 13.5f, -4.0f, 0.6f, 5f, 0.8f)
				.texOffs(182, 17).addBox(-0.7f, 19.4f, -2.7f, 1.2f, 2f, 1.4f)
				.texOffs(190, 17).addBox(-0.9f, 21.3f, -2.9f, 1.6f, 0.6f, 1.8f)
				.texOffs(198, 17).addBox(-0.8f, 12.5f, -4.7f, 1.4f, 3f, 1f),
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
