package com.battleworld.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

// Dibuat otomatis dari preview Bioma 4.
final class PasirData {
	static final float[] SCALE = {10f, 8f, 7f, 8f, 9f};
	static final String[][] BONES = {{"hip", "chest", "head", "armL", "armL2", "armR", "armR2", "legL", "legL2", "legR", "legR2", "cape", "wp"}, {"hip", "chest", "head", "armL", "armL2", "armR", "armR2", "legL", "legL2", "legR", "legR2", "spool", "need", "rag"}, {"hip", "head", "jaw", "t1", "t2", "t3", "fl", "fl2", "fr", "fr2", "bl", "bl2", "br", "br2"}, {"s0", "s1", "s2", "s3", "s4", "s5", "s6", "s7", "head", "jaw"}, {"hip", "head", "wL", "wL2", "wR", "wR2", "t1", "t2", "fl", "fl2", "fr", "fr2", "bl", "bl2", "br", "br2"}};
	static final int[][] PARENTS = {{-1, 0, 1, 1, 3, 1, 5, 0, 7, 0, 9, 1, 6}, {-1, 0, 1, 1, 3, 1, 5, 0, 7, 0, 9, 1, 6, 4}, {-1, 0, 1, 0, 3, 4, 0, 6, 0, 8, 0, 10, 0, 12}, {-1, 0, 1, 2, 3, 4, 5, 6, 7, 8}, {-1, 0, 0, 2, 0, 4, 0, 6, 0, 8, 0, 10, 0, 12, 0, 14}};
	static final String[][] LEGS = {{"legL", "legR"}, {"legL", "legR"}, {"fl", "fr", "bl", "br"}, {}, {"fl", "br", "fr", "bl"}};
	static final String[][] TAIL = {{}, {}, {"t1", "t2", "t3"}, {}, {"t1", "t2"}};
	static final String[][][] MOVES = {{{"chest:0,-1,0;armR:-2.6,-0.6,0.5;armL:-0.8,0,-0.6;legL:-0.5;legR:0.4;legR2:0.5;cape:0.5", "chest:0.35,1.2,0;armR:-0.7,1,-0.3;armL:0.6,0,-0.9;legL:-0.9;legL2:0.8;legR:0.6;cape:1"}, {"hip:0,0,0,0,-0.5;armR:-0.5;armL:-0.5;legL:-0.9;legL2:1.6;legR:0.2;legR2:1.3;head:0.4;chest:0.3", "hip:0,0,0,0,1.6;armR:-3;armL:-3,0,-0.4;head:-0.5;legL:-0.3;legL2:0.9;legR2:0.4;cape:1.1"}, {"armR:-2.8;armL:-2.8;head:-0.4;chest:-0.3", "armR:-1.2;armL:-1.2;chest:0.5;head:0.3;legL:-0.5;legL2:0.6;legR:0.4"}, {"hip:0,0,0,0,-0.4,-0.8;chest:0.5,-1.4;armR:0.8,0,1;legL:-0.8;legL2:1.2;cape:0.9", "hip:0,6.283,0,0,0.3,1.4;chest:0.2,0.8;armR:-1.5,0,1.2;armL:0,0,-1.3;cape:1.3"}}, {{"chest:-0.3,0.8,0;armL:0.9,0,-0.5;armL2:-1;head:0,-0.6", "chest:0.5,-0.7,0;armL:-1.6;armR:0.5;legL:-0.6;legL2:0.5;legR:0.5"}, {"chest:-0.2,-0.7,0;armR:-2.9,0,0.3;armR2:-1.2;armL:-1.4;legL:-0.4;legR:0.3", "chest:0.5,0.6,0;armR:-1.3;armL:0.6;legL:-0.8;legL2:0.7;legR:0.6"}, {"chest:-0.3;head:-0.3;armL:-1.4,0,-1;armR:-1.4,0,1", "chest:0.45;armL:-1.6,0.3;armR:-1.6,-0.3;legL:-0.4;legR:0.4"}}, {{"hip:0,0,0,0,-0.25,-0.6;jaw:-1.1;head:-0.2", "hip:0,0,6.28,0,0.3,1.4;jaw:0.05;t1:0,0.6;t2:0,0.6"}, {"hip:0,-0.8,0;t1:0,-0.8;t2:0,-0.7;t3:0,-0.6;head:0,0.5", "hip:0,3.8,0;t1:0,0.8;t2:0,0.7;t3:0,0.6"}, {"hip:-0.2,0,0,0,0,-0.5;head:-0.5;jaw:-0.9;t1:0,0.5", "hip:0.1,0,0,0,0,0.6;head:0.1;jaw:-0.5;t1:0,-0.5;t2:0,-0.5"}}, {{"s4:-0.4;s5:-0.4;s6:0.1;head:0.3;jaw:0.5", "s1:0,0,0,0,0,1.3;s5:0.25;s6:0.15;s7:0.1;head:-0.4;jaw:1"}, {"s5:-0.4;s6:-0.3;head:-0.3", "s5:0.2;s6:0.3;head:0.1;jaw:0.9"}, {"s5:-0.3;s6:-0.3;head:0.4", "s1:0,0,0,0,0,0.4;s5:0.3;s6:0.2;head:-0.2;jaw:0.7"}}, {{"hip:0.2,0,0,0,-0.6;bl:-0.8;bl2:1.4;br:-0.8;br2:1.4;wL:0,0,-1;wR:0,0,1;head:0.3", "hip:-0.3,0,0,0,1.6,2.6;fl:-1.8;fr:-1.8;bl:1;br:1;wL:0,0,0.9;wR:0,0,-0.9"}, {"head:0.6;hip:0.15,0,0,0,-0.3;wL:0,0,-0.6;wR:0,0,0.6", "head:-0.6;hip:-0.25;wL:0,0,0.6;wR:0,0,-0.6;fl:0.2;fr:0.2"}, {"hip:-0.5,0,0,0,0.3;fl:-1.6;fr:-1.2;head:-0.5;wL:0,0,-0.9;wR:0,0,0.9", "hip:0.15,0,0,0,-0.2;fl:-0.3;fr:-0.3;head:0.4;wL:0,0,0.5;wR:0,0,-0.5"}}};

