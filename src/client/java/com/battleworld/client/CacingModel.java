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

public class CacingModel extends EntityModel<BwState> {
	private static final AnimationDefinition MOVE_0 = AnimationDefinition.Builder.withLength(2.4f)
			.addAnimation("ruas0", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.degreeVec(-70.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.degreeVec(-60.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.7f, KeyframeAnimations.degreeVec(40.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas0", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, -30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.posVec(0.0f, -30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.posVec(0.0f, 16.0f, -8.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.7f, KeyframeAnimations.posVec(0.0f, 2.0f, -10.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.degreeVec(-40.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.degreeVec(-30.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.7f, KeyframeAnimations.degreeVec(15.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas1", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, -30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.posVec(0.0f, -30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.posVec(0.0f, 16.0f, -8.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.7f, KeyframeAnimations.posVec(0.0f, 2.0f, -10.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.degreeVec(-10.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas2", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, -30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.posVec(0.0f, -30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.posVec(0.0f, 16.0f, -8.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.7f, KeyframeAnimations.posVec(0.0f, 2.0f, -10.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas3", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, -30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.posVec(0.0f, -30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.posVec(0.0f, 16.0f, -8.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.7f, KeyframeAnimations.posVec(0.0f, 2.0f, -10.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas4", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, -30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.1f, KeyframeAnimations.posVec(0.0f, -30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.35f, KeyframeAnimations.posVec(0.0f, 16.0f, -8.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.7f, KeyframeAnimations.posVec(0.0f, 2.0f, -10.0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.4f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_1 = AnimationDefinition.Builder.withLength(2.0f)
			.addAnimation("ruas0", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.4f, KeyframeAnimations.degreeVec(0.0f, -45.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.9f, KeyframeAnimations.degreeVec(0.0f, 55.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.4f, KeyframeAnimations.degreeVec(0.0f, -30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas0", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.55f, KeyframeAnimations.degreeVec(0.0f, -35.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.05f, KeyframeAnimations.degreeVec(0.0f, 40.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.55f, KeyframeAnimations.degreeVec(0.0f, -20.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas1", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.7f, KeyframeAnimations.degreeVec(0.0f, -25.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.2f, KeyframeAnimations.degreeVec(0.0f, 30.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.7f, KeyframeAnimations.degreeVec(0.0f, -10.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas2", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas3", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas4", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationDefinition MOVE_2 = AnimationDefinition.Builder.withLength(2.6f)
			.addAnimation("ruas0", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.degreeVec(40.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.degreeVec(40.0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas0", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, -6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0.0f, -6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas1", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, -6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0.0f, -6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas2", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, -6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0.0f, -6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas3", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, -6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0.0f, -6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("ruas4", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5f, KeyframeAnimations.posVec(0.0f, -6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.2f, KeyframeAnimations.posVec(0.0f, -6.0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private final KeyframeAnimation[] baked;

	public CacingModel(ModelPart root) {
		super(root);
		baked = new KeyframeAnimation[] { MOVE_0.bake(root), MOVE_1.bake(root), MOVE_2.bake(root) };
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition ruas0 = root.addOrReplaceChild("ruas0", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6.0f, -8.0f, -4.0f, 12.0f, 12.0f, 8f)
				.texOffs(40, 0).addBox(-3.5f, -5.5f, -5.0f, 7f, 7f, 1f)
				.texOffs(56, 0).addBox(-5.0f, 1.0f, -8.0f, 2f, 2f, 4f)
				.texOffs(68, 0).addBox(-5.0f, -7.0f, -8.0f, 2f, 2f, 4f)
				.texOffs(80, 0).addBox(3.0f, 1.0f, -8.0f, 2f, 2f, 4f)
				.texOffs(92, 0).addBox(3.0f, -7.0f, -8.0f, 2f, 2f, 4f)
				.texOffs(104, 0).addBox(-7.0f, -9.0f, -1.0f, 2f, 6f, 2f)
				.texOffs(112, 0).addBox(5.0f, -9.0f, -1.0f, 2f, 6f, 2f)
				.texOffs(120, 0).addBox(-2.0f, -9.5f, 0.0f, 4f, 3f, 4f),
				PartPose.offset(0f, 18f, 0f));
		PartDefinition ruas1 = root.addOrReplaceChild("ruas1", CubeListBuilder.create()
				.texOffs(136, 0).addBox(-5.2f, -5.2f, -4.0f, 10.4f, 10.4f, 8f),
				PartPose.offset(0f, 18f, 9f));
		PartDefinition ruas2 = root.addOrReplaceChild("ruas2", CubeListBuilder.create()
				.texOffs(174, 0).addBox(-4.4f, -4.4f, -4.0f, 8.8f, 8.8f, 8f),
				PartPose.offset(0f, 18f, 18f));
		PartDefinition ruas3 = root.addOrReplaceChild("ruas3", CubeListBuilder.create()
				.texOffs(208, 0).addBox(-3.6f, -3.6f, -4.0f, 7.2f, 7.2f, 8f),
				PartPose.offset(0f, 18f, 27f));
		PartDefinition ruas4 = root.addOrReplaceChild("ruas4", CubeListBuilder.create()
				.texOffs(0, 20).addBox(-2.8f, -2.8f, -4.0f, 5.6f, 5.6f, 8f),
				PartPose.offset(0f, 18f, 36f));
		return LayerDefinition.create(mesh, 256, 64);
	}

	@Override
	public void setupAnim(BwState state) {
		super.setupAnim(state);
		for (int s = 0; s < 5; s++) {
			root().getChild("ruas" + s).x += net.minecraft.util.Mth.sin(state.ageInTicks * 0.2f - s) * 1.2f;
		}
		for (int i = 0; i < baked.length; i++) {
			baked[i].apply(state.anims[i], state.ageInTicks);
		}
	}
}
