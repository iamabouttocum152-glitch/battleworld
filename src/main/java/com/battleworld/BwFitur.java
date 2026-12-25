package com.battleworld;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

/** Ranjau, kawat duri, dan gerbang sementara. */
public class BwFitur {
	private static final Map<UUID, Integer> GATE = new HashMap<>();

	public static void initialize() {
		ServerTickEvents.END_SERVER_TICK.register(BwFitur::tick);
	}

	private static boolean is(ServerLevel level, BlockPos pos, String name) {
		return BuiltInRegistries.BLOCK.getKey(level.getBlockState(pos).getBlock()).equals(Battleworld.id(name));
	}

	private static void tick(MinecraftServer server) {
		if (server.getTickCount() % 5 != 0) return;
		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			ServerLevel level = (ServerLevel) player.level();
			for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(24))) {
				if (e.isSpectator() || e.getType() == Battleworld.KALAJENGKING) continue;
				BlockPos pos = e.blockPosition();
				if (is(level, pos, "ranjau")) {
					level.removeBlock(pos, false);
					level.explode(null, pos.getX() + 0.5, pos.getY() + 0.3, pos.getZ() + 0.5, 2.2f, Level.ExplosionInteraction.NONE);
					e.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 1));
					e.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0));
				} else if (is(level, pos, "kawat_duri")) {
					if (server.getTickCount() % 10 == 0) e.hurtServer(level, level.damageSources().cactus(), 1.5f);
					e.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 15, 3));
				}
			}
			gate(server, level, player);
		}
	}

	// gerbang sementara: berdiri di atasnya 1,5 detik untuk pergi atau pulang
	private static void gate(MinecraftServer server, ServerLevel level, ServerPlayer player) {
		int value = GATE.getOrDefault(player.getUUID(), 0);
		if (!is(level, player.blockPosition().below(), "gerbang_battleworld")) {
			GATE.remove(player.getUUID());
			return;
		}
		// -1: sudah berpindah, harus turun dulu
		if (value < 0) return;
		if (value < 6) {
			GATE.put(player.getUUID(), value + 1);
			return;
		}
		GATE.put(player.getUUID(), -1);
		boolean inside = level.dimension().identifier().equals(Battleworld.id("battleworld"));
		String name = player.getScoreboardName();
		String command = inside
				? "execute in minecraft:overworld run spreadplayers " + player.getBlockX() + " " + player.getBlockZ() + " 0 8 false " + name
				: "execute in battleworld:battleworld run tp " + name + " 0 160 0";
		server.getCommands().performPrefixedCommand(server.createCommandSourceStack().withSuppressedOutput(), command);
	}
}
