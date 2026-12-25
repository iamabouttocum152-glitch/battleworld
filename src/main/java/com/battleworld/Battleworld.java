package com.battleworld;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.biome.Biome;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class Battleworld implements ModInitializer {
	public static final EntityType<BwMob> GERGASI = register("gergasi", MobCategory.MONSTER, 2.2f, 3.0f, 150, 0.23, 12);
	public static final EntityType<BwMob> KADAL = register("kadal", MobCategory.MONSTER, 1.3f, 1.1f, 30, 0.28, 5);
	public static final EntityType<BwMob> NGENGAT = register("ngengat", MobCategory.MONSTER, 1.4f, 2.2f, 20, 0.3, 4);
	public static final EntityType<BwMob> CACING = register("cacing", MobCategory.MONSTER, 1.0f, 1.0f, 40, 0.2, 7);
	public static final EntityType<BwMob> PEMULUNG = register("pemulung", MobCategory.CREATURE, 0.7f, 2.1f, 20, 0.3, 4);
	public static final EntityType<BwMob> TIRAN = register("tiran", MobCategory.MONSTER, 2.0f, 3.0f, 180, 0.24, 10);
	public static final EntityType<BwMob> ANJING = register("anjing", MobCategory.MONSTER, 0.9f, 1.1f, 24, 0.34, 5);
	public static final EntityType<BwMob> BURUNG = register("burung", MobCategory.MONSTER, 1.2f, 1.2f, 20, 0.3, 6);
	public static final EntityType<BwMob> KALAJENGKING = register("kalajengking", MobCategory.MONSTER, 1.4f, 1.0f, 30, 0.28, 4);
	public static final EntityType<BwMob> TABIB = register("tabib", MobCategory.CREATURE, 0.7f, 2.1f, 20, 0.3, 3);

	public static final EntityType<BwMob> KSATRIA = register("ksatria", MobCategory.CREATURE, 0.8f, 2.2f, 60, 0.3, 9);

	public static final EntityType<BwPasir> PENJAGA_BULAN = pasir("penjaga_bulan", MobCategory.CREATURE, 0.9f, 3.0f, 140, 0.26, 8);
	public static final EntityType<BwPasir> MUMI = pasir("mumi", MobCategory.MONSTER, 0.7f, 2.0f, 26, 0.22, 4);
	public static final EntityType<BwPasir> BUAYA = pasir("buaya", MobCategory.MONSTER, 1.5f, 0.9f, 36, 0.25, 7);
	public static final EntityType<BwPasir> KOBRA = pasir("kobra", MobCategory.MONSTER, 1.0f, 1.3f, 16, 0.26, 4);
	public static final EntityType<BwPasir> SINGA = pasir("singa_sfinks", MobCategory.CREATURE, 1.5f, 2.0f, 70, 0.3, 6);

	private static EntityType<BwPasir> pasir(String name, MobCategory category, float width, float height, double hp, double speed, double damage) {
		ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, id(name));
		EntityType<BwPasir> type = Registry.register(BuiltInRegistries.ENTITY_TYPE, key,
				EntityType.Builder.<BwPasir>of(BwPasir::new, category).sized(width, height).build(key));
		FabricDefaultAttributeRegistry.register(type, BwPasir.createMobAttributes()
				.add(Attributes.MAX_HEALTH, hp).add(Attributes.MOVEMENT_SPEED, speed)
				.add(Attributes.ATTACK_DAMAGE, damage).add(Attributes.FOLLOW_RANGE, 32));
		return type;
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath("battleworld", path);
	}

	private static EntityType<BwMob> register(String name, MobCategory category, float width, float height, double hp, double speed, double damage) {
		ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, id(name));
		EntityType<BwMob> type = Registry.register(BuiltInRegistries.ENTITY_TYPE, key,
				EntityType.Builder.<BwMob>of(BwMob::new, category).sized(width, height).build(key));
		FabricDefaultAttributeRegistry.register(type, BwMob.createMobAttributes()
				.add(Attributes.MAX_HEALTH, hp).add(Attributes.MOVEMENT_SPEED, speed)
				.add(Attributes.ATTACK_DAMAGE, damage).add(Attributes.FOLLOW_RANGE, 32));
		return type;
	}

	@Override
	public void onInitialize() {
		BwWarga.register();
		BwItems.initialize();
		BwCity.initialize();
		BwFitur.initialize();
		// air limbah di Rimba Radiasi beracun
		ResourceKey<Biome> biome = ResourceKey.create(Registries.BIOME, id("rimba_radiasi"));
		ServerTickEvents.END_SERVER_TICK.register(server -> {
			if (server.getTickCount() % 20 != 0) return;
			for (ServerPlayer player : server.getPlayerList().getPlayers()) {
				if (player.isInWater() && player.level().getBiome(player.blockPosition()).is(biome)) {
					player.addEffect(new MobEffectInstance(MobEffects.POISON, 40, 0));
				}
			}
		});
	}
}