	static LayerDefinition create(int mob) {
		return switch (mob) {
			case 0 -> create0();
			case 1 -> create1();
			case 2 -> create2();
			case 3 -> create3();
			default -> create4();
		};
	}

	private static LayerDefinition create0() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p0 = root.addOrReplaceChild("hip", CubeListBuilder.create()
				.texOffs(308, 0).addBox(-5.00f, -2.00f, -3.00f, 10f, 4f, 6f),
				PartPose.offsetAndRotation(0.00f, 4.00f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p1 = p0.addOrReplaceChild("chest", CubeListBuilder.create()
				.texOffs(104, 0).addBox(-7.00f, -13.00f, -4.00f, 14f, 13f, 8f)
				.texOffs(28, 36).addBox(-3.50f, -13.00f, -4.50f, 7f, 4f, 1f)
				.texOffs(366, 0).addBox(-5.50f, -1.50f, -3.50f, 11f, 2f, 7f),
				PartPose.offsetAndRotation(0.00f, -2.50f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(148, 0).addBox(-4.00f, -8.50f, -4.00f, 8f, 8f, 8f)
				.texOffs(110, 36).addBox(-3.00f, -5.50f, -4.80f, 6f, 1f, 1f)
				.texOffs(44, 36).addBox(-6.00f, -10.50f, -1.50f, 12f, 2f, 3f)
				.texOffs(340, 0).addBox(-7.00f, -17.50f, -1.00f, 2f, 8f, 2f)
				.texOffs(348, 0).addBox(5.00f, -17.50f, -1.00f, 2f, 8f, 2f),
				PartPose.offsetAndRotation(0.00f, -13.50f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p3 = p1.addOrReplaceChild("armL", CubeListBuilder.create()
				.texOffs(252, 0).addBox(-2.00f, -0.25f, -2.00f, 4f, 8f, 4f),
				PartPose.offsetAndRotation(-9.00f, -11.00f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p4 = p3.addOrReplaceChild("armL2", CubeListBuilder.create()
				.texOffs(284, 0).addBox(-1.50f, -0.25f, -1.50f, 3f, 8f, 3f)
				.texOffs(450, 0).addBox(-2.00f, 6.50f, -4.05f, 4f, 2f, 6f),
				PartPose.offsetAndRotation(0.00f, 7.50f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p5 = p1.addOrReplaceChild("armR", CubeListBuilder.create()
				.texOffs(268, 0).addBox(-2.00f, -0.25f, -2.00f, 4f, 8f, 4f),
				PartPose.offsetAndRotation(9.00f, -11.00f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p6 = p5.addOrReplaceChild("armR2", CubeListBuilder.create()
				.texOffs(296, 0).addBox(-1.50f, -0.25f, -1.50f, 3f, 8f, 3f)
				.texOffs(470, 0).addBox(-2.00f, 6.50f, -4.05f, 4f, 2f, 6f),
				PartPose.offsetAndRotation(0.00f, 7.50f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p7 = p0.addOrReplaceChild("legL", CubeListBuilder.create()
				.texOffs(180, 0).addBox(-2.50f, -0.25f, -2.50f, 5f, 10f, 5f),
				PartPose.offsetAndRotation(-3.20f, 0.00f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p8 = p7.addOrReplaceChild("legL2", CubeListBuilder.create()
				.texOffs(220, 0).addBox(-2.00f, -0.25f, -2.00f, 4f, 10f, 4f)
				.texOffs(402, 0).addBox(-2.50f, 8.50f, -4.70f, 5f, 2f, 7f),
				PartPose.offsetAndRotation(0.00f, 9.50f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p9 = p0.addOrReplaceChild("legR", CubeListBuilder.create()
				.texOffs(200, 0).addBox(-2.50f, -0.25f, -2.50f, 5f, 10f, 5f),
				PartPose.offsetAndRotation(3.20f, 0.00f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p10 = p9.addOrReplaceChild("legR2", CubeListBuilder.create()
				.texOffs(236, 0).addBox(-2.00f, -0.25f, -2.00f, 4f, 10f, 4f)
				.texOffs(426, 0).addBox(-2.50f, 8.50f, -4.70f, 5f, 2f, 7f),
				PartPose.offsetAndRotation(0.00f, 9.50f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p11 = p1.addOrReplaceChild("cape", CubeListBuilder.create()
				.texOffs(72, 0).addBox(-7.50f, -0.50f, -0.50f, 15f, 23f, 1f)
				.texOffs(74, 36).addBox(-8.00f, 21.00f, -1.00f, 16f, 2f, 2f),
				PartPose.offsetAndRotation(0.00f, -12.50f, 4.50f, 0.000f, 0.000f, 0.000f));
		PartDefinition p12 = p6.addOrReplaceChild("wp", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.00f, -1.00f, -26.00f, 2f, 2f, 34f)
				.texOffs(356, 0).addBox(-0.50f, -6.00f, -27.00f, 1f, 6f, 4f)
				.texOffs(490, 0).addBox(-0.50f, -9.50f, -24.00f, 1f, 4f, 4f)
				.texOffs(0, 36).addBox(-0.50f, -9.50f, -20.00f, 1f, 2f, 6f)
				.texOffs(14, 36).addBox(-2.00f, -2.00f, 7.00f, 4f, 4f, 3f),
				PartPose.offsetAndRotation(0.00f, 7.50f, 0.00f, 0.000f, 0.000f, 0.000f));
		return LayerDefinition.create(mesh, 512, 64);
	}

	private static LayerDefinition create1() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p0 = root.addOrReplaceChild("hip", CubeListBuilder.create()
				.texOffs(148, 0).addBox(-4.00f, -2.00f, -2.50f, 8f, 4f, 5f),
				PartPose.offsetAndRotation(0.00f, 8.00f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p1 = p0.addOrReplaceChild("chest", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.50f, -10.20f, -3.00f, 11f, 10f, 6f)
				.texOffs(420, 0).addBox(-3.00f, -10.30f, -3.70f, 6f, 3f, 1f)
				.texOffs(222, 0).addBox(-4.50f, -1.40f, -3.00f, 9f, 2f, 6f),
				PartPose.offsetAndRotation(0.00f, -2.00f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p2 = p1.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(60, 0).addBox(-3.00f, -6.20f, -3.00f, 6f, 6f, 6f)
				.texOffs(434, 0).addBox(-1.86f, -4.10f, -3.62f, 1f, 1f, 1f)
				.texOffs(438, 0).addBox(0.86f, -4.10f, -3.62f, 1f, 1f, 1f)
				.texOffs(252, 0).addBox(-3.50f, -7.06f, -3.50f, 7f, 1f, 7f),
				PartPose.offsetAndRotation(0.00f, -10.80f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p3 = p1.addOrReplaceChild("armL", CubeListBuilder.create()
				.texOffs(174, 0).addBox(-1.50f, 0.00f, -1.50f, 3f, 6f, 3f),
				PartPose.offsetAndRotation(-7.20f, -8.80f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p4 = p3.addOrReplaceChild("armL2", CubeListBuilder.create()
				.texOffs(186, 0).addBox(-1.50f, 0.00f, -1.50f, 3f, 6f, 3f)
				.texOffs(388, 0).addBox(-1.50f, 5.00f, -3.34f, 3f, 2f, 5f),
				PartPose.offsetAndRotation(0.00f, 6.00f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p5 = p1.addOrReplaceChild("armR", CubeListBuilder.create()
				.texOffs(198, 0).addBox(-1.50f, 0.00f, -1.50f, 3f, 6f, 3f),
				PartPose.offsetAndRotation(7.20f, -8.80f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p6 = p5.addOrReplaceChild("armR2", CubeListBuilder.create()
				.texOffs(210, 0).addBox(-1.50f, 0.00f, -1.50f, 3f, 6f, 3f)
				.texOffs(404, 0).addBox(-1.50f, 5.00f, -3.34f, 3f, 2f, 5f),
				PartPose.offsetAndRotation(0.00f, 6.00f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p7 = p0.addOrReplaceChild("legL", CubeListBuilder.create()
				.texOffs(84, 0).addBox(-2.00f, -0.20f, -2.00f, 4f, 8f, 4f),
				PartPose.offsetAndRotation(-2.56f, 0.00f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p8 = p7.addOrReplaceChild("legL2", CubeListBuilder.create()
				.texOffs(120, 0).addBox(-1.50f, -0.20f, -1.50f, 3f, 8f, 3f)
				.texOffs(280, 0).addBox(-2.00f, 6.60f, -3.96f, 4f, 2f, 6f),
				PartPose.offsetAndRotation(0.00f, 7.60f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p9 = p0.addOrReplaceChild("legR", CubeListBuilder.create()
				.texOffs(100, 0).addBox(-2.00f, -0.20f, -2.00f, 4f, 8f, 4f),
				PartPose.offsetAndRotation(2.56f, 0.00f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p10 = p9.addOrReplaceChild("legR2", CubeListBuilder.create()
				.texOffs(132, 0).addBox(-1.50f, -0.20f, -1.50f, 3f, 8f, 3f)
				.texOffs(300, 0).addBox(-2.00f, 6.60f, -3.96f, 4f, 2f, 6f),
				PartPose.offsetAndRotation(0.00f, 7.60f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p11 = p1.addOrReplaceChild("spool", CubeListBuilder.create()
				.texOffs(34, 0).addBox(-3.50f, -4.00f, -3.00f, 7f, 8f, 6f)
				.texOffs(320, 0).addBox(-5.00f, -5.30f, -3.50f, 10f, 1f, 7f)
				.texOffs(354, 0).addBox(-5.00f, 4.30f, -3.50f, 10f, 1f, 7f),
				PartPose.offsetAndRotation(0.00f, -5.60f, 6.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p12 = p6.addOrReplaceChild("need", CubeListBuilder.create()
				.texOffs(116, 0).addBox(-0.50f, 0.10f, -0.50f, 1f, 11f, 1f),
				PartPose.offsetAndRotation(0.00f, 6.40f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p13 = p4.addOrReplaceChild("rag", CubeListBuilder.create()
				.texOffs(144, 0).addBox(0.30f, 0.60f, -0.50f, 1f, 10f, 1f),
				PartPose.offsetAndRotation(0.00f, 4.00f, 0.00f, 0.000f, 0.000f, 0.000f));
		return LayerDefinition.create(mesh, 512, 16);
	}

	private static LayerDefinition create2() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p0 = root.addOrReplaceChild("hip", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.50f, -2.50f, -9.00f, 11f, 5f, 18f)
				.texOffs(58, 0).addBox(-5.00f, 1.95f, -9.00f, 10f, 1f, 18f)
				.texOffs(114, 0).addBox(-4.15f, -4.36f, -8.00f, 2f, 2f, 16f)
				.texOffs(150, 0).addBox(2.15f, -4.36f, -8.00f, 2f, 2f, 16f),
				PartPose.offsetAndRotation(0.00f, 17.35f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p1 = p0.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(312, 0).addBox(-4.00f, -2.00f, -6.15f, 8f, 4f, 6f)
				.texOffs(224, 0).addBox(-3.00f, -0.16f, -16.20f, 6f, 2f, 10f)
				.texOffs(48, 23).addBox(-3.94f, -3.80f, -4.85f, 2f, 2f, 2f)
				.texOffs(56, 23).addBox(1.94f, -3.80f, -4.85f, 2f, 2f, 2f)
				.texOffs(64, 23).addBox(-3.02f, -0.78f, -8.20f, 1f, 1f, 1f)
				.texOffs(68, 23).addBox(-3.02f, -0.78f, -11.00f, 1f, 1f, 1f)
				.texOffs(72, 23).addBox(-3.02f, -0.78f, -13.80f, 1f, 1f, 1f)
				.texOffs(76, 23).addBox(-3.02f, -0.78f, -16.60f, 1f, 1f, 1f)
				.texOffs(80, 23).addBox(2.02f, -0.78f, -8.20f, 1f, 1f, 1f)
				.texOffs(84, 23).addBox(2.02f, -0.78f, -11.00f, 1f, 1f, 1f)
				.texOffs(88, 23).addBox(2.02f, -0.78f, -13.80f, 1f, 1f, 1f)
				.texOffs(92, 23).addBox(2.02f, -0.78f, -16.60f, 1f, 1f, 1f),
				PartPose.offsetAndRotation(0.00f, -0.35f, -9.10f, 0.000f, 0.000f, 0.000f));
		PartDefinition p2 = p1.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(186, 0).addBox(-3.50f, -1.56f, -11.95f, 7f, 2f, 12f)
				.texOffs(96, 23).addBox(-1.50f, -2.46f, -11.35f, 3f, 1f, 1f)
				.texOffs(104, 23).addBox(-3.30f, 0.34f, -4.00f, 1f, 1f, 1f)
				.texOffs(108, 23).addBox(-3.30f, 0.34f, -6.80f, 1f, 1f, 1f)
				.texOffs(112, 23).addBox(-3.30f, 0.34f, -9.60f, 1f, 1f, 1f)
				.texOffs(116, 23).addBox(2.30f, 0.34f, -4.00f, 1f, 1f, 1f)
				.texOffs(120, 23).addBox(2.30f, 0.34f, -6.80f, 1f, 1f, 1f)
				.texOffs(124, 23).addBox(2.30f, 0.34f, -9.60f, 1f, 1f, 1f),
				PartPose.offsetAndRotation(0.00f, -0.84f, -5.60f, 0.000f, 0.000f, 0.000f));
		PartDefinition p3 = p0.addOrReplaceChild("t1", CubeListBuilder.create()
				.texOffs(256, 0).addBox(-3.50f, -2.00f, -0.15f, 7f, 4f, 8f)
				.texOffs(360, 0).addBox(-1.00f, -3.66f, 0.85f, 2f, 2f, 6f),
				PartPose.offsetAndRotation(0.00f, 0.00f, 9.10f, 0.000f, 0.000f, 0.000f));
		PartDefinition p4 = p3.addOrReplaceChild("t2", CubeListBuilder.create()
				.texOffs(286, 0).addBox(-2.50f, -1.50f, -0.50f, 5f, 3f, 8f)
				.texOffs(376, 0).addBox(-0.50f, -3.10f, 1.00f, 1f, 2f, 5f),
				PartPose.offsetAndRotation(0.00f, 0.00f, 7.70f, 0.000f, 0.000f, 0.000f));
		PartDefinition p5 = p4.addOrReplaceChild("t3", CubeListBuilder.create()
				.texOffs(340, 0).addBox(-1.00f, -1.00f, -0.50f, 2f, 2f, 8f),
				PartPose.offsetAndRotation(0.00f, 0.00f, 7.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p6 = p0.addOrReplaceChild("fl", CubeListBuilder.create()
				.texOffs(488, 0).addBox(-1.50f, -0.17f, -1.50f, 3f, 3f, 3f),
				PartPose.offsetAndRotation(-6.65f, 0.70f, -5.95f, 0.000f, 0.000f, 0.000f));
		PartDefinition p7 = p6.addOrReplaceChild("fl2", CubeListBuilder.create()
				.texOffs(500, 0).addBox(-1.50f, -0.17f, -1.50f, 3f, 3f, 3f)
				.texOffs(388, 0).addBox(-1.50f, 1.66f, -3.29f, 3f, 2f, 5f),
				PartPose.offsetAndRotation(0.00f, 2.66f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p8 = p0.addOrReplaceChild("fr", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-1.50f, -0.17f, -1.50f, 3f, 3f, 3f),
				PartPose.offsetAndRotation(6.65f, 0.70f, -5.95f, 0.000f, 0.000f, 0.000f));
		PartDefinition p9 = p8.addOrReplaceChild("fr2", CubeListBuilder.create()
				.texOffs(12, 23).addBox(-1.50f, -0.17f, -1.50f, 3f, 3f, 3f)
				.texOffs(404, 0).addBox(-1.50f, 1.66f, -3.29f, 3f, 2f, 5f),
				PartPose.offsetAndRotation(0.00f, 2.66f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p10 = p0.addOrReplaceChild("bl", CubeListBuilder.create()
				.texOffs(420, 0).addBox(-2.00f, -0.17f, -2.00f, 4f, 3f, 4f),
				PartPose.offsetAndRotation(-6.65f, 0.70f, 5.95f, 0.000f, 0.000f, 0.000f));
		PartDefinition p11 = p10.addOrReplaceChild("bl2", CubeListBuilder.create()
				.texOffs(24, 23).addBox(-1.50f, -0.17f, -1.50f, 3f, 3f, 3f)
				.texOffs(436, 0).addBox(-2.00f, 1.66f, -3.38f, 4f, 2f, 5f),
				PartPose.offsetAndRotation(0.00f, 2.66f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p12 = p0.addOrReplaceChild("br", CubeListBuilder.create()
				.texOffs(454, 0).addBox(-2.00f, -0.17f, -2.00f, 4f, 3f, 4f),
				PartPose.offsetAndRotation(6.65f, 0.70f, 5.95f, 0.000f, 0.000f, 0.000f));
		PartDefinition p13 = p12.addOrReplaceChild("br2", CubeListBuilder.create()
				.texOffs(36, 23).addBox(-1.50f, -0.17f, -1.50f, 3f, 3f, 3f)
				.texOffs(470, 0).addBox(-2.00f, 1.66f, -3.38f, 4f, 2f, 5f),
				PartPose.offsetAndRotation(0.00f, 2.66f, 0.00f, 0.000f, 0.000f, 0.000f));
		return LayerDefinition.create(mesh, 512, 32);
	}

	private static LayerDefinition create3() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p0 = root.addOrReplaceChild("s0", CubeListBuilder.create()
				.texOffs(200, 0).addBox(-1.00f, -1.00f, -5.40f, 2f, 2f, 6f),
				PartPose.offsetAndRotation(0.00f, 22.00f, 20.80f, 0.000f, 0.000f, 0.000f));
		PartDefinition p1 = p0.addOrReplaceChild("s1", CubeListBuilder.create()
				.texOffs(182, 0).addBox(-1.50f, -1.50f, -5.40f, 3f, 3f, 6f)
				.texOffs(216, 0).addBox(-1.00f, 1.10f, -4.90f, 2f, 1f, 5f),
				PartPose.offsetAndRotation(0.00f, 0.00f, -4.96f, 0.000f, 0.000f, 0.000f));
		PartDefinition p2 = p1.addOrReplaceChild("s2", CubeListBuilder.create()
				.texOffs(142, 0).addBox(-2.00f, -2.00f, -5.40f, 4f, 4f, 6f)
				.texOffs(230, 0).addBox(-1.00f, 1.10f, -4.90f, 2f, 1f, 5f),
				PartPose.offsetAndRotation(0.00f, 0.00f, -4.96f, 0.000f, 0.000f, 0.000f));
		PartDefinition p3 = p2.addOrReplaceChild("s3", CubeListBuilder.create()
				.texOffs(162, 0).addBox(-2.00f, -2.00f, -5.40f, 4f, 4f, 6f)
				.texOffs(244, 0).addBox(-1.00f, 1.10f, -4.90f, 2f, 1f, 5f),
				PartPose.offsetAndRotation(0.00f, 0.00f, -4.96f, 0.000f, 0.000f, 0.000f));
		PartDefinition p4 = p3.addOrReplaceChild("s4", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.50f, -2.50f, -5.40f, 5f, 5f, 6f)
				.texOffs(258, 0).addBox(-1.00f, 1.10f, -4.90f, 2f, 1f, 5f),
				PartPose.offsetAndRotation(0.00f, 0.00f, -4.96f, 0.000f, 0.000f, 0.000f));
		PartDefinition p5 = p4.addOrReplaceChild("s5", CubeListBuilder.create()
				.texOffs(22, 0).addBox(-2.50f, -2.50f, -5.40f, 5f, 5f, 6f)
				.texOffs(272, 0).addBox(-1.00f, 1.10f, -4.90f, 2f, 1f, 5f),
				PartPose.offsetAndRotation(0.00f, 0.00f, -4.96f, -0.500f, 0.000f, 0.000f));
		PartDefinition p6 = p5.addOrReplaceChild("s6", CubeListBuilder.create()
				.texOffs(44, 0).addBox(-2.50f, -2.50f, -5.40f, 5f, 5f, 6f)
				.texOffs(286, 0).addBox(-1.00f, 1.10f, -4.90f, 2f, 1f, 5f),
				PartPose.offsetAndRotation(0.00f, 0.00f, -4.96f, -0.500f, 0.000f, 0.000f));
		PartDefinition p7 = p6.addOrReplaceChild("s7", CubeListBuilder.create()
				.texOffs(66, 0).addBox(-2.50f, -2.50f, -5.40f, 5f, 5f, 6f)
				.texOffs(300, 0).addBox(-1.00f, 1.10f, -4.90f, 2f, 1f, 5f),
				PartPose.offsetAndRotation(0.00f, 0.00f, -4.96f, -0.500f, 0.000f, 0.000f));
		PartDefinition p8 = p7.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(88, 0).addBox(-7.00f, -5.00f, -0.50f, 14f, 10f, 1f)
				.texOffs(118, 0).addBox(-2.50f, -2.40f, -5.90f, 5f, 4f, 7f)
				.texOffs(342, 0).addBox(-2.10f, -2.10f, -6.42f, 1f, 1f, 1f)
				.texOffs(346, 0).addBox(1.10f, -2.10f, -6.42f, 1f, 1f, 1f),
				PartPose.offsetAndRotation(0.00f, 0.00f, -4.96f, 1.500f, 0.000f, 0.000f));
		PartDefinition p9 = p8.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(314, 0).addBox(-2.00f, -0.10f, -4.50f, 4f, 1f, 5f)
				.texOffs(332, 0).addBox(-0.50f, -0.50f, -8.00f, 1f, 1f, 4f),
				PartPose.offsetAndRotation(0.00f, 1.60f, -2.00f, 0.000f, 0.000f, 0.000f));
		return LayerDefinition.create(mesh, 512, 16);
	}

	private static LayerDefinition create4() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p0 = root.addOrReplaceChild("hip", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.50f, -5.00f, -10.50f, 11f, 10f, 21f)
				.texOffs(64, 0).addBox(-6.50f, -6.90f, -11.10f, 13f, 12f, 6f)
				.texOffs(0, 31).addBox(-6.00f, -5.90f, -3.50f, 12f, 1f, 7f),
				PartPose.offsetAndRotation(0.00f, 8.25f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p1 = p0.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(102, 0).addBox(-4.50f, -9.45f, -5.80f, 9f, 9f, 8f)
				.texOffs(136, 0).addBox(-6.50f, -11.85f, -1.55f, 13f, 12f, 4f)
				.texOffs(194, 0).addBox(-5.00f, -11.35f, -6.75f, 10f, 2f, 9f)
				.texOffs(174, 31).addBox(-4.50f, -0.60f, -4.65f, 9f, 3f, 3f)
				.texOffs(322, 31).addBox(-2.98f, -6.35f, -6.53f, 2f, 1f, 1f)
				.texOffs(328, 31).addBox(0.98f, -6.35f, -6.53f, 2f, 1f, 1f)
				.texOffs(314, 31).addBox(-1.50f, -4.60f, -6.98f, 3f, 2f, 1f),
				PartPose.offsetAndRotation(0.00f, -5.40f, -11.25f, 0.000f, 0.000f, 0.000f));
		PartDefinition p2 = p0.addOrReplaceChild("wL", CubeListBuilder.create()
				.texOffs(232, 0).addBox(-13.75f, -1.00f, -4.00f, 14f, 2f, 8f)
				.texOffs(198, 31).addBox(-10.40f, -0.50f, 2.45f, 10f, 1f, 5f),
				PartPose.offsetAndRotation(-5.85f, -4.95f, -2.70f, 0.000f, 0.000f, 0.350f));
		PartDefinition p3 = p2.addOrReplaceChild("wL2", CubeListBuilder.create()
				.texOffs(38, 31).addBox(-12.80f, -0.50f, -2.60f, 13f, 1f, 7f)
				.texOffs(228, 31).addBox(-9.90f, -0.50f, 2.90f, 9f, 1f, 5f),
				PartPose.offsetAndRotation(-13.50f, 0.00f, 0.00f, 0.000f, 0.000f, -0.500f));
		PartDefinition p4 = p0.addOrReplaceChild("wR", CubeListBuilder.create()
				.texOffs(276, 0).addBox(-0.25f, -1.00f, -4.00f, 14f, 2f, 8f)
				.texOffs(256, 31).addBox(0.40f, -0.50f, 2.45f, 10f, 1f, 5f),
				PartPose.offsetAndRotation(5.85f, -4.95f, -2.70f, 0.000f, 0.000f, -0.350f));
		PartDefinition p5 = p4.addOrReplaceChild("wR2", CubeListBuilder.create()
				.texOffs(78, 31).addBox(-0.20f, -0.50f, -2.60f, 13f, 1f, 7f)
				.texOffs(286, 31).addBox(0.90f, -0.50f, 2.90f, 9f, 1f, 5f),
				PartPose.offsetAndRotation(13.50f, 0.00f, 0.00f, 0.000f, 0.000f, 0.500f));
		PartDefinition p6 = p0.addOrReplaceChild("t1", CubeListBuilder.create()
				.texOffs(170, 0).addBox(-1.00f, -1.00f, -0.05f, 2f, 2f, 10f),
				PartPose.offsetAndRotation(0.00f, -2.70f, 10.35f, -0.500f, 0.000f, 0.000f));
		PartDefinition p7 = p6.addOrReplaceChild("t2", CubeListBuilder.create()
				.texOffs(320, 0).addBox(-1.00f, -1.00f, 0.05f, 2f, 2f, 8f)
				.texOffs(118, 31).addBox(-2.00f, -2.00f, 7.00f, 4f, 4f, 4f),
				PartPose.offsetAndRotation(0.00f, 0.00f, 9.90f, -0.700f, 0.000f, 0.000f));
		PartDefinition p8 = p0.addOrReplaceChild("fl", CubeListBuilder.create()
				.texOffs(340, 0).addBox(-2.00f, 0.06f, -2.00f, 4f, 6f, 4f),
				PartPose.offsetAndRotation(-4.95f, 2.70f, -8.10f, 0.000f, 0.000f, 0.000f));
		PartDefinition p9 = p8.addOrReplaceChild("fl2", CubeListBuilder.create()
				.texOffs(436, 0).addBox(-1.50f, 0.06f, -1.50f, 3f, 6f, 3f)
				.texOffs(134, 31).addBox(-2.00f, 5.12f, -4.01f, 4f, 2f, 6f),
				PartPose.offsetAndRotation(0.00f, 6.12f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p10 = p0.addOrReplaceChild("fr", CubeListBuilder.create()
				.texOffs(356, 0).addBox(-2.00f, 0.06f, -2.00f, 4f, 6f, 4f),
				PartPose.offsetAndRotation(4.95f, 2.70f, -8.10f, 0.000f, 0.000f, 0.000f));
		PartDefinition p11 = p10.addOrReplaceChild("fr2", CubeListBuilder.create()
				.texOffs(448, 0).addBox(-1.50f, 0.06f, -1.50f, 3f, 6f, 3f)
				.texOffs(154, 31).addBox(-2.00f, 5.12f, -4.01f, 4f, 2f, 6f),
				PartPose.offsetAndRotation(0.00f, 6.12f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p12 = p0.addOrReplaceChild("bl", CubeListBuilder.create()
				.texOffs(372, 0).addBox(-2.00f, 0.06f, -2.00f, 4f, 6f, 4f),
				PartPose.offsetAndRotation(-4.95f, 2.70f, 8.10f, 0.000f, 0.000f, 0.000f));
		PartDefinition p13 = p12.addOrReplaceChild("bl2", CubeListBuilder.create()
				.texOffs(388, 0).addBox(-2.00f, 0.06f, -2.00f, 4f, 6f, 4f)
				.texOffs(460, 0).addBox(-2.00f, 5.12f, -4.62f, 4f, 2f, 7f),
				PartPose.offsetAndRotation(0.00f, 6.12f, 0.00f, 0.000f, 0.000f, 0.000f));
		PartDefinition p14 = p0.addOrReplaceChild("br", CubeListBuilder.create()
				.texOffs(404, 0).addBox(-2.00f, 0.06f, -2.00f, 4f, 6f, 4f),
				PartPose.offsetAndRotation(4.95f, 2.70f, 8.10f, 0.000f, 0.000f, 0.000f));
		PartDefinition p15 = p14.addOrReplaceChild("br2", CubeListBuilder.create()
				.texOffs(420, 0).addBox(-2.00f, 0.06f, -2.00f, 4f, 6f, 4f)
				.texOffs(482, 0).addBox(-2.00f, 5.12f, -4.62f, 4f, 2f, 7f),
				PartPose.offsetAndRotation(0.00f, 6.12f, 0.00f, 0.000f, 0.000f, 0.000f));
		return LayerDefinition.create(mesh, 512, 64);
	}
}
