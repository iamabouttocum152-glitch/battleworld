package com.battleworld;

import net.minecraft.core.Holder;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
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
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;

public class BwMob extends PathfinderMob {
	private static final EntityDataAccessor<Integer> MOVE = SynchedEntityData.defineId(BwMob.class, EntityDataSerializers.INT);
	public final AnimationState[] anims = { new AnimationState(), new AnimationState(), new AnimationState() };
	private int timer;
	private int cooldown = 40;
	private Vec3 shotFrom;
	private Vec3 shotTo;

	public BwMob(EntityType<? extends BwMob> type, Level level) {
		super(type, level);
		if (type == Battleworld.NGENGAT || type == Battleworld.BURUNG) setNoGravity(true);
	}

	// {lama animasi, tick kena} per gerakan
	private int[] timing(int move) {
		int[][] t;
		if (getType() == Battleworld.TIRAN) return new int[][] {{40, 19}, {40, 12}, {52, 6}}[move];
		if (getType() == Battleworld.ANJING) return new int[][] {{24, 12}, {40, 21}, {40, 12}}[move];
		if (getType() == Battleworld.BURUNG) return new int[][] {{48, 22}, {40, 16}, {52, 8}}[move];
		if (getType() == Battleworld.KALAJENGKING) return new int[][] {{32, 15}, {52, 40}, {52, 10}}[move];
		if (getType() == Battleworld.TABIB) return new int[][] {{32, 15}, {36, 19}, {44, 8}}[move];
		if (getType() == Battleworld.GERGASI) t = new int[][] {{40, 21}, {44, 27}, {56, 8}};
		else if (getType() == Battleworld.KADAL) t = new int[][] {{32, 14}, {26, 12}, {48, 10}};
		else if (getType() == Battleworld.NGENGAT) t = new int[][] {{44, 10}, {44, 20}, {52, 8}};
		else if (getType() == Battleworld.CACING) t = new int[][] {{48, 25}, {40, 18}, {52, 10}};
		else t = new int[][] {{26, 13}, {36, 20}, {48, 6}};
		return t[move];
	}

	// jarak pakai serangan 1 dan 2
	private double range(int move) {
		if (getType() == Battleworld.TIRAN) return move == 0 ? 8 : 6;
		if (getType() == Battleworld.ANJING) return move == 0 ? 2.5 : 8;
		if (getType() == Battleworld.BURUNG) return move == 0 ? 8 : 10;
		if (getType() == Battleworld.KALAJENGKING) return move == 0 ? 3 : 6;
		if (getType() == Battleworld.TABIB) return move == 0 ? 0 : 10;
		if (getType() == Battleworld.GERGASI) return move == 0 ? 7 : 24;
		if (getType() == Battleworld.KADAL) return move == 0 ? 12 : 4;
		if (getType() == Battleworld.NGENGAT) return move == 0 ? 6 : 4;
		if (getType() == Battleworld.CACING) return move == 0 ? 14 : 4;
		return move == 0 ? 4 : 18;
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(MOVE, -1);
	}

