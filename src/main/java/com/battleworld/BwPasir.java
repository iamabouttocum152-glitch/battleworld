package com.battleworld;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Mob Bioma 4 (Lembah Sungai Pasir). */
public class BwPasir extends PathfinderMob {
	private static final EntityDataAccessor<Integer> MOVE = SynchedEntityData.defineId(BwPasir.class, EntityDataSerializers.INT);
	public int animStart;
	private int timer;
	private int cooldown = 30;
	private Vec3 aim = Vec3.ZERO;

	public BwPasir(EntityType<? extends BwPasir> type, Level level) {
		super(type, level);
	}

	public int move() {
		return entityData.get(MOVE);
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(MOVE, -1);
	}

	@Override
	public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
		super.onSyncedDataUpdated(data);
		if (MOVE.equals(data)) animStart = tickCount;
	}

	@Override
	protected void registerGoals() {
		goalSelector.addGoal(0, new FloatGoal(this));
		goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0, true) {
			@Override
			protected void checkAndPerformAttack(LivingEntity target) {
			}
		});
		goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
		goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8));
		targetSelector.addGoal(1, new HurtByTargetGoal(this));
		if (getType() == Battleworld.PENJAGA_BULAN) {
			targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, LivingEntity.class, 10, true, false,
					(e, lvl) -> e.getType().getCategory() == MobCategory.MONSTER));
		} else if (getType() != Battleworld.SINGA) {
			targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
		}
	}

	// jenis efek dan jarak tiap gerakan, urutannya sama dengan animasi di klien
	private String[] kinds() {
		if (getType() == Battleworld.PENJAGA_BULAN) return new String[] {"slash", "beam", "rain", "dash"};
		if (getType() == Battleworld.MUMI) return new String[] {"ribbon", "shot", "swarm"};
		if (getType() == Battleworld.BUAYA) return new String[] {"bite", "slash", "wave"};
		if (getType() == Battleworld.KOBRA) return new String[] {"venom", "breath", "spike"};
		return new String[] {"quake", "breath", "fall"};
	}

	private static double reach(String kind) {
		return switch (kind) {
			case "slash", "bite", "venom" -> 3.5;
			case "quake" -> 5;
			case "dash", "spike", "breath" -> 6;
			default -> 10;
		};
	}

	@Override
	protected void customServerAiStep(ServerLevel level) {
		super.customServerAiStep(level);
		LivingEntity target = getTarget();
		int move = move();
		if (move >= 0) {
			getNavigation().stop();
			if (target != null && target.isAlive()) {
				getLookControl().setLookAt(target);
				if (timer < 12) aim = target.position();
			}
			act(level, kinds()[move], ++timer);
			if (timer >= 40) {
				entityData.set(MOVE, -1);
				cooldown = 35;
			}
			return;
		}
		if (cooldown > 0) {
			cooldown--;
			return;
		}
		if (target == null || !target.isAlive() || !hasLineOfSight(target)) return;
		String[] k = kinds();
		int first = random.nextInt(k.length);
		for (int i = 0; i < k.length; i++) {
			int m = (first + i) % k.length;
			if (distanceTo(target) <= reach(k[m])) {
				timer = 0;
				aim = target.position();
				entityData.set(MOVE, m);
				return;
			}
		}
	}

	private int color() {
		if (getType() == Battleworld.PENJAGA_BULAN) return 0xbfe8ff;
		if (getType() == Battleworld.MUMI) return 0xd8cba8;
		if (getType() == Battleworld.BUAYA) return 0x5fc8e8;
		if (getType() == Battleworld.KOBRA) return 0xe8c070;
		return 0xffd860;
	}

	private void fx(ServerLevel level, ParticleOptions p, Vec3 at, int count, double spread) {
		level.sendParticles(p, at.x, at.y, at.z, count, spread, spread, spread, 0.01);
	}

	private void ring(ServerLevel level, ParticleOptions p, Vec3 c, double r) {
		for (int i = 0; i < 24; i++) {
			double a = i * Math.PI / 12;
			fx(level, p, c.add(Math.cos(a) * r, 0.15, Math.sin(a) * r), 1, 0.05);
		}
	}

	private void strike(ServerLevel level, String kind, Vec3 at, double radius, double power) {
		float base = (float) getAttributeValue(Attributes.ATTACK_DAMAGE);
		for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().move(at.subtract(position())).inflate(radius, 1.5, radius),
				x -> x != this && !(x instanceof BwPasir) && (x == getTarget() || x instanceof Player && getType() != Battleworld.PENJAGA_BULAN && getType() != Battleworld.SINGA))) {
			if (!e.hurtServer(level, damageSources().mobAttack(this), (float) (base * power))) continue;
			if (kind.equals("venom")) e.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0));
			if (kind.equals("ribbon")) e.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 1));
		}
	}

	private void act(ServerLevel level, String kind, int t) {
		ParticleOptions p = new DustParticleOptions(color(), 1.2f);
		Vec3 from = position().add(0, getBbHeight() * 0.7, 0);
		Vec3 to = aim.add(0, 1, 0);
		Vec3 dir = to.subtract(from).normalize();
		switch (kind) {
			case "slash", "bite", "venom", "quake" -> {
				if (t != 14) return;
				Vec3 at = position().add(dir.x * 2, 1, dir.z * 2);
				if (kind.equals("quake")) {
					for (int r = 1; r <= 4; r++) ring(level, p, position(), r);
					strike(level, kind, position(), 4, 1.2);
					return;
				}
				double yaw = Math.atan2(dir.z, dir.x);
				for (int i = -10; i <= 10; i++) {
					double a = yaw + i * 0.1;
					fx(level, p, position().add(Math.cos(a) * 2.4, 1 + i * 0.04, Math.sin(a) * 2.4), 2, 0.05);
				}
				fx(level, ParticleTypes.CRIT, at, 12, 0.3);
				strike(level, kind, at, 2, 1);
			}
			case "shot", "ribbon", "swarm", "wave", "spike" -> {
				if (t < 12 || t > 20) return;
				double u = (t - 12) / 8.0;
				Vec3 at = from.lerp(to, u);
				if (kind.equals("shot")) fx(level, ParticleTypes.END_ROD, at, 1, 0);
				else if (kind.equals("spike")) {
					Vec3 g = position().lerp(aim, u);
					for (int h = 0; h < 4; h++) fx(level, p, g.add(0, h * 0.3, 0), 3, 0.12 - h * 0.025);
				} else if (kind.equals("wave")) {
					fx(level, ParticleTypes.SPLASH, position().lerp(aim, u).add(0, 0.6, 0), 30, 0.6);
					fx(level, p, position().lerp(aim, u).add(0, 0.5, 0), 12, 0.5);
				} else if (kind.equals("ribbon")) {
					for (int i = 0; i < 4; i++) fx(level, p, at.add(Math.cos(u * 20 + i) * 0.4, Math.sin(u * 20 + i) * 0.4, 0), 1, 0);
				} else fx(level, ParticleTypes.HAPPY_VILLAGER, at, 8, 0.5);
				if (t == 20) strike(level, kind, to.add(0, -1, 0), 1.5, 1);
			}
			case "breath" -> {
				if (t < 12 || t > 22) return;
				double u = (t - 11) * 0.55;
				fx(level, p, from.add(dir.scale(u)), 8, u * 0.12);
				if (t == 18) strike(level, kind, to.add(0, -1, 0), 2, 1);
			}
			case "beam", "rain", "fall" -> {
				if (t == 8) ring(level, p, aim, 2);
				if (t < 10 || t > 18) return;
				double h = (18 - t) * 0.9;
				if (kind.equals("beam")) for (int i = 0; i < 8; i++) fx(level, ParticleTypes.END_ROD, aim.add(0, i * 0.8, 0), 1, 0.15);
				else if (kind.equals("rain")) for (int i = 0; i < 4; i++) fx(level, p, aim.add(random.nextDouble() * 4 - 2, h, random.nextDouble() * 4 - 2), 3, 0.08);
				else fx(level, p, aim.add(0, h + 1, 0), 30, 0.3);
				if (t == 18) {
					ring(level, p, aim, 2.5);
					strike(level, kind, aim, 2.5, 1.1);
				}
			}
			case "dash" -> {
				if (t == 12) setDeltaMovement(dir.x * 1.2, 0.25, dir.z * 1.2);
				if (t >= 12 && t <= 20) {
					fx(level, p, position().add(0, 1, 0), 10, 0.4);
					if (t % 4 == 0) strike(level, kind, position(), 2, 0.7);
				}
			}
			default -> {
			}
		}
	}
}
