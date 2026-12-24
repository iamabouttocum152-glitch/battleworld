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

public class KalajengkingModel extends EntityModel<BwState> {
	private static final AnimationDefinition MOVE_0 = AnimationDefinition.Builder.withLength(1.6f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ekor", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(-30.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.degreeVec(75.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0f, KeyframeAnimations.degreeVec(75.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ekor", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("capit_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(0.0f, 25.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.degreeVec(0.0f, -10.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("capit_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("capit_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(0.0f, -25.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.degreeVec(0.0f, 10.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("capit_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_1 = AnimationDefinition.Builder.withLength(2.6f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-15.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 0.0f, -6.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ekor", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(-60.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.7f, KeyframeAnimations.degreeVec(-60.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ekor", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 0.0f, -6.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("capit_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 0.0f, -6.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("capit_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 0.0f, -6.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 0.0f, -6.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 0.0f, -6.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_2 = AnimationDefinition.Builder.withLength(2.6f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.9f, KeyframeAnimations.posVec(0.0f, -14.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0.0f, -14.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.3f, KeyframeAnimations.posVec(0.0f, 3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ekor", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.9f, KeyframeAnimations.posVec(0.0f, -14.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0.0f, -14.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.3f, KeyframeAnimations.posVec(0.0f, 3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("capit_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.degreeVec(0.0f, -35.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.3f, KeyframeAnimations.degreeVec(0.0f, 30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("capit_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.9f, KeyframeAnimations.posVec(0.0f, -14.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0.0f, -14.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.3f, KeyframeAnimations.posVec(0.0f, 3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("capit_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.degreeVec(0.0f, 35.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.3f, KeyframeAnimations.degreeVec(0.0f, -30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("capit_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.9f, KeyframeAnimations.posVec(0.0f, -14.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0.0f, -14.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.3f, KeyframeAnimations.posVec(0.0f, 3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.9f, KeyframeAnimations.posVec(0.0f, -14.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0.0f, -14.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.3f, KeyframeAnimations.posVec(0.0f, 3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kaki_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.9f, KeyframeAnimations.posVec(0.0f, -14.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0.0f, -14.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.3f, KeyframeAnimations.posVec(0.0f, 3.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private final KeyframeAnimation[] baked;

	public KalajengkingModel(ModelPart root) {
		super(root);
		baked = new KeyframeAnimation[] { MOVE_0.bake(root), MOVE_1.bake(root), MOVE_2.bake(root) };
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition badan = root.addOrReplaceChild("badan", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.0f, -2.5f, -7.0f, 12f, 5f, 14f)
				.texOffs(52, 0).addBox(-4.5f, -4.0f, -3.5f, 9f, 2f, 9f)
				.texOffs(88, 0).addBox(-4.5f, -2.0f, -10.0f, 9f, 4f, 4f)
				.texOffs(114, 0).addBox(-2.75f, -2.75f, -10.45f, 1.5f, 1.5f, 0.5f)
				.texOffs(120, 0).addBox(1.25f, -2.75f, -10.45f, 1.5f, 1.5f, 0.5f),
				PartPose.offset(0f, 18f, 0f));
		PartDefinition ekor = root.addOrReplaceChild("ekor", CubeListBuilder.create()
				.texOffs(126, 0).addBox(-2.5f, -3.5f, 0.0f, 5f, 5f, 6f)
				.texOffs(148, 0).addBox(-2.0f, -9.5f, 4.0f, 4f, 7f, 4f)
				.texOffs(164, 0).addBox(-2.0f, -15.0f, 2.0f, 4f, 6f, 4f)
				.texOffs(180, 0).addBox(-1.5f, -17.5f, -4.5f, 3f, 3f, 7f)
				.texOffs(200, 0).addBox(-2.0f, -17.0f, -8.0f, 4f, 4f, 4f)
				.texOffs(216, 0).addBox(-0.75f, -14.0f, -8.75f, 1.5f, 4f, 1.5f),
				PartPose.offset(0f, 16f, 7f));
		PartDefinition capit_kiri = root.addOrReplaceChild("capit_kiri", CubeListBuilder.create()
				.texOffs(224, 0).addBox(-5.0f, -1.5f, -7.0f, 4f, 3f, 8f)
				.texOffs(0, 19).addBox(-8.0f, -2.5f, -13.5f, 8f, 5f, 7f)
				.texOffs(30, 19).addBox(-7.0f, -1.5f, -17.5f, 2f, 3f, 5f)
				.texOffs(44, 19).addBox(-2.5f, -1.5f, -17.5f, 2f, 3f, 5f),
				PartPose.offset(-5f, 18f, -8f));
		PartDefinition capit_kanan = root.addOrReplaceChild("capit_kanan", CubeListBuilder.create()
				.texOffs(58, 19).addBox(1.0f, -1.5f, -7.0f, 4f, 3f, 8f)
				.texOffs(82, 19).addBox(0.0f, -2.5f, -13.5f, 8f, 5f, 7f)
				.texOffs(112, 19).addBox(5.0f, -1.5f, -17.5f, 2f, 3f, 5f)
				.texOffs(126, 19).addBox(0.5f, -1.5f, -17.5f, 2f, 3f, 5f),
				PartPose.offset(5f, 18f, -8f));
		PartDefinition kaki_kiri = root.addOrReplaceChild("kaki_kiri", CubeListBuilder.create()
				.texOffs(140, 19).addBox(-8.0f, -0.75f, 4.0f, 8f, 1.5f, 2f)
				.texOffs(160, 19).addBox(-8.75f, -0.5f, 4.0f, 1.5f, 7f, 2f)
				.texOffs(168, 19).addBox(-8.0f, -0.75f, 0.0f, 8f, 1.5f, 2f)
				.texOffs(188, 19).addBox(-8.75f, -0.5f, 0.0f, 1.5f, 7f, 2f)
				.texOffs(196, 19).addBox(-8.0f, -0.75f, -4.0f, 8f, 1.5f, 2f)
				.texOffs(216, 19).addBox(-8.75f, -0.5f, -4.0f, 1.5f, 7f, 2f),
				PartPose.offset(-6f, 18f, 0f));
		PartDefinition kaki_kanan = root.addOrReplaceChild("kaki_kanan", CubeListBuilder.create()
				.texOffs(224, 19).addBox(0.0f, -0.75f, 4.0f, 8f, 1.5f, 2f)
				.texOffs(244, 19).addBox(7.25f, -0.5f, 4.0f, 1.5f, 7f, 2f)
				.texOffs(0, 31).addBox(0.0f, -0.75f, 0.0f, 8f, 1.5f, 2f)
				.texOffs(20, 31).addBox(7.25f, -0.5f, 0.0f, 1.5f, 7f, 2f)
				.texOffs(28, 31).addBox(0.0f, -0.75f, -4.0f, 8f, 1.5f, 2f)
				.texOffs(48, 31).addBox(7.25f, -0.5f, -4.0f, 1.5f, 7f, 2f),
				PartPose.offset(6f, 18f, 0f));
		return LayerDefinition.create(mesh, 256, 64);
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
