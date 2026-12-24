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

public class BurungModel extends EntityModel<BwState> {
	private static final AnimationDefinition MOVE_0 = AnimationDefinition.Builder.withLength(2.4f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(-25.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.degreeVec(50.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 14.0f, 8.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.posVec(0.0f, -20.0f, -28.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.4f, KeyframeAnimations.posVec(0.0f, -12.0f, -24.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 14.0f, 8.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.posVec(0.0f, -20.0f, -28.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.4f, KeyframeAnimations.posVec(0.0f, -12.0f, -24.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.7f, KeyframeAnimations.degreeVec(0.0f, 50.0f, -20.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.degreeVec(0.0f, 50.0f, -20.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 14.0f, 8.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.posVec(0.0f, -20.0f, -28.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.4f, KeyframeAnimations.posVec(0.0f, -12.0f, -24.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.7f, KeyframeAnimations.degreeVec(0.0f, -50.0f, 20.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.degreeVec(0.0f, -50.0f, 20.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 14.0f, 8.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.posVec(0.0f, -20.0f, -28.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.4f, KeyframeAnimations.posVec(0.0f, -12.0f, -24.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_1 = AnimationDefinition.Builder.withLength(2.0f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, 6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.posVec(0.0f, 6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, 6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.posVec(0.0f, 6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.2f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.4f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.8f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 40.0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, 6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.posVec(0.0f, 6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.2f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.4f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.8f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 40.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -40.0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, 6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.6f, KeyframeAnimations.posVec(0.0f, 6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_2 = AnimationDefinition.Builder.withLength(2.6f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.posVec(0.0f, 30.0f, 14.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.8f, KeyframeAnimations.posVec(0.0f, 30.0f, 14.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("kepala", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.posVec(0.0f, 30.0f, 14.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.8f, KeyframeAnimations.posVec(0.0f, 30.0f, 14.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.13f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.26f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.39f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.52f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.65f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.78f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.91f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.04f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.17f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.43f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.56f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.69f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.82f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.95f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.08f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.21f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.34f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.47f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.posVec(0.0f, 30.0f, 14.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.8f, KeyframeAnimations.posVec(0.0f, 30.0f, 14.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.13f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.26f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.39f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.52f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.65f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.78f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.91f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.04f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.17f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.43f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.56f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.69f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.82f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.95f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.08f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.21f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.34f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -55.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.47f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 55.0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.8f, KeyframeAnimations.posVec(0.0f, 30.0f, 14.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.8f, KeyframeAnimations.posVec(0.0f, 30.0f, 14.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private final KeyframeAnimation[] baked;

	public BurungModel(ModelPart root) {
		super(root);
		baked = new KeyframeAnimation[] { MOVE_0.bake(root), MOVE_1.bake(root), MOVE_2.bake(root) };
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition badan = root.addOrReplaceChild("badan", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0f, -4.0f, -6.0f, 8f, 8f, 12f)
				.texOffs(40, 0).addBox(-4.25f, -2.5f, -4.5f, 8.5f, 5f, 3f)
				.texOffs(64, 0).addBox(-4.5f, -0.5f, 6.0f, 9f, 1f, 6f)
				.texOffs(94, 0).addBox(-2.5f, 3.5f, -0.5f, 1f, 3f, 1f)
				.texOffs(98, 0).addBox(1.5f, 3.5f, -0.5f, 1f, 3f, 1f),
				PartPose.offset(0f, -4f, 0f));
		PartDefinition kepala = root.addOrReplaceChild("kepala", CubeListBuilder.create()
				.texOffs(102, 0).addBox(-2.5f, -5.5f, -4.5f, 5f, 5f, 5f)
				.texOffs(122, 0).addBox(-1.0f, -3.0f, -8.0f, 2f, 2f, 4f)
				.texOffs(134, 0).addBox(-2.0f, -5.0f, -4.85f, 1f, 1f, 0.5f)
				.texOffs(138, 0).addBox(1.0f, -5.0f, -4.85f, 1f, 1f, 0.5f)
				.texOffs(142, 0).addBox(-3.0f, -0.5f, -3.0f, 6f, 2f, 4f),
				PartPose.offset(0f, -7f, -6f));
		PartDefinition sayap_kiri = root.addOrReplaceChild("sayap_kiri", CubeListBuilder.create()
				.texOffs(162, 0).addBox(-18.0f, -0.75f, -5.0f, 18f, 1.5f, 8f)
				.texOffs(214, 0).addBox(-28.0f, -0.5f, -3.0f, 10f, 1f, 6f)
				.texOffs(0, 20).addBox(-7.0f, 0.2f, 2.0f, 4f, 0.6f, 6f)
				.texOffs(20, 20).addBox(-13.0f, 0.2f, 2.0f, 4f, 0.6f, 6f)
				.texOffs(40, 20).addBox(-19.0f, 0.2f, 2.0f, 4f, 0.6f, 6f)
				.texOffs(60, 20).addBox(-25.0f, 0.2f, 2.0f, 4f, 0.6f, 6f),
				PartPose.offset(-4f, -7f, 0f));
		PartDefinition sayap_kanan = root.addOrReplaceChild("sayap_kanan", CubeListBuilder.create()
				.texOffs(80, 20).addBox(0.0f, -0.75f, -5.0f, 18f, 1.5f, 8f)
				.texOffs(132, 20).addBox(18.0f, -0.5f, -3.0f, 10f, 1f, 6f)
				.texOffs(164, 20).addBox(3.0f, 0.2f, 2.0f, 4f, 0.6f, 6f)
				.texOffs(184, 20).addBox(9.0f, 0.2f, 2.0f, 4f, 0.6f, 6f)
				.texOffs(204, 20).addBox(15.0f, 0.2f, 2.0f, 4f, 0.6f, 6f)
				.texOffs(224, 20).addBox(21.0f, 0.2f, 2.0f, 4f, 0.6f, 6f),
				PartPose.offset(4f, -7f, 0f));
		return LayerDefinition.create(mesh, 256, 32);
	}

	@Override
	public void setupAnim(BwState state) {
		super.setupAnim(state);
		float f2 = net.minecraft.util.Mth.sin(state.ageInTicks * 0.6f) * 0.5f;
		root().getChild("sayap_kiri").zRot += f2;
		root().getChild("sayap_kanan").zRot -= f2;
		for (int i = 0; i < baked.length; i++) {
			baked[i].apply(state.anims[i], state.ageInTicks);
		}
	}
}
