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

public class KadalModel extends EntityModel<BwState> {
	private static final AnimationDefinition MOVE_0 = AnimationDefinition.Builder.withLength(1.6f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 0.0f, 4.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.7f, KeyframeAnimations.posVec(0.0f, 0.0f, -3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(-40.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.degreeVec(10.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.degreeVec(5.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 0.0f, 4.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.7f, KeyframeAnimations.posVec(0.0f, 0.0f, -3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ekor", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(15.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.degreeVec(-20.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ekor", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 0.0f, 4.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.7f, KeyframeAnimations.posVec(0.0f, 0.0f, -3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 0.0f, 4.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.7f, KeyframeAnimations.posVec(0.0f, 0.0f, -3.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_1 = AnimationDefinition.Builder.withLength(1.3f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.posVec(0.0f, -1.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.posVec(0.0f, 4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.degreeVec(0.0f, -30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.degreeVec(0.0f, 30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.posVec(0.0f, -1.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.posVec(0.0f, 4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ekor", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.degreeVec(0.0f, 60.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.degreeVec(0.0f, -75.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ekor", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.posVec(0.0f, -1.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.posVec(0.0f, 4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.posVec(0.0f, -1.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.posVec(0.0f, 4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_2 = AnimationDefinition.Builder.withLength(2.4f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, -4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0.0f, -4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(35.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(35.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, -4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0.0f, -4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ekor", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(0.0f, -30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0f, KeyframeAnimations.degreeVec(0.0f, 30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.degreeVec(0.0f, -30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ekor", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, -4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0.0f, -4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, -4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0.0f, -4.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private final KeyframeAnimation[] baked;

	public KadalModel(ModelPart root) {
		super(root);
		baked = new KeyframeAnimation[] { MOVE_0.bake(root), MOVE_1.bake(root), MOVE_2.bake(root) };
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition badan = root.addOrReplaceChild("badan", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0f, -3.5f, -9.0f, 10f, 7f, 18f)
				.texOffs(56, 0).addBox(-4.0f, 2.0f, -8.0f, 8f, 2f, 16f)
				.texOffs(104, 0).addBox(-1.0f, -7.0f, 4.5f, 2f, 4f, 3f)
				.texOffs(114, 0).addBox(-1.0f, -7.0f, -0.5f, 2f, 4f, 3f)
				.texOffs(124, 0).addBox(-1.0f, -7.0f, -5.5f, 2f, 4f, 3f)
				.texOffs(134, 0).addBox(-6.0f, -3.0f, -6.5f, 1f, 4f, 5f)
				.texOffs(146, 0).addBox(5.0f, -3.0f, 1.5f, 1f, 4f, 5f)
				.texOffs(158, 0).addBox(-4.0f, -5.0f, -9.5f, 8f, 2f, 3f),
				PartPose.offset(0f, 15f, 0f));
		PartDefinition kepala = root.addOrReplaceChild("kepala", CubeListBuilder.create()
				.texOffs(180, 0).addBox(-4.5f, -4.0f, -8.0f, 9f, 6f, 8f)
				.texOffs(214, 0).addBox(-4.0f, 1.0f, -10.5f, 8f, 2f, 9f)
				.texOffs(0, 25).addBox(-4.5f, -6.5f, -4.5f, 3f, 3f, 3f)
				.texOffs(12, 25).addBox(1.5f, -6.5f, -4.5f, 3f, 3f, 3f)
				.texOffs(24, 25).addBox(-3.5f, 2.0f, -9.5f, 1f, 2f, 1f)
				.texOffs(28, 25).addBox(2.5f, 2.0f, -9.5f, 1f, 2f, 1f)
				.texOffs(32, 25).addBox(-1.0f, 4.5f, -12.5f, 2f, 1f, 7f),
				PartPose.offset(0f, 13f, -9f));
		PartDefinition ekor = root.addOrReplaceChild("ekor", CubeListBuilder.create()
				.texOffs(50, 25).addBox(-3.0f, -2.5f, 0.0f, 6f, 5f, 8f)
				.texOffs(78, 25).addBox(-2.0f, -1.5f, 7.5f, 4f, 3f, 7f)
				.texOffs(100, 25).addBox(-1.0f, -1.0f, 14.0f, 2f, 2f, 6f),
				PartPose.offset(0f, 15f, 9f));
		PartDefinition kaki = root.addOrReplaceChild("kaki", CubeListBuilder.create()
				.texOffs(116, 25).addBox(-9.0f, 1.0f, 4.0f, 4f, 6f, 4f)
				.texOffs(132, 25).addBox(-9.0f, 1.0f, -8.0f, 4f, 6f, 4f)
				.texOffs(148, 25).addBox(5.0f, 1.0f, 4.0f, 4f, 6f, 4f)
				.texOffs(164, 25).addBox(5.0f, 1.0f, -8.0f, 4f, 6f, 4f)
				.texOffs(180, 25).addBox(-9.5f, 6.0f, 1.5f, 5f, 1f, 3f)
				.texOffs(196, 25).addBox(-9.5f, 6.0f, -10.5f, 5f, 1f, 3f)
				.texOffs(212, 25).addBox(4.5f, 6.0f, 1.5f, 5f, 1f, 3f)
				.texOffs(228, 25).addBox(4.5f, 6.0f, -10.5f, 5f, 1f, 3f),
				PartPose.offset(0f, 17f, 0f));
		return LayerDefinition.create(mesh, 256, 64);
	}

	@Override
	public void setupAnim(BwState state) {
		super.setupAnim(state);
		root().getChild("ekor").yRot += net.minecraft.util.Mth.sin(state.ageInTicks * 0.15f) * 0.25f;
		root().getChild("kepala").xRot += net.minecraft.util.Mth.sin(state.ageInTicks * 0.08f) * 0.06f;
		root().getChild("kaki").zRot += net.minecraft.util.Mth.sin(state.walkAnimationPos * 0.8f) * state.walkAnimationSpeed * 0.05f;
		for (int i = 0; i < baked.length; i++) {
			baked[i].apply(state.anims[i], state.ageInTicks);
		}
	}
}
