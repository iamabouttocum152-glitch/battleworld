package com.battleworld;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Senjata dengan jurus milik monsternya. Klik kanan = jurus 1, jongkok + klik kanan = jurus 2. */
public class BwWeapon extends Item {
	private final String kind;

	public BwWeapon(Item.Properties properties, String kind) {
		super(properties);
		this.kind = kind;
	}

	@Override
	public InteractionResult use(Level world, Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (player.getCooldowns().isOnCooldown(stack)) return InteractionResult.PASS;
		if (world instanceof ServerLevel level) {
			skill(level, player, player.isShiftKeyDown());
			player.getCooldowns().addCooldown(stack, player.isShiftKeyDown() ? 160 : 80);
		}
		return InteractionResult.SUCCESS;
	}

	private void skill(ServerLevel level, Player player, boolean second) {
		Vec3 eye = player.getEyePosition().add(0, -0.3, 0);
		Vec3 look = player.getLookAngle();
		switch (kind) {
			case "sabit" -> {
				if (second) beam(level, player, eye, look, 16, new DustParticleOptions(0xbfe8ff, 1.8f), 10, null);
				else arc(level, player, new DustParticleOptions(0xbfe8ff, 1.5f), 4.5, 8);
			}
			case "kapak" -> {
				if (second) {
					ring(level, player.position(), ParticleTypes.CRIT, 5);
					for (LivingEntity e : around(level, player, player.position(), 7)) e.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 120, 0));
				} else {
					for (int i = 1; i <= 16; i++) dot(level, ParticleTypes.CRIT, eye.add(look.scale(i * 0.5)), 2);
					for (LivingEntity e : around(level, player, eye.add(look.scale(5)), 3.5)) {
						hit(level, player, e, 7);
						Vec3 pull = player.position().subtract(e.position()).normalize();
						e.push(pull.x * 1.2, 0.35, pull.z * 1.2);
					}
				}
			}
			case "palu" -> {
				double radius = second ? 7 : 4;
				for (int r = 1; r <= (int) radius; r++) ring(level, player.position().add(0, 0.2, 0), new DustParticleOptions(0xff9d2e, 2f), r);
				dot(level, ParticleTypes.EXPLOSION, player.position().add(look.x * 2, 0.5, look.z * 2), 3);
				for (LivingEntity e : around(level, player, player.position(), radius)) {
					hit(level, player, e, second ? 9 : 7);
					e.push(0, 0.6, 0);
					e.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 1));
				}
			}
			case "pedang" -> {
				if (second) arc(level, player, new DustParticleOptions(0xff9d2e, 1.8f), 5, 9);
				else beam(level, player, eye, look, 8, new DustParticleOptions(0xffc04a, 2f), 7, null);
			}
			case "belati" -> {
				Vec3 dash = new Vec3(look.x, 0.1, look.z).normalize().scale(1.4);
				player.push(dash.x, dash.y, dash.z);
				player.syncVelocity = true;
				beam(level, player, eye, look, 5, new DustParticleOptions(0x9dff2a, 1.4f), 5, new MobEffectInstance(MobEffects.POISON, 80, second ? 1 : 0));
			}
			case "tongkat" -> {
				beam(level, player, eye, look, second ? 8 : 14, new DustParticleOptions(0x9dff2a, 2f), 5, new MobEffectInstance(MobEffects.POISON, 100, 0));
				if (second) {
					Vec3 pool = player.position().add(look.x * 4, 0.2, look.z * 4);
					for (int r = 1; r <= 3; r++) ring(level, pool, ParticleTypes.ITEM_SLIME, r);
					for (LivingEntity e : around(level, player, pool, 3.5)) e.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 100, 2));
				}
			}
			default -> { }
		}
	}

	private static void dot(ServerLevel level, ParticleOptions p, Vec3 at, int count) {
		level.sendParticles(p, at.x, at.y, at.z, count, 0.15, 0.15, 0.15, 0.02);
	}

	private static void ring(ServerLevel level, Vec3 c, ParticleOptions p, double r) {
		ring(level, c.add(0, 0.2, 0), p, r, 28);
	}

	private static void ring(ServerLevel level, Vec3 c, ParticleOptions p, double r, int n) {
		for (int i = 0; i < n; i++) dot(level, p, c.add(Math.cos(i * Math.PI * 2 / n) * r, 0, Math.sin(i * Math.PI * 2 / n) * r), 1);
	}

	private static java.util.List<LivingEntity> around(ServerLevel level, Player player, Vec3 at, double radius) {
		return level.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().move(at.subtract(player.position())).inflate(radius, 2, radius),
				e -> e != player && !(e instanceof Player));
	}

	private static void hit(ServerLevel level, Player player, LivingEntity e, float amount) {
		e.hurtServer(level, level.damageSources().playerAttack(player), amount);
	}

	private void arc(ServerLevel level, Player player, ParticleOptions p, double reach, float amount) {
		double yaw = Math.toRadians(player.getYRot());
		for (int i = -10; i <= 10; i++) {
			double a = yaw + i * 0.12;
			for (double r = reach - 1; r <= reach; r += 0.5) dot(level, p, player.position().add(-Math.sin(a) * r, 1.1 + i * 0.02, Math.cos(a) * r), 1);
		}
		dot(level, ParticleTypes.SWEEP_ATTACK, player.getEyePosition().add(player.getLookAngle().scale(2)), 1);
		Vec3 front = new Vec3(-Math.sin(yaw), 0, Math.cos(yaw));
		for (LivingEntity e : around(level, player, player.position(), reach)) {
			if (e.position().subtract(player.position()).normalize().dot(front) > 0.3) hit(level, player, e, amount);
		}
	}

	private void beam(ServerLevel level, Player player, Vec3 from, Vec3 dir, double length, ParticleOptions p, float amount, MobEffectInstance effect) {
		java.util.Set<LivingEntity> done = new java.util.HashSet<>();
		for (double d = 1; d <= length; d += 0.5) {
			Vec3 at = from.add(dir.scale(d));
			dot(level, p, at, 3);
			for (LivingEntity e : around(level, player, at.add(0, -1, 0), 0.8)) {
				if (!done.add(e)) continue;
				hit(level, player, e, amount);
				if (effect != null) e.addEffect(new MobEffectInstance(effect));
			}
		}
	}
}
