package com.battleworld;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class BwWarga extends PathfinderMob {
	public static EntityType<BwWarga> KSATRIA;
	public static EntityType<BwWarga> PENJAGA;
	public static EntityType<BwWarga> PANDAI;
	public static EntityType<BwWarga> PEDAGANG;
	public static EntityType<BwWarga> DOKTER;
	public static EntityType<BwWarga> ILMUWAN;
	public static EntityType<BwWarga> KOKI;
	public static EntityType<BwWarga> CENDEKIA;
	public static EntityType<BwWarga> WARGA;
	public static EntityType<BwWarga> WARGI;
	public static EntityType<BwWarga> ANAK;

	private static final EntityDataAccessor<Integer> MOVE = SynchedEntityData.defineId(BwWarga.class, EntityDataSerializers.INT);
	public final AnimationState[] anims = { new AnimationState(), new AnimationState(), new AnimationState(), new AnimationState() };
	private int timer;
	private int cooldown = 40;

	public BwWarga(EntityType<? extends BwWarga> type, Level level) {
		super(type, level);
	}

	public static void register() {
		KSATRIA = make("ksatria");
		PENJAGA = make("penjaga");
		PANDAI = make("pandai");
		PEDAGANG = make("pedagang");
		DOKTER = make("dokter");
		ILMUWAN = make("ilmuwan");
		KOKI = make("koki");
		CENDEKIA = make("cendekia");
		WARGA = make("warga");
		WARGI = make("wargi");
		ANAK = make("anak");
	}

	private static EntityType<BwWarga> make(String job) {
		ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, Battleworld.id("warga_" + job));
		EntityType<BwWarga> type = Registry.register(BuiltInRegistries.ENTITY_TYPE, key,
				EntityType.Builder.<BwWarga>of(BwWarga::new, MobCategory.CREATURE).sized(0.6f, 1.95f).build(key));
		FabricDefaultAttributeRegistry.register(type, BwWarga.createMobAttributes()
				.add(Attributes.MAX_HEALTH, 40).add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.FOLLOW_RANGE, 24));
		return type;
	}

	public static EntityType<BwWarga> byJob(String job) {
		return switch (job) {
			case "ksatria" -> KSATRIA;
			case "penjaga" -> PENJAGA;
			case "pandai" -> PANDAI;
			case "pedagang" -> PEDAGANG;
			case "dokter" -> DOKTER;
			case "ilmuwan" -> ILMUWAN;
			case "koki" -> KOKI;
			case "cendekia" -> CENDEKIA;
			case "warga" -> WARGA;
			case "wargi" -> WARGI;
			case "anak" -> ANAK;
			default -> WARGA;
		};
	}

	private boolean fighter() {
		return getType() == KSATRIA || getType() == PENJAGA;
	}

	private int moveCount() {
		return getType() == KSATRIA || getType() == PENJAGA ? 4 : getType() == PANDAI || getType() == PEDAGANG || getType() == DOKTER
				|| getType() == ILMUWAN || getType() == KOKI || getType() == CENDEKIA || getType() == WARGA || getType() == WARGI
				|| getType() == ANAK ? 3 : 1;
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(MOVE, -1);
	}

	@Override
	protected void registerGoals() {
		goalSelector.addGoal(0, new FloatGoal(this));
		goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.7));
		goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6));
		targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Monster.class, true) {
			@Override
			public boolean canUse() {
				return fighter() && super.canUse();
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
		int move = entityData.get(MOVE);
		LivingEntity target = getTarget();
		if (move >= 0) {
			getNavigation().stop();
			effects(level, move, ++timer, target);
			if (timer >= 64) {
				entityData.set(MOVE, -1);
				cooldown = fighter() && target != null ? 10 : 80 + random.nextInt(120);
			}
			return;
		}
		if (target != null && distanceTo(target) > 10) getNavigation().moveTo(target, 1.1);
		if (cooldown-- > 0) return;
		int next = target != null ? random.nextInt(3) : random.nextInt(moveCount());
		// warga santai tidak memamerkan jurus bila tidak ada musuh
		if (getType() == KSATRIA && target == null) next = 3;
		if (getType() == PENJAGA && target == null) next = 3;
		timer = 0;
		entityData.set(MOVE, next);
	}

	private Vec3 rel(double side, double up, double forward) {
		double yaw = Math.toRadians(yBodyRot);
		return position().add(-Math.sin(yaw) * forward - Math.cos(yaw) * side, up, Math.cos(yaw) * forward - Math.sin(yaw) * side);
	}

	private static void fx(ServerLevel level, ParticleOptions p, Vec3 at, int count, double spread, double speed) {
		level.sendParticles(p, at.x, at.y, at.z, count, spread, spread, spread, speed);
	}

	private void line(ServerLevel level, ParticleOptions p, Vec3 from, Vec3 to, double jitter) {
		for (int i = 0; i <= 24; i++) fx(level, p, from.lerp(to, i / 24.0), 1, jitter, 0);
	}

	private void damage(ServerLevel level, LivingEntity target, float amount) {
		if (target != null && distanceTo(target) < 16) target.hurtServer(level, damageSources().mobAttack(this), amount);
	}

	private void ring(ServerLevel level, ParticleOptions p, double radius, double up) {
		for (int i = 0; i < 24; i++) fx(level, p, position().add(Math.cos(i * Math.PI / 12) * radius, up, Math.sin(i * Math.PI / 12) * radius), 1, 0.05, 0);
	}

	private void effects(ServerLevel level, int move, int t, LivingEntity target) {
		Vec3 muzzle = rel(0.35, 1.3, 1.0);
		Vec3 aim = target != null ? target.getEyePosition() : rel(0.35, 1.3, 9);
		ParticleOptions blue = new DustParticleOptions(0x6fe0ff, 1.4f);
		if (getType() == KSATRIA) {
			if (move == 0 && (t == 12 || t == 35)) {
				for (int i = -6; i <= 6; i++) fx(level, blue, rel(i * 0.25, 1.3 + (t == 12 ? i : -i) * 0.1, 1.6 - Math.abs(i) * 0.08), 3, 0.05, 0);
				fx(level, ParticleTypes.SWEEP_ATTACK, rel(0, 1.2, 1.4), 1, 0, 0);
				damage(level, target, 7);
			} else if (move == 1 && t >= 8 && t <= 38) {
				double a = t * 0.7;
				fx(level, blue, position().add(Math.cos(a) * 1.8, 1.2, Math.sin(a) * 1.8), 6, 0.1, 0);
				if (t == 38) damage(level, target, 8);
			} else if (move == 2 && t == 28) {
				for (int r = 1; r <= 4; r++) ring(level, ParticleTypes.ELECTRIC_SPARK, r, 0.2);
				fx(level, ParticleTypes.EXPLOSION, rel(0, 0.3, 1.4), 2, 0.4, 0);
				damage(level, target, 10);
			} else if (move == 3 && t % 6 == 0 && t < 52) {
				ring(level, blue, 1.2, 0.3 + (t % 30) * 0.06);
			}
		} else if (getType() == PENJAGA) {
			if (move == 0 && (t == 14 || t == 22 || t == 30 || t == 38)) {
				line(level, new DustParticleOptions(0xff4a5a, 1.2f), muzzle, aim, 0);
				damage(level, target, 4);
			} else if (move == 1 && t >= 11 && t <= 46) {
				Vec3 dir = aim.subtract(muzzle).normalize();
				for (int i = 1; i <= 6; i++) fx(level, ParticleTypes.FLAME, muzzle.add(dir.scale(i * 0.7)), 2, i * 0.06, 0.02);
				if (t % 10 == 0 && target != null && distanceTo(target) < 6) {
					target.igniteForSeconds(3);
					damage(level, target, 2);
				}
			} else if (move == 2 && t >= 14 && t <= 44 && t % 3 == 0) {
				line(level, ParticleTypes.ELECTRIC_SPARK, muzzle, aim, 0.15);
				if (t % 12 == 0) damage(level, target, 3);
			}
		} else if (move == 0) {
			if (getType() == PANDAI && (t == 16 || t == 38)) {
				fx(level, ParticleTypes.LAVA, rel(0.3, 0.9, 0.9), 6, 0.1, 0);
				fx(level, ParticleTypes.ELECTRIC_SPARK, rel(0.3, 0.9, 0.9), 25, 0.3, 0.2);
			} else if (getType() == PEDAGANG && t % 20 == 0) {
				fx(level, ParticleTypes.HAPPY_VILLAGER, rel(0.4, 1.4, 0.7), 6, 0.2, 0);
			} else if (getType() == DOKTER && t > 16 && t % 4 == 0) {
				line(level, new DustParticleOptions(0x8affb0, 0.8f), rel(0.3, 1.4, 0.6), rel(0, 1.0, 2.2), 0);
			} else if (getType() == ILMUWAN && t % 5 == 0) {
				fx(level, ParticleTypes.ENCHANT, rel(0, 1.7, 0.8), 14, 0.3, 0.4);
			} else if (getType() == KOKI && t % 6 == 0) {
				fx(level, ParticleTypes.CAMPFIRE_COSY_SMOKE, rel(0.3, 1.2, 0.8), 1, 0.1, 0.01);
			} else if (getType() == CENDEKIA && t % 8 == 0) {
				fx(level, ParticleTypes.ENCHANT, rel(-0.3, 1.5, 0.7), 20, 0.4, 0.5);
			}
		}
	}

	@Override
	public InteractionResult mobInteract(Player player, InteractionHand hand) {
		ItemStack held = player.getItemInHand(hand);
		if (!held.is(Items.EMERALD)) return InteractionResult.PASS;
		if (level() instanceof ServerLevel level) {
			Item item = getType() == PANDAI ? Items.IRON_INGOT : getType() == DOKTER ? Items.GOLDEN_APPLE
					: getType() == ILMUWAN ? Items.EXPERIENCE_BOTTLE : getType() == KOKI ? Items.COOKED_BEEF
					: getType() == CENDEKIA ? Items.BOOK : getType() == PEDAGANG ? Items.ENDER_PEARL : Items.BREAD;
			held.consume(1, player);
			spawnAtLocation(level, new ItemStack(item));
		}
		return InteractionResult.SUCCESS;
	}
}
