package com.battleworld;

import net.minecraft.core.registries.BuiltInRegistries;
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
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class BwMob extends PathfinderMob {
	private static final EntityDataAccessor<Integer> MOVE = SynchedEntityData.defineId(BwMob.class, EntityDataSerializers.INT);
	public final AnimationState[] anims = { new AnimationState(), new AnimationState(), new AnimationState() };
	private static final EntityDataAccessor<Integer> VARIANT = SynchedEntityData.defineId(BwMob.class, EntityDataSerializers.INT);
	private static final EntityDataAccessor<Integer> SHAKE = SynchedEntityData.defineId(BwMob.class, EntityDataSerializers.INT);
	private String owner = "";
	private boolean sitting;
	private boolean subdued;
	private int trust;
	private int timer;
	private final java.util.List<FallingBlockEntity> rocks = new java.util.ArrayList<>();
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
		if (getType() == Battleworld.KSATRIA) return new int[][] {{20, 10}, {30, 16}, {30, 10}}[move];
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
		if (getType() == Battleworld.KSATRIA) return 3;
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
		builder.define(VARIANT, -1);
		builder.define(SHAKE, 0);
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
				return !isGood() && super.canUse();
			}
		});
		// monster liar memburu NPC, NPC dan peliharaan melawan monster liar
		targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, BwMob.class, 10, true, false,
				(e, lvl) -> e instanceof BwMob other && (isGood() ? !other.isGood() && !other.subdued : other.isNpc()) && !isCivilian()));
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
		if (entityData.get(VARIANT) < 0) initVariant();
		ageProps();
		if (entityData.get(MOVE) != 1) clearRocks();
		if (isCivilian()) flee(level);
		if (entityData.get(SHAKE) > 0) entityData.set(SHAKE, entityData.get(SHAKE) - 1);
		if (!owner.isEmpty() && petStep(level)) return;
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
			flair(level, move, timer, timing(move)[1]);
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
				if (distance <= range(c) + target.getBbWidth() / 2) {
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
				e -> e != this && isFoe(e) && e.position().distanceTo(at) <= radius + 1);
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
		orb(level, p, at, 0.35 + size);
		fx(level, ParticleTypes.END_ROD, at, 2, 0.05, 0.01);
		return t == start + 10;
	}

	private void act(ServerLevel level, int move, int t, int hit, LivingEntity target) {
		ParticleOptions dirt = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DIRT.defaultBlockState());
		ParticleOptions stone = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.MOSSY_COBBLESTONE.defaultBlockState());
		ParticleOptions gem = dust(0xff9d2e, 2.0f);
		ParticleOptions acid = dust(0x9dff2a, 1.8f);
		Vec3 feet = position().add(0, 0.2, 0);
		if (getType() == Battleworld.KSATRIA) {
			if (t == hit && target != null && distanceTo(target) < 4) {
				fx(level, ParticleTypes.SWEEP_ATTACK, rel(0, 1.2, 1.4), 3, 0.5, 0);
				hit(level, target, move == 1 ? 1.5 : 1.0);
			}
		} else if (getType() == Battleworld.GERGASI) {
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
				for (BwMob other : level.getEntitiesOfClass(BwMob.class, getBoundingBox().inflate(20), m -> m.getType() == getType() && m.isGood() == isGood())) {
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
		if (!owner.isEmpty() && source.getEntity() != null && source.getEntity().getStringUUID().equals(owner)) return false;
		if (isBoss() && owner.isEmpty() && !subdued && source.getEntity() instanceof ServerPlayer player
				&& getHealth() - amount <= getMaxHealth() * 0.1f) {
			subdued = true;
			setHealth(getMaxHealth() * 0.1f);
			entityData.set(MOVE, -1);
			setTarget(null);
			setNoAi(true);
			setGlowingTag(true);
			player.sendSystemMessage(Component.literal("Monster takluk! Klik kanan tangan kosong = pelihara. Pukul lagi = bunuh."));
			return false;
		}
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

	public boolean isNpc() {
		return getType() == Battleworld.PEMULUNG || getType() == Battleworld.TABIB || getType() == Battleworld.KSATRIA;
	}

	public boolean isGood() {
		return isNpc() || !owner.isEmpty();
	}

	private boolean isBoss() {
		return getType() == Battleworld.GERGASI || getType() == Battleworld.TIRAN;
	}

	private boolean isFoe(LivingEntity e) {
		if (e instanceof BwMob other) return isGood() ? !other.isGood() && !other.subdued : other.isGood();
		return isGood() ? e instanceof Enemy : true;
	}

	public int variant() {
		return Math.max(0, entityData.get(VARIANT));
	}

	public int shake() {
		return entityData.get(SHAKE);
	}

	private String profession() {
		String[] names = getType() == Battleworld.PEMULUNG
				? new String[] {"Pemulung", "Penambang", "Penjaga", "Petani"}
				: new String[] {"Tabib", "Apoteker", "Koki", "Peneliti"};
		if (level().getBiome(blockPosition()).is(key("ibu_kota_takhta"))) {
			names = getType() == Battleworld.PEMULUNG
					? new String[] {"Pedagang", "Pandai Besi", "Penjaga Gerbang", "Petani"}
					: new String[] {"Dokter", "Apoteker", "Juru Masak", "Cendekiawan"};
		}
		return names[variant()];
	}

	private void initVariant() {
		setVariant(random.nextInt(4));
	}

	// profesi menentukan nama, kekuatan, dan penampilan
	public void setVariant(int v) {
		entityData.set(VARIANT, v);
		if (!isNpc()) return;
		setPersistenceRequired();
		if (getType() == Battleworld.KSATRIA) {
			setCustomName(Component.literal("Ksatria Takhta"));
			return;
		}
		if (getType() == Battleworld.PEMULUNG) {
			getAttribute(Attributes.MAX_HEALTH).setBaseValue(new double[] {20, 30, 50, 24}[v]);
			getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(new double[] {2, 4, 9, 2}[v]);
			getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(new double[] {0.3, 0.26, 0.3, 0.34}[v]);
			setHealth(getMaxHealth());
		}
		String home = "Penduduk Gurun Perang";
		if (level().getBiome(blockPosition()).is(key("ibu_kota_takhta"))) home = "Penduduk Takhta";
		else if (level().getBiome(blockPosition()).is(key("rimba_radiasi"))) home = "Penduduk Rimba";
		setCustomName(Component.literal(home + " (" + profession() + ")"));
	}

	private static net.minecraft.resources.ResourceKey<net.minecraft.world.level.biome.Biome> key(String name) {
		return net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BIOME, Battleworld.id(name));
	}

	// hanya Penjaga dan Ksatria yang bertarung
	private boolean isCivilian() {
		return getType() == Battleworld.TABIB || getType() == Battleworld.PEMULUNG && variant() != 2;
	}

	private void flee(ServerLevel level) {
		setTarget(null);
		if (tickCount % 10 != 0) return;
		for (BwMob m : level.getEntitiesOfClass(BwMob.class, getBoundingBox().inflate(10), m -> !m.isGood())) {
			Vec3 away = position().add(position().subtract(m.position()).normalize().scale(8));
			getNavigation().moveTo(away.x, away.y, away.z, 1.4);
			return;
		}
	}

	private final java.util.Map<FallingBlockEntity, Integer> temps = new java.util.HashMap<>();

	// blok sementara: tidak pernah menempel atau menjatuhkan barang
	private void prop(ServerLevel level, Vec3 at, Block block, Vec3 velocity, boolean gravity, int life) {
		BlockPos p = BlockPos.containing(at);
		if (!level.getBlockState(p).isAir()) return;
		FallingBlockEntity e = FallingBlockEntity.fall(level, p, block.defaultBlockState());
		e.disableDrop();
		e.setNoGravity(!gravity);
		e.setDeltaMovement(velocity);
		e.syncVelocity = true;
		temps.put(e, life);
	}

	private void ageProps() {
		temps.entrySet().removeIf(entry -> {
			entry.setValue(entry.getValue() - 1);
			if (entry.getValue() > 0) return false;
			entry.getKey().discard();
			return true;
		});
	}

	private void toss(ServerLevel level, Block block, LivingEntity target, Vec3 from, int count) {
		if (target == null) return;
		Vec3 d = target.position().subtract(from);
		for (int i = 0; i < count; i++) {
			prop(level, from.add(i % 2, i / 2, 0), block, new Vec3(d.x / 11.0, d.y / 11.0 + 0.3, d.z / 11.0), true, 14);
		}
	}

	private void props(ServerLevel level, int move, int t, int hit) {
		LivingEntity target = getTarget();
		EntityType<?> type = getType();
		Vec3 head = position().add(0, getBbHeight() + 1, 0);
		if (type == Battleworld.CACING && move == 2 && t == hit) {
			// dinding tanah setinggi 3 blok di depan
			for (int i = -3; i <= 3; i++)
				for (int h = 0; h < 3; h++) prop(level, rel(i, h + 0.2, 3 - Math.abs(i) / 3.0), Blocks.COARSE_DIRT, Vec3.ZERO, false, 40 - h * 2);
		} else if (type == Battleworld.GERGASI && move == 2 && t == hit) {
			for (int i = 0; i < 8; i++)
				for (int h = 0; h < 2; h++) prop(level, position().add(Math.cos(i * 0.785) * 2.5, h, Math.sin(i * 0.785) * 2.5), Blocks.STAINED_GLASS.pick(net.minecraft.world.item.DyeColor.ORANGE), Vec3.ZERO, false, 45);
		} else if (type == Battleworld.TIRAN) {
			if (move == 0 && t >= 8 && t <= hit) prop(level, rel(1, 1.5, (t - 8) * 0.6), Blocks.IRON_BARS, Vec3.ZERO, false, 4);
			if (move == 2 && t == hit) for (int i = -2; i <= 2; i++) prop(level, rel(i, 1, 2), Blocks.IRON_BLOCK, Vec3.ZERO, false, 45);
		} else if (type == Battleworld.BURUNG && move == 1 && t >= 8 && t <= 28 && t % 4 == 0) {
			prop(level, position().add(random.nextDouble() * 4 - 2, -1, random.nextDouble() * 4 - 2), Blocks.POINTED_DRIPSTONE, new Vec3(0, -0.4, 0), true, 20);
		} else if (type == Battleworld.KALAJENGKING && move == 1 && t == 14) {
			// pasang ranjau sungguhan di belakang ekor
			BlockPos spot = BlockPos.containing(rel(0, 0.2, -1.5));
			if (level.getBlockState(spot).isAir() && !level.getBlockState(spot.below()).isAir()) {
				level.setBlockAndUpdate(spot, BuiltInRegistries.BLOCK.getValue(Battleworld.id("ranjau")).defaultBlockState());
			}
		} else if (type == Battleworld.PEMULUNG && move == 1 && t == hit - 10) {
			toss(level, Blocks.SHROOMLIGHT, target, head, 1);
		} else if (type == Battleworld.TABIB && move == 1 && t == hit - 8) {
			toss(level, Blocks.WOOL.pick(net.minecraft.world.item.DyeColor.GRAY), target, head, 1);
		} else if (type == Battleworld.KADAL && move == 0 && t == hit) {
			toss(level, Blocks.SLIME_BLOCK, target, rel(0, 1, 1.5), 1);
		}
	}

	private void clearRocks() {
		rocks.forEach(e -> e.discard());
		rocks.clear();
	}

	@Override
	public void remove(net.minecraft.world.entity.Entity.RemovalReason reason) {
		clearRocks();
		temps.keySet().forEach(e -> e.discard());
		temps.clear();
		super.remove(reason);
	}

	// blok permukaan terlempar ke atas lalu jatuh kembali ke tempatnya
	private void erupt(ServerLevel level, double radius, int count, double power) {
		for (int i = 0; i < count; i++) {
			double a = i * Math.PI * 2 / count + radius;
			BlockPos p = BlockPos.containing(getX() + Math.cos(a) * radius, getY() - 0.5, getZ() + Math.sin(a) * radius);
			BlockState s = level.getBlockState(p);
			if (s.isAir() || s.hasBlockEntity() || !s.getFluidState().isEmpty() || !level.getBlockState(p.above()).isAir()
					|| s.getDestroySpeed(level, p) < 0) continue;
			FallingBlockEntity block = FallingBlockEntity.fall(level, p, s);
			block.setDeltaMovement(0, power, 0);
			block.syncVelocity = true;
		}
	}

	// bongkah batu yang terlihat: diangkat di atas kepala lalu dilempar
	private void boulder(ServerLevel level, int t, int hit, LivingEntity target) {
		if (t == 12) {
			BlockPos top = BlockPos.containing(getX(), getY() + getBbHeight() + 1.5, getZ());
			for (BlockPos p : new BlockPos[] {top, top.above(), top.east(), top.west(), top.north(), top.south()}) {
				if (!level.getBlockState(p).isAir()) continue;
				FallingBlockEntity rock = FallingBlockEntity.fall(level, p, Blocks.MOSSY_COBBLESTONE.defaultBlockState());
				rock.disableDrop();
				rock.setNoGravity(true);
				rocks.add(rock);
			}
		}
		if (t == hit && target != null) {
			Vec3 from = position().add(0, getBbHeight() + 1.5, 0);
			Vec3 d = target.position().subtract(from);
			for (FallingBlockEntity rock : rocks) {
				rock.setNoGravity(false);
				rock.setDeltaMovement(d.x / 9.0, d.y / 10.0 + 0.2, d.z / 9.0);
				rock.syncVelocity = true;
			}
		}
		if (t == hit + 10) {
			rocks.forEach(e -> e.discard());
			rocks.clear();
		}
	}

	// barang dagangan tiap profesi, dibayar 1 emerald
	private ItemStack trade() {
		int v = variant();
		if (getType() == Battleworld.PEMULUNG) {
			return new ItemStack(new Item[] {Items.IRON_INGOT, Items.GOLD_INGOT, Items.ARROW, Items.BREAD}[v], v >= 2 ? 6 : 2);
		}
		return new ItemStack(new Item[] {Items.GOLDEN_CARROT, Items.GLISTERING_MELON_SLICE, Items.COOKED_BEEF, Items.GLOWSTONE_DUST}[v], 3);
	}

	private Item food() {
		if (getType() == Battleworld.ANJING) return Items.BONE;
		if (getType() == Battleworld.KADAL) return Items.ROTTEN_FLESH;
		if (getType() == Battleworld.NGENGAT) return Items.HONEY_BOTTLE;
		if (getType() == Battleworld.BURUNG) return Items.BEEF;
		if (getType() == Battleworld.KALAJENGKING) return Items.SPIDER_EYE;
		if (getType() == Battleworld.CACING) return Items.PORKCHOP;
		return null;
	}

	private void tame(ServerLevel level, ServerPlayer player) {
		owner = player.getStringUUID();
		subdued = false;
		setNoAi(false);
		setGlowingTag(false);
		setTarget(null);
		entityData.set(MOVE, -1);
		setHealth(getMaxHealth());
		setPersistenceRequired();
		setCustomName(Component.literal("Peliharaan " + player.getName().getString()));
		fx(level, ParticleTypes.HEART, position().add(0, getBbHeight(), 0), 20, 0.8, 0);
		player.sendSystemMessage(Component.literal("Berhasil dijinakkan! Jongkok + klik kanan = duduk/ikut."));
	}

	@Override
	protected InteractionResult mobInteract(Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		boolean feed = food() != null && stack.is(food());
		boolean buy = isNpc() && stack.is(Items.EMERALD);
		if (hand != InteractionHand.MAIN_HAND) return super.mobInteract(player, hand);
		if (!(level() instanceof ServerLevel level) || !(player instanceof ServerPlayer sp)) {
			return feed || buy ? InteractionResult.SUCCESS : super.mobInteract(player, hand);
		}
		if (buy) {
			stack.consume(1, player);
			spawnAtLocation(level, trade());
			if (getType() == Battleworld.TABIB && variant() == 0) {
				player.heal(player.getMaxHealth());
				player.removeEffect(MobEffects.POISON);
			}
			fx(level, ParticleTypes.HAPPY_VILLAGER, position().add(0, 2, 0), 10, 0.5, 0);
			return InteractionResult.SUCCESS;
		}
		if (!owner.isEmpty()) {
			if (!player.getStringUUID().equals(owner)) return InteractionResult.PASS;
			if (feed) {
				stack.consume(1, player);
				heal(8);
				fx(level, ParticleTypes.HEART, position().add(0, getBbHeight(), 0), 5, 0.5, 0);
			} else if (player.isShiftKeyDown()) {
				sitting = !sitting;
				getNavigation().stop();
				sp.sendSystemMessage(Component.literal(sitting ? "Peliharaan menunggu." : "Peliharaan mengikuti."));
			}
			return InteractionResult.SUCCESS;
		}
		if (subdued && stack.isEmpty()) {
			tame(level, sp);
			return InteractionResult.SUCCESS;
		}
		if (feed) {
			stack.consume(1, player);
			trust++;
			setTarget(null);
			cooldown = 100;
			if (trust >= 3 && (trust >= 6 || random.nextInt(3) == 0)) tame(level, sp);
			else fx(level, ParticleTypes.SMOKE, position().add(0, getBbHeight(), 0), 12, 0.4, 0.01);
			return InteractionResult.SUCCESS;
		}
		return super.mobInteract(player, hand);
	}

	// perilaku peliharaan; true berarti lewati AI serangan
	private boolean petStep(ServerLevel level) {
		Player boss = level.getPlayerByUUID(java.util.UUID.fromString(owner));
		LivingEntity target = getTarget();
		if (target instanceof Player || (target instanceof BwMob m && m.isGood())) setTarget(null);
		if (sitting) {
			getNavigation().stop();
			setTarget(null);
			setDeltaMovement(getDeltaMovement().scale(0.5));
			entityData.set(MOVE, -1);
			return true;
		}
		if (boss == null) return false;
		LivingEntity foe = boss.getLastHurtMob() != null ? boss.getLastHurtMob() : boss.getLastHurtByMob();
		if (getTarget() == null && foe != null && foe.isAlive() && foe != this && !(foe instanceof BwMob m && m.isGood())) setTarget(foe);
		double far = distanceTo(boss);
		if (far > 24) teleportTo(boss.getX(), boss.getY(), boss.getZ());
		else if (getTarget() == null && far > 5) {
			getNavigation().moveTo(boss, 1.15);
			if (getType() == Battleworld.NGENGAT || getType() == Battleworld.BURUNG) {
				setDeltaMovement(boss.position().add(0, 2, 0).subtract(position()).normalize().scale(0.3));
				return true;
			}
		}
		return false;
	}

	@Override
	protected void addAdditionalSaveData(ValueOutput out) {
		super.addAdditionalSaveData(out);
		out.putString("BwOwner", owner);
		out.putBoolean("BwSit", sitting);
		out.putBoolean("BwSubdued", subdued);
		out.putInt("BwVariant", entityData.get(VARIANT));
	}

	@Override
	protected void readAdditionalSaveData(ValueInput in) {
		super.readAdditionalSaveData(in);
		owner = in.getStringOr("BwOwner", "");
		sitting = in.getBooleanOr("BwSit", false);
		subdued = in.getBooleanOr("BwSubdued", false);
		entityData.set(VARIANT, in.getIntOr("BwVariant", -1));
	}

	private static void orb(ServerLevel level, ParticleOptions p, Vec3 c, double r) {
		for (int i = 0; i < 18; i++) {
			double y = 1 - (i + 0.5) / 9.0, q = Math.sqrt(1 - y * y), a = i * 2.4;
			fx(level, p, c.add(Math.cos(a) * q * r, y * r, Math.sin(a) * q * r), 1, 0.02, 0);
		}
		fx(level, p, c, 6, r * 0.3, 0);
	}

	private int color() {
		if (getType() == Battleworld.GERGASI) return 0xff9d2e;
		if (getType() == Battleworld.TIRAN) return 0xff5a1f;
		if (getType() == Battleworld.NGENGAT) return 0xc58bff;
		if (getType() == Battleworld.BURUNG) return 0xb9c2d0;
		if (getType() == Battleworld.ANJING) return 0xd0352a;
		if (getType() == Battleworld.CACING) return 0xb08050;
		if (getType() == Battleworld.TABIB) return 0x7dffb0;
		if (getType() == Battleworld.PEMULUNG) return 0x6fd8ff;
		return 0x9dff2a;
	}

	// efek bersama: kumpul energi, ledakan benturan, gelombang tanah, kubah pertahanan
	private void flair(ServerLevel level, int move, int t, int hit) {
		props(level, move, t, hit);
		if (getType() == Battleworld.GERGASI && move == 1) boulder(level, t, hit, getTarget());
		boolean smash = getType() == Battleworld.GERGASI && move == 0;
		if (smash && t >= hit && t <= hit + 9 && (t - hit) % 3 == 0) erupt(level, 2 + (t - hit) * 0.7, 14, 0.45);
		if (t == hit && move < 2 && (getType() == Battleworld.TIRAN || getType() == Battleworld.CACING)) erupt(level, 2.5, 12, 0.5);
		ParticleOptions c = dust(color(), 1.6f);
		double size = getBbWidth();
		if (move == 2) {
			if (t % 5 == 0) orb(level, c, position().add(0, getBbHeight() / 2, 0), size + 0.6);
			return;
		}
		if (t < hit && t % 3 == 0) orb(level, c, rel(0, getBbHeight() * 0.7, size * 0.8), 0.15 + 0.5 * t / hit);
		boolean ground = !isNoGravity() && !isNpc();
		if (t == hit) {
			fx(level, ParticleTypes.EXPLOSION, rel(0, 0.6, size), 1, 0, 0);
			orb(level, c, rel(0, 0.8, size + 0.4), 1.0);
			if (isBoss() || getType() == Battleworld.CACING) entityData.set(SHAKE, 10);
		}
		if (ground && t >= hit && t <= hit + 8 && t % 2 == 0) {
			BlockParticleOption soil = new BlockParticleOption(ParticleTypes.BLOCK, level.getBlockState(blockPosition().below()));
			double r = 1 + (t - hit) * (isBoss() ? 0.8 : 0.4);
			ring(level, soil, position().add(0, 0.15, 0), r, isBoss() ? 32 : 16);
			ring(level, c, position().add(0, 0.3, 0), r * 0.8, 12);
		}
	}
}