	@Override
	protected void registerGoals() {
		goalSelector.addGoal(0, new FloatGoal(this));
		if (getType() != Battleworld.NGENGAT && getType() != Battleworld.BURUNG) {
			goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0, true) {
				@Override
				protected void checkAndPerformAttack(LivingEntity target) {
					// serangan diatur oleh gerakan khusus
				}
			});
			goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
		}
		goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8));
		targetSelector.addGoal(1, new HurtByTargetGoal(this));
		targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true) {
			@Override
			public boolean canUse() {
				return getType() != Battleworld.PEMULUNG && getType() != Battleworld.TABIB && super.canUse();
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

	private void fly() {
		LivingEntity target = getTarget();
		Vec3 goal;
		if (target != null) {
			goal = target.position().add(0, 2, 0);
		} else {
			int ground = level().getHeight(Heightmap.Types.MOTION_BLOCKING, getBlockX(), getBlockZ());
			double a = tickCount / 60.0 + getId();
			goal = new Vec3(getX() + Math.cos(a) * 4, ground + 4 + Math.sin(a * 2), getZ() + Math.sin(a) * 4);
		}
		Vec3 pull = goal.subtract(position());
		if (pull.length() > 1.5) setDeltaMovement(getDeltaMovement().scale(0.85).add(pull.normalize().scale(0.045)));
		else setDeltaMovement(getDeltaMovement().scale(0.7));
		if (target != null) getLookControl().setLookAt(target);
	}

	@Override
	protected void customServerAiStep(ServerLevel level) {
		super.customServerAiStep(level);
		if (getType() == Battleworld.NGENGAT || getType() == Battleworld.BURUNG) fly();
		if (getType() == Battleworld.TABIB && entityData.get(MOVE) < 0 && cooldown == 0) {
			for (Player p : level.getEntitiesOfClass(Player.class, getBoundingBox().inflate(8))) {
				if (p.getHealth() < p.getMaxHealth()) {
					timer = 0;
					entityData.set(MOVE, 0);
				}
			}
		}
		int move = entityData.get(MOVE);
		LivingEntity target = getTarget();
		if (move >= 0) {
			timer++;
			getNavigation().stop();
			act(level, move, timer, timing(move)[1], target);
			if (timer >= timing(move)[0]) {
				entityData.set(MOVE, -1);
				cooldown = 50;
				shotTo = null;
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
				int c = (first + i) % 2;
				if (distance <= range(c)) {
					next = c;
					break;
				}
			}
		}
		if (next >= 0) {
			timer = 0;
			entityData.set(MOVE, next);
		}
	}

	private Vec3 rel(double side, double up, double forward) {
		double yaw = Math.toRadians(yBodyRot);
		return position().add(-Math.sin(yaw) * forward - Math.cos(yaw) * side, up, Math.cos(yaw) * forward - Math.sin(yaw) * side);
	}

	private static void fx(ServerLevel level, ParticleOptions p, Vec3 at, int count, double spread, double speed) {
		level.sendParticles(p, at.x, at.y, at.z, count, spread, spread, spread, speed);
	}

	private static void ring(ServerLevel level, ParticleOptions p, Vec3 center, double radius, int points) {
		for (int i = 0; i < points; i++) {
			double a = i * Math.PI * 2 / points;
			fx(level, p, center.add(Math.cos(a) * radius, 0, Math.sin(a) * radius), 2, 0.15, 0.02);
		}
	}

	private static ParticleOptions dust(int color, float size) {
		return new DustParticleOptions(color, size);
	}

	private static void effect(LivingEntity e, Holder<MobEffect> effect, int seconds, int level) {
		e.addEffect(new MobEffectInstance(effect, seconds * 20, level));
	}

	private java.util.List<LivingEntity> near(ServerLevel level, Vec3 at, double radius) {
		return level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().move(at.subtract(position())).inflate(radius, 2, radius),
				e -> e != this && !(e instanceof BwMob) && e.position().distanceTo(at) <= radius + 1);
	}

	private boolean hit(ServerLevel level, LivingEntity e, double multiplier) {
		float base = (float) getAttributeValue(Attributes.ATTACK_DAMAGE);
		return e.hurtServer(level, damageSources().mobAttack(this), (float) (base * multiplier));
	}

	// lintasan proyektil: mengembalikan true saat sampai
	private boolean shot(ServerLevel level, int t, int start, LivingEntity target, Vec3 from, ParticleOptions p, double arc, double size) {
		if (t == start && target != null) {
			shotFrom = from;
			shotTo = target.position().add(0, target.getBbHeight() / 2, 0);
		}
		if (shotTo == null || t < start || t > start + 10) return false;
		double k = (t - start) / 10.0;
		Vec3 at = shotFrom.lerp(shotTo, k).add(0, Math.sin(k * Math.PI) * arc, 0);
		fx(level, p, at, 14, size, 0.01);
		return t == start + 10;
	}

	private void act(ServerLevel level, int move, int t, int hit, LivingEntity target) {
		ParticleOptions dirt = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DIRT.defaultBlockState());
		ParticleOptions stone = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.MOSSY_COBBLESTONE.defaultBlockState());
		ParticleOptions gem = dust(0xff9d2e, 2.0f);
		ParticleOptions acid = dust(0x9dff2a, 1.8f);
		Vec3 feet = position().add(0, 0.2, 0);
		if (getType() == Battleworld.GERGASI) {
			if (move == 0) {
				if (t < hit) {
					fx(level, gem, rel(1.2, 3.6, 0.4), 4, 0.5, 0);
					fx(level, gem, rel(-1.2, 3.6, 0.4), 4, 0.5, 0);
				}
				if (t == hit) {
					fx(level, ParticleTypes.EXPLOSION_EMITTER, rel(0, 0.5, 1.5), 1, 0, 0);
					for (LivingEntity e : near(level, position(), 7)) {
						if (hit(level, e, 1.0)) {
							e.push(0, 0.6, 0);
							effect(e, MobEffects.SLOWNESS, 2, 1);
							effect(e, MobEffects.WEAKNESS, 2, 0);
						}
					}
				}
				if (t >= hit && t <= hit + 9 && (t - hit) % 3 == 0) {
					double r = 2 + (t - hit) * 0.6;
					ring(level, stone, feet, r, 24);
					ring(level, ParticleTypes.CLOUD, feet, r, 12);
				}
			} else if (move == 1) {
				if (t >= 10 && t < hit) fx(level, stone, rel(0, 1 + Math.min(3.5, (t - 10) * 0.35), 1), 30, 0.45, 0);
				if (shot(level, t, hit, target, rel(0, 4, 1), stone, 3, 0.4)) {
					fx(level, ParticleTypes.EXPLOSION, shotTo, 4, 1, 0);
					fx(level, dirt, shotTo, 90, 1.2, 0.2);
					for (LivingEntity e : near(level, shotTo, 3)) {
						if (hit(level, e, 0.75)) {
							effect(e, MobEffects.NAUSEA, 3, 0);
							effect(e, MobEffects.SLOWNESS, 2, 0);
						}
					}
				}
			} else {
				double a = t * 0.4;
				for (int i = 0; i < 4; i++) fx(level, gem, position().add(Math.cos(a + i * 1.57) * 2.2, 0.5 + (t % 20) * 0.17, Math.sin(a + i * 1.57) * 2.2), 3, 0.1, 0);
				if (t % 8 == 0) fx(level, ParticleTypes.END_ROD, position().add(0, 2, 0), 10, 1.2, 0.02);
			}
		} else if (getType() == Battleworld.KADAL) {
			Vec3 mouth = rel(0, 0.8, 1.2);
			if (move == 0) {
				if (t < hit) fx(level, acid, mouth, 4, 0.25, 0);
				if (shot(level, t, hit, target, mouth, acid, 1.5, 0.2)) {
					fx(level, ParticleTypes.ITEM_SLIME, shotTo, 30, 0.6, 0.1);
					ring(level, acid, shotTo.add(0, -0.6, 0), 1.2, 14);
					for (LivingEntity e : near(level, shotTo, 1.5)) {
						if (hit(level, e, 1.0)) effect(e, MobEffects.POISON, 3, 0);
					}
				}
			} else if (move == 1) {
				if (t >= 6 && t <= 16) {
					double a = Math.toRadians(yBodyRot) + (t - 11) * 0.55;
					Vec3 tip = position().add(Math.sin(a) * 2.5, 0.4, -Math.cos(a) * 2.5);
					fx(level, ParticleTypes.SWEEP_ATTACK, tip, 1, 0, 0);
					fx(level, dirt, tip, 8, 0.3, 0.1);
				}
				if (t == hit) {
					for (LivingEntity e : near(level, position(), 3.5)) {
						if (hit(level, e, 0.8)) {
							Vec3 away = e.position().subtract(position()).normalize();
							e.push(away.x * 1.2, 0.4, away.z * 1.2);
							effect(e, MobEffects.SLOWNESS, 2, 0);
						}
					}
				}
			} else if (t >= hit) {
				for (int i = 0; i < 10; i++) {
					double a = random.nextDouble() * Math.PI * 2, r = Math.sqrt(random.nextDouble()) * 4;
					fx(level, i % 3 == 0 ? ParticleTypes.ITEM_SLIME : acid, feet.add(Math.cos(a) * r, 0, Math.sin(a) * r), 1, 0.1, 0);
				}
				if (t % 10 == 0) {
					for (LivingEntity e : near(level, position(), 4)) {
						effect(e, MobEffects.POISON, 2, 0);
						effect(e, MobEffects.SLOWNESS, 2, 0);
					}
				}
			}
		} else if (getType() == Battleworld.NGENGAT) {
			if (move == 0 && t >= hit && t <= 36) {
				ParticleOptions powder = dust(0xd9b8ff, 1.2f);
				for (double side : new double[] {-2, -1, 1, 2}) fx(level, powder, rel(side, 0.9 - (t - hit) * 0.07, 0), 5, 0.6, 0);
				fx(level, ParticleTypes.WITCH, position(), 8, 2, 0);
				if (t % 10 == 0) {
					for (LivingEntity e : near(level, position().add(0, -1.5, 0), 4)) {
						effect(e, MobEffects.BLINDNESS, 2, 0);
						effect(e, MobEffects.POISON, 2, 0);
					}
				}
			} else if (move == 1) {
				if (t >= 12 && t <= hit && target != null) {
					Vec3 dive = target.position().add(0, 0.8, 0).subtract(position()).normalize().scale(0.55);
					setDeltaMovement(dive);
					fx(level, gem, rel(0, 0.5, -0.8), 6, 0.15, 0);
				}
				if (t == hit && target != null && distanceTo(target) < 3.5 && hit(level, target, 1.5)) {
					fx(level, ParticleTypes.CRIT, target.position().add(0, 1, 0), 25, 0.4, 0.3);
					effect(target, MobEffects.POISON, 4, 0);
					effect(target, MobEffects.HUNGER, 4, 0);
				}
			} else if (move == 2) {
				double a = t * 0.7;
				for (int i = 0; i < 3; i++) fx(level, ParticleTypes.END_ROD, position().add(Math.cos(a + i * 2.1) * 1.2, (t % 16) * 0.1, Math.sin(a + i * 2.1) * 1.2), 1, 0, 0);
				if (t == hit) effect(this, MobEffects.REGENERATION, 4, 1);
			}
		} else if (getType() == Battleworld.CACING) {
			if (move == 0) {
				if (t <= hit) fx(level, dirt, feet, 20, 0.6, 0.15);
				if (t == 18 && target != null) teleportTo(target.getX(), target.getY(), target.getZ());
				if (t == hit) {
					fx(level, ParticleTypes.EXPLOSION, feet, 3, 0.8, 0);
					fx(level, dirt, feet.add(0, 1, 0), 120, 0.9, 0.5);
					fx(level, stone, feet.add(0, 2, 0), 50, 0.7, 0.4);
					for (LivingEntity e : near(level, position(), 3)) {
						if (hit(level, e, 1.5)) {
							e.push(0, 0.9, 0);
							effect(e, MobEffects.LEVITATION, 1, 0);
						}
					}
				}
			} else if (move == 1) {
				if (t >= 8 && t <= 30) {
					double a = t * 0.6;
					fx(level, dirt, feet.add(Math.cos(a) * 2.5, 0, Math.sin(a) * 2.5), 12, 0.3, 0.1);
				}
				if (t == hit) {
					for (LivingEntity e : near(level, position(), 3.5)) {
						if (hit(level, e, 1.0)) effect(e, MobEffects.SLOWNESS, 2, 1);
					}
				}
			} else {
				if (t >= hit && t % 3 == 0) {
					for (int i = -5; i <= 5; i++) {
						double a = i * 0.28;
						for (double h = 0.3; h < Math.min(2.4, (t - hit) * 0.2); h += 0.7) fx(level, stone, rel(Math.sin(a) * 2.2, h, Math.cos(a) * 2.2), 4, 0.2, 0);
					}
				}
				if (t == hit) effect(this, MobEffects.REGENERATION, 5, 1);
			}
		} else if (getType() != Battleworld.PEMULUNG) {
			wasteland(level, move, t, hit, target);
		} else {
			if (move == 0) {
				if (t >= 6 && t <= hit) fx(level, gem, rel(-0.4, 2.4 - (t - 6) * 0.22, 0.3 + (t - 6) * 0.15), 6, 0.1, 0);
				if (t == hit && target != null && distanceTo(target) < 4 && hit(level, target, 1.0)) {
					fx(level, ParticleTypes.CRIT, target.position().add(0, 1, 0), 20, 0.3, 0.3);
					effect(target, MobEffects.WEAKNESS, 3, 0);
				}
			} else if (move == 1) {
				if (t < hit) fx(level, gem, rel(0.4, 2.2, -0.2), 4, 0.15, 0);
				if (shot(level, t, hit, target, rel(0.4, 2.2, 0.3), gem, 2, 0.12)) {
					fx(level, ParticleTypes.EXPLOSION, shotTo, 2, 0.5, 0);
					fx(level, gem, shotTo, 60, 1, 0.1);
					fx(level, ParticleTypes.LARGE_SMOKE, shotTo, 30, 0.8, 0.05);
					for (LivingEntity e : near(level, shotTo, 3)) {
						if (hit(level, e, 1.25)) {
							effect(e, MobEffects.SLOWNESS, 2, 0);
							effect(e, MobEffects.GLOWING, 6, 0);
						}
					}
				}
			} else {
				for (int i = -2; i <= 2; i++) {
					for (int y = 0; y < 3; y++) {
						if (t % 4 == 0) fx(level, dust(0x6fd8ff, 1.5f), rel(i * 0.4, 0.5 + y * 0.6, 1), 1, 0.05, 0);
					}
				}
				if (t == hit) {
					for (Player p : level.getEntitiesOfClass(Player.class, getBoundingBox().inflate(6))) effect(p, MobEffects.REGENERATION, 6, 0);
					fx(level, ParticleTypes.HEART, position().add(0, 2.4, 0), 6, 0.6, 0);
				}
			}
		}
	}

	private void area(ServerLevel level, Vec3 at, double radius, double damage, Holder<MobEffect> effect, int seconds) {
		for (LivingEntity e : near(level, at, radius)) {
			if (damage > 0) hit(level, e, damage);
			if (effect != null) effect(e, effect, seconds, 0);
		}
	}

	private void wasteland(ServerLevel level, int move, int t, int hit, LivingEntity target) {
		ParticleOptions rust = dust(0xff8a2a, 2.0f);
		ParticleOptions sand = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.SAND.defaultBlockState());
		Vec3 feet = position().add(0, 0.2, 0);
		if (getType() == Battleworld.TIRAN) {
			if (move == 0) {
				if (t >= 8 && t <= hit) fx(level, rust, rel(1, 2 + Math.sin(t * 0.5), (t - 8) * 0.5), 6, 0.15, 0);
				if (t == hit) {
					for (LivingEntity e : near(level, rel(0, 0, 4), 4)) {
						if (hit(level, e, 1.0)) {
							Vec3 pull = position().subtract(e.position()).normalize();
							e.push(pull.x, 0.3, pull.z);
						}
					}
					fx(level, sand, rel(0, 0.3, 4), 60, 1, 0.2);
				}
			} else if (move == 1) {
				if (t >= hit && t % 5 == 0) ring(level, rust, position().add(0, 2, 0), 1 + (t - hit) * 0.4, 24);
				if (t == hit) area(level, position(), 7, 0, MobEffects.WEAKNESS, 3);
			} else if (t % 3 == 0) {
				ring(level, ParticleTypes.CRIT, position().add(0, 0.5 + (t % 24) * 0.1, 0), 2, 10);
			}
		} else if (getType() == Battleworld.ANJING) {
			if (move == 0 && t == hit) {
				fx(level, dust(0xb0302a, 1.5f), rel(0, 0.8, 1.2), 25, 0.3, 0);
				area(level, rel(0, 0, 1.2), 1.5, 1.0, MobEffects.WITHER, 2);
			} else if (move == 1) {
				if (t == 9 && target != null) {
					Vec3 d = target.position().subtract(position()).normalize();
					setDeltaMovement(d.x * 0.9, 0.55, d.z * 0.9);
				}
				if (t >= 9 && t <= hit) fx(level, sand, feet, 6, 0.3, 0.1);
				if (t == hit) area(level, position(), 2, 1.2, null, 0);
			} else if (move == 2 && t == hit) {
				ring(level, rust, position().add(0, 1, 0), 3, 24);
				for (BwMob other : level.getEntitiesOfClass(BwMob.class, getBoundingBox().inflate(20), m -> m.getType() == getType())) {
					if (target != null) other.setTarget(target);
				}
			}
		} else if (getType() == Battleworld.BURUNG) {
			if (move == 0) {
				if (t >= 12 && t <= hit && target != null) {
					setDeltaMovement(target.position().add(0, 0.8, 0).subtract(position()).normalize().scale(0.6));
					fx(level, ParticleTypes.CLOUD, position(), 3, 0.4, 0);
				}
				if (t == hit) {
					fx(level, ParticleTypes.CRIT, position(), 30, 0.5, 0.4);
					area(level, position(), 2.5, 1.0, null, 0);
				}
			} else if (move == 1) {
				if (t >= 8 && t <= 28) fx(level, ParticleTypes.CRIT, position().add(0, -1.5, 0), 8, 1.2, 0.05);
				if (t == hit) area(level, position().add(0, -2, 0), 3, 0.5, MobEffects.SLOWNESS, 2);
			} else {
				if (t < 30) setDeltaMovement(getDeltaMovement().add(0, 0.04, 0));
				if (t % 4 == 0) fx(level, dust(0x8a8d94, 1.5f), position(), 8, 0.8, 0);
			}
		} else if (getType() == Battleworld.KALAJENGKING) {
			ParticleOptions venom = dust(0x9dff2a, 1.6f);
			if (move == 0) {
				if (t < hit) fx(level, venom, rel(0, 1.6, 0.4), 3, 0.1, 0);
				if (t == hit) {
					fx(level, venom, rel(0, 0.6, 1.3), 30, 0.4, 0);
					area(level, rel(0, 0, 1.3), 1.5, 1.0, MobEffects.POISON, 3);
				}
			} else if (move == 1) {
				if (t == 14) shotTo = rel(0, 0.2, -1.2);
				if (shotTo != null && t >= 14 && t < hit && t % 6 == 0) fx(level, dust(0xff3020, 2.0f), shotTo, 4, 0.1, 0);
				if (shotTo != null && t == hit) {
					fx(level, ParticleTypes.EXPLOSION, shotTo, 4, 0.8, 0);
					fx(level, rust, shotTo, 60, 1.2, 0);
					fx(level, ParticleTypes.LARGE_SMOKE, shotTo, 30, 0.8, 0.05);
					area(level, shotTo, 3, 2.0, null, 0);
				}
			} else {
				if (t % 3 == 0) fx(level, sand, feet, 20, 1, 0.1);
				if (t == 44) area(level, position(), 2.5, 1.0, null, 0);
			}
		} else {
			if (move == 0) {
				if (t >= 10) fx(level, dust(0xf2eee0, 1.3f), rel(0, 1.8, (t - 10) * 0.2), 6, 0.2, 0);
				if (t == hit) {
					for (Player p : level.getEntitiesOfClass(Player.class, getBoundingBox().inflate(8))) {
						effect(p, MobEffects.REGENERATION, 5, 0);
						fx(level, ParticleTypes.HEART, p.position().add(0, 2, 0), 5, 0.4, 0);
					}
				}
			} else if (move == 1) {
				if (shot(level, t, hit - 8, target, rel(-0.4, 1.8, 0.3), ParticleTypes.SMOKE, 1.5, 0.15)) {
					fx(level, ParticleTypes.CAMPFIRE_COSY_SMOKE, shotTo, 30, 1.2, 0.02);
					area(level, shotTo, 3, 0, MobEffects.BLINDNESS, 2);
				}
			} else {
				if (t < 20) fx(level, ParticleTypes.LARGE_SMOKE, position().add(0, 1, 0), 10, 0.6, 0.02);
				if (t == 14) {
					Vec3 back = rel(0, 0, -5);
					if (level.noCollision(this, getBoundingBox().move(back.subtract(position())))) teleportTo(back.x, back.y, back.z);
				}
			}
		}
	}

	@Override
	public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
		int move = entityData.get(MOVE);
		// cacing tidak bisa dipukul saat di bawah tanah
		if (getType() == Battleworld.CACING && move == 0 && timer >= 10 && timer < 24) return false;
		if (move == 2) {
			amount *= getType() == Battleworld.PEMULUNG ? 0.2f : 0.3f;
			// zirah kristal memantulkan luka ke penyerang jarak dekat
			if (getType() == Battleworld.GERGASI && source.getDirectEntity() instanceof LivingEntity attacker) {
				attacker.hurtServer(level, damageSources().thorns(this), 3);
			}
		}
		return super.hurtServer(level, source, amount);
	}

	@Override
	public boolean canBeAffected(MobEffectInstance instance) {
		if (instance.getEffect() == MobEffects.POISON) return false;
		if (getType() == Battleworld.GERGASI && instance.getEffect() == MobEffects.SLOWNESS) return false;
		return super.canBeAffected(instance);
	}

	@Override
	public boolean checkSpawnRules(LevelAccessor level, EntitySpawnReason reason) {
		if (reason != EntitySpawnReason.NATURAL && reason != EntitySpawnReason.CHUNK_GENERATION) return true;
		// hanya muncul di permukaan
		return getBlockY() >= level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, getBlockX(), getBlockZ()) - 1;
	}
}
