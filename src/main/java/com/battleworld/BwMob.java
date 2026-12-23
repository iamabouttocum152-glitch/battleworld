package com.battleworld;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class BwMob extends PathfinderMob {
	enum Kind { AREA, SHOT, GUARD }

	record Move(Kind kind, int length, int hit, double range, ParticleOptions particle) { }

	private static final EntityDataAccessor<Integer> MOVE = SynchedEntityData.defineId(BwMob.class, EntityDataSerializers.INT);
	public final AnimationState[] anims = { new AnimationState(), new AnimationState(), new AnimationState() };
	private int timer;
	private int cooldown = 40;

	public BwMob(EntityType<? extends BwMob> type, Level level) {
		super(type, level);
	}

	private Move[] moves() {
		if (getType() == Battleworld.GERGASI) return new Move[] {
				new Move(Kind.AREA, 40, 21, 7, ParticleTypes.EXPLOSION),
				new Move(Kind.SHOT, 44, 38, 24, new DustParticleOptions(0x8a6a45, 2.0f)),
				new Move(Kind.GUARD, 56, 8, 0, new DustParticleOptions(0xff9d2e, 2.0f)) };
		if (getType() == Battleworld.KADAL) return new Move[] {
				new Move(Kind.SHOT, 32, 14, 10, new DustParticleOptions(0xb6ff2a, 2.0f)),
				new Move(Kind.AREA, 26, 12, 4, ParticleTypes.SWEEP_ATTACK),
				new Move(Kind.GUARD, 48, 10, 0, new DustParticleOptions(0x6fd12e, 2.0f)) };
		if (getType() == Battleworld.NGENGAT) return new Move[] {
				new Move(Kind.AREA, 44, 12, 6, new DustParticleOptions(0xe2c8ff, 2.0f)),
				new Move(Kind.SHOT, 44, 20, 8, ParticleTypes.CRIT),
				new Move(Kind.GUARD, 52, 8, 0, new DustParticleOptions(0xffffff, 2.0f)) };
		if (getType() == Battleworld.CACING) return new Move[] {
				new Move(Kind.AREA, 48, 25, 5, ParticleTypes.EXPLOSION),
				new Move(Kind.AREA, 40, 18, 4, new DustParticleOptions(0x8a6a45, 2.0f)),
				new Move(Kind.GUARD, 52, 10, 0, new DustParticleOptions(0x5a4631, 2.0f)) };
		if (getType() == Battleworld.PEMULUNG) return new Move[] {
				new Move(Kind.AREA, 26, 13, 4, ParticleTypes.CRIT),
				new Move(Kind.SHOT, 36, 32, 18, new DustParticleOptions(0xff9d2e, 2.0f)),
				new Move(Kind.GUARD, 48, 6, 0, new DustParticleOptions(0x6fd8ff, 2.0f)) };
		throw new IllegalStateException("mob tidak dikenal");
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(MOVE, -1);
	}

	@Override
	protected void registerGoals() {
		goalSelector.addGoal(0, new FloatGoal(this));
		goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0, true));
		goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
		goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8));
		targetSelector.addGoal(1, new HurtByTargetGoal(this));
		targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true) {
			@Override
			public boolean canUse() {
				return getType() != Battleworld.PEMULUNG && super.canUse();
			}
		});
	}

	@Override
	public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
		super.onSyncedDataUpdated(data);
		if (MOVE.equals(data)) {
			int move = entityData.get(MOVE);
			for (int i = 0; i < anims.length; i++) {
				if (i == move) anims[i].start(tickCount);
				else anims[i].stop();
			}
		}
	}

	@Override
	protected void customServerAiStep(ServerLevel level) {
		super.customServerAiStep(level);
		int current = entityData.get(MOVE);
		LivingEntity target = getTarget();
		if (current >= 0) {
			Move move = moves()[current];
			timer++;
			getNavigation().stop();
			if (move.kind() == Kind.GUARD) {
				if (timer % 4 == 0) level.sendParticles(move.particle(), getX(), getY() + getBbHeight() / 2, getZ(), 20, getBbWidth(), getBbHeight() / 2, getBbWidth(), 0);
			} else if (timer == move.hit()) {
				strike(level, move, target);
			}
			if (timer >= move.length()) {
				entityData.set(MOVE, -1);
				cooldown = 40;
			}
			return;
		}
		if (cooldown > 0) {
			cooldown--;
			return;
		}
		if (target == null || !target.isAlive()) return;
		double distance = distanceTo(target);
		int next = -1;
		if (getHealth() < getMaxHealth() / 2 && random.nextInt(4) == 0) {
			next = 2;
		} else {
			int first = random.nextInt(2);
			for (int i = 0; i < 2; i++) {
				int candidate = (first + i) % 2;
				if (distance <= moves()[candidate].range()) {
					next = candidate;
					break;
				}
			}
		}
		if (next >= 0) {
			timer = 0;
			entityData.set(MOVE, next);
		}
	}

	private void strike(ServerLevel level, Move move, LivingEntity target) {
		float damage = (float) getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
		if (move.kind() == Kind.AREA) {
			for (int ring = 1; ring <= 3; ring++) {
				double radius = move.range() * ring / 3;
				for (int i = 0; i < 16; i++) {
					double a = i * Math.PI / 8;
					level.sendParticles(move.particle(), getX() + Math.cos(a) * radius, getY() + 0.3, getZ() + Math.sin(a) * radius, 2, 0.2, 0.2, 0.2, 0);
				}
			}
			for (LivingEntity other : level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(move.range(), 2, move.range()))) {
				if (other != this && other.getType() != getType()) {
					other.hurtServer(level, damageSources().mobAttack(this), damage);
					other.push(0, 0.5, 0);
				}
			}
		} else if (target != null && distanceTo(target) <= move.range() + 4 && hasLineOfSight(target)) {
			for (int i = 1; i <= 20; i++) {
				double t = i / 20.0;
				level.sendParticles(move.particle(), getX() + (target.getX() - getX()) * t,
						getEyeY() + (target.getEyeY() - getEyeY()) * t + Math.sin(t * Math.PI),
						getZ() + (target.getZ() - getZ()) * t, 4, 0.15, 0.15, 0.15, 0);
			}
			target.hurtServer(level, damageSources().mobAttack(this), damage);
		}
	}

	@Override
	public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
		int move = entityData.get(MOVE);
		if (move >= 0 && moves()[move].kind() == Kind.GUARD) amount *= 0.25f;
		return super.hurtServer(level, source, amount);
	}
}
