package com.battleworld.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class KsatriaModel extends EntityModel<BwState> {
	public KsatriaModel(ModelPart root) {
		super(root);
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition badan = root.addOrReplaceChild("badan", CubeListBuilder.create().texOffs(0, 20).addBox(-4f, -12f, -3f, 8f, 12f, 6f).texOffs(30, 20).addBox(-5.5f, -12.5f, -3.5f, 11f, 3f, 7f), PartPose.offset(0f, 12f, 0f));
		PartDefinition kepala = badan.addOrReplaceChild("kepala", CubeListBuilder.create().texOffs(0, 0).addBox(-4f, -8f, -4f, 8f, 8f, 8f).texOffs(32, 0).addBox(-0.5f, -12f, -4f, 1f, 4f, 8f), PartPose.offset(0f, -12f, 0f));
		PartDefinition lengan_kiri = badan.addOrReplaceChild("lengan_kiri", CubeListBuilder.create().texOffs(0, 40).addBox(-2f, -1f, -2f, 4f, 12f, 4f).texOffs(18, 40).addBox(-4f, 0f, -5f, 1f, 10f, 8f), PartPose.offset(-6f, -11f, 0f));
		PartDefinition lengan_kanan = badan.addOrReplaceChild("lengan_kanan", CubeListBuilder.create().texOffs(38, 40).addBox(-2f, -1f, -2f, 4f, 12f, 4f).texOffs(56, 40).addBox(-0.5f, 9f, -13f, 1f, 2f, 12f), PartPose.offset(6f, -11f, 0f));
		PartDefinition kaki_kiri = root.addOrReplaceChild("kaki_kiri", CubeListBuilder.create().texOffs(76, 40).addBox(-2f, 0f, -2f, 4f, 12f, 4f), PartPose.offset(-2f, 12f, 0f));
		PartDefinition kaki_kanan = root.addOrReplaceChild("kaki_kanan", CubeListBuilder.create().texOffs(94, 40).addBox(-2f, 0f, -2f, 4f, 12f, 4f), PartPose.offset(2f, 12f, 0f));
		return LayerDefinition.create(mesh, 128, 64);
	}

	@Override
	public void setupAnim(BwState state) {
		super.setupAnim(state);
		float swing = net.minecraft.util.Mth.cos(state.walkAnimationPos * 0.6f) * state.walkAnimationSpeed;
		root().getChild("kaki_kiri").xRot += swing;
		root().getChild("kaki_kanan").xRot -= swing;
		if (state.anims[0].isStarted() || state.anims[1].isStarted()) {
			root().getChild("badan").getChild("lengan_kanan").xRot -= 1.6f + net.minecraft.util.Mth.sin(state.ageInTicks * 0.6f);
		}
	}
}
