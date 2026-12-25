package com.battleworld.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Satu kelas untuk lima mob Bioma 4; tulang dan pose ada di PasirData. */
public class PasirModel extends EntityModel<PasirState> {
	private final int mob;
	private final ModelPart[] bones;

	public PasirModel(ModelPart root, int mob) {
		super(root);
		this.mob = mob;
		String[] names = PasirData.BONES[mob];
		bones = new ModelPart[names.length];
		for (int i = 0; i < names.length; i++) {
			int parent = PasirData.PARENTS[mob][i];
			bones[i] = (parent < 0 ? root : bones[parent]).getChild(names[i]);
		}
	}

	private void add(String name, float rx, float ry, float rz, float px, float py, float pz) {
		String[] names = PasirData.BONES[mob];
		for (int i = 0; i < names.length; i++) {
			if (!names[i].equals(name)) continue;
			float k = PasirData.SCALE[mob];
			bones[i].xRot += rx;
			bones[i].yRot -= ry;
			bones[i].zRot -= rz;
			bones[i].x += px * k;
			bones[i].y -= py * k;
			bones[i].z -= pz * k;
		}
	}

	private void rot(String name, float rx, float ry, float rz) {
		add(name, rx, ry, rz, 0, 0, 0);
	}

	private static float ease(float x) {
		x = Mth.clamp(x, 0, 1);
		return x * x * (3 - 2 * x);
	}

	private void pose(String data, float q) {
		for (String part : data.split(";")) {
			if (part.isEmpty()) continue;
			String[] kv = part.split(":");
			String[] v = kv[1].split(",");
			float[] f = new float[6];
			for (int i = 0; i < v.length; i++) f[i] = Float.parseFloat(v[i]) * q;
			add(kv[0], f[0], f[1], f[2], f[3], f[4], f[5]);
		}
	}

	@Override
	public void setupAnim(PasirState state) {
		super.setupAnim(state);
		float now = state.ageInTicks / 20f;
		float walk = Math.min(1f, state.walkAnimationSpeed * 1.5f);
		float ph = state.walkAnimationPos * 0.7f;
		float br = Mth.sin(now * 2.2f);
		String[] legs = PasirData.LEGS[mob];
		if (legs.length > 0) add("hip", 0, 0, 0, 0, Math.abs(Mth.sin(ph)) * 0.18f * walk + br * 0.03f, 0);
		for (int i = 0; i < legs.length; i++) {
			float p = ph + (legs.length == 2 ? i * Mth.PI : (i < 2 ? 0 : Mth.PI));
			rot(legs[i], Mth.sin(p) * 0.7f * walk, 0, 0);
			rot(legs[i] + "2", Math.max(0, Mth.cos(p)) * walk, 0, 0);
		}
		if (mob < 2) {
			for (int i = 0; i < 2; i++) {
				String arm = i == 0 ? "armL" : "armR";
				rot(arm, Mth.sin(ph + (i == 0 ? Mth.PI : 0)) * 0.6f * walk, 0, (i == 0 ? -1 : 1) * (0.07f + br * 0.03f));
				rot(arm + "2", -0.25f - 0.3f * walk, 0, 0);
			}
		}
		if (mob == 1) {
			rot("chest", 0.3f, 0, 0);
			rot("head", -0.2f, 0, Mth.sin(now * 1.3f) * 0.2f);
			rot("armL", -0.8f, 0, 0);
		}
		if (mob == 0) rot("cape", 0.15f + walk * 0.6f + br * 0.08f, 0, 0);
		if (mob == 4) {
			float f = Mth.sin(now * 2.5f) * 0.15f;
			rot("wL", 0, 0, -f);
			rot("wR", 0, 0, f);
		}
		for (int i = 0; i < PasirData.TAIL[mob].length; i++) rot(PasirData.TAIL[mob][i], 0, Mth.sin(now * 2 + ph * 0.6f - i) * 0.3f, 0);
		if (mob == 3) for (int i = 0; i < 5; i++) rot("s" + i, 0, Mth.sin(ph * 1.4f + now * 1.2f - i * 1.3f) * (0.22f + 0.2f * walk), 0);
		if (state.move >= 0 && state.move < PasirData.MOVES[mob].length) {
			float t = state.time;
			float w = ease(t / 0.55f) * (1 - ease((t - 0.55f) / 0.14f));
			float s = ease((t - 0.55f) / 0.14f) * (1 - ease((t - 1.5f) / 0.5f));
			pose(PasirData.MOVES[mob][state.move][0], w);
			pose(PasirData.MOVES[mob][state.move][1], s);
		}
	}
}
