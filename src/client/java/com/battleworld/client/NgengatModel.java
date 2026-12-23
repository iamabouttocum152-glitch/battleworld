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

public class NgengatModel extends EntityModel<BwState> {
	private static final AnimationDefinition MOVE_0 = AnimationDefinition.Builder.withLength(2.2f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 8.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.7f, KeyframeAnimations.posVec(0.0f, 8.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.15f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.45f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.9f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.65f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.8f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.95f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.1f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 8.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.7f, KeyframeAnimations.posVec(0.0f, 8.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.15f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.45f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.9f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.5f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.65f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.8f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.95f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 45.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.1f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, 8.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.7f, KeyframeAnimations.posVec(0.0f, 8.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_1 = AnimationDefinition.Builder.withLength(2.2f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.degreeVec(-30.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0f, KeyframeAnimations.degreeVec(45.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.degreeVec(45.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.posVec(0.0f, 14.0f, 12.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0f, KeyframeAnimations.posVec(0.0f, -20.0f, -16.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.posVec(0.0f, -20.0f, -16.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.27f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.54f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.81f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.08f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.62f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.89f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.16f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.posVec(0.0f, 14.0f, 12.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0f, KeyframeAnimations.posVec(0.0f, -20.0f, -16.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.posVec(0.0f, -20.0f, -16.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.27f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.54f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.81f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.08f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.62f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.89f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 30.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.16f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6f, KeyframeAnimations.posVec(0.0f, 14.0f, 12.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0f, KeyframeAnimations.posVec(0.0f, -20.0f, -16.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.3f, KeyframeAnimations.posVec(0.0f, -20.0f, -16.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_2 = AnimationDefinition.Builder.withLength(2.6f)
			.addAnimation("badan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -8.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0.0f, -8.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kiri", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 85.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.degreeVec(0.0f, -0.0f, 85.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kiri", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -8.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0.0f, -8.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kanan", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -85.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.degreeVec(0.0f, -0.0f, -85.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("sayap_kanan", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.posVec(0.0f, -8.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0.0f, -8.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private final KeyframeAnimation[] baked;

	public NgengatModel(ModelPart root) {
		super(root);
		baked = new KeyframeAnimation[] { MOVE_0.bake(root), MOVE_1.bake(root), MOVE_2.bake(root) };
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition badan = root.addOrReplaceChild("badan", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3.5f, -3.5f, -4.5f, 7f, 7f, 9f)
				.texOffs(32, 0).addBox(-2.5f, -1.5f, 4.0f, 5f, 5f, 10f)
				.texOffs(62, 0).addBox(-3.0f, -4.0f, -9.5f, 6f, 6f, 5f)
				.texOffs(84, 0).addBox(-3.0f, -3.0f, -10.5f, 2f, 2f, 1f)
				.texOffs(90, 0).addBox(1.0f, -3.0f, -10.5f, 2f, 2f, 1f)
				.texOffs(96, 0).addBox(-3.5f, -10.5f, -9.5f, 1f, 7f, 1f)
				.texOffs(100, 0).addBox(2.5f, -10.5f, -9.5f, 1f, 7f, 1f)
				.texOffs(104, 0).addBox(-3.5f, 2.0f, 2.5f, 1f, 6f, 1f)
				.texOffs(108, 0).addBox(-3.5f, 2.0f, -3.5f, 1f, 6f, 1f)
				.texOffs(112, 0).addBox(2.5f, 2.0f, 2.5f, 1f, 6f, 1f)
				.texOffs(116, 0).addBox(2.5f, 2.0f, -3.5f, 1f, 6f, 1f)
				.texOffs(120, 0).addBox(-1.0f, 0.0f, 13.5f, 2f, 2f, 5f),
				PartPose.offset(0f, -4f, 0f));
		PartDefinition sayap_kiri = root.addOrReplaceChild("sayap_kiri", CubeListBuilder.create()
				.texOffs(134, 0).addBox(-22.0f, -0.5f, -8.0f, 22f, 1f, 12f)
				.texOffs(202, 0).addBox(-16.0f, -0.5f, 4.0f, 16f, 1f, 10f)
				.texOffs(0, 16).addBox(-19.0f, -0.95f, -5.5f, 6f, 0.5f, 5f),
				PartPose.offset(-3f, -6f, 0f));
		PartDefinition sayap_kanan = root.addOrReplaceChild("sayap_kanan", CubeListBuilder.create()
				.texOffs(22, 16).addBox(0.0f, -0.5f, -8.0f, 22f, 1f, 12f)
				.texOffs(90, 16).addBox(0.0f, -0.5f, 4.0f, 16f, 1f, 10f)
				.texOffs(142, 16).addBox(13.0f, -0.95f, -5.5f, 6f, 0.5f, 5f),
				PartPose.offset(3f, -6f, 0f));
		return LayerDefinition.create(mesh, 256, 32);
	}

	@Override
	public void setupAnim(BwState state) {
		super.setupAnim(state);
		float flap = net.minecraft.util.Mth.sin(state.ageInTicks * 0.9f) * 0.7f;
		root().getChild("sayap_kiri").zRot += flap;
		root().getChild("sayap_kanan").zRot -= flap;
		for (int i = 0; i < baked.length; i++) {
			baked[i].apply(state.anims[i], state.ageInTicks);
		}
	}
}
