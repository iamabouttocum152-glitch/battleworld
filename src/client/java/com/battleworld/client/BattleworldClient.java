package com.battleworld.client;

import java.util.function.Function;

import com.battleworld.Battleworld;
import com.battleworld.BwMob;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;

public class BattleworldClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		WargaClient.register();
		PasirClient.register();
		// guncangan layar saat serangan berat di dekat pemain
		ClientTickEvents.END_CLIENT_TICK.register(mc -> shakeCamera(mc));
		add(Battleworld.GERGASI, "gergasi", GergasiModel::create, GergasiModel::new, 1.1f);
		add(Battleworld.KADAL, "kadal", KadalModel::create, KadalModel::new, 0.65f);
		add(Battleworld.NGENGAT, "ngengat", NgengatModel::create, NgengatModel::new, 0.7f);
		add(Battleworld.CACING, "cacing", CacingModel::create, CacingModel::new, 0.5f);
		add(Battleworld.PEMULUNG, "pemulung", PemulungModel::create, PemulungModel::new, 0.35f);
		add(Battleworld.TIRAN, "tiran", TiranModel::create, TiranModel::new, 1.0f);
		add(Battleworld.ANJING, "anjing", AnjingModel::create, AnjingModel::new, 0.45f);
		add(Battleworld.BURUNG, "burung", BurungModel::create, BurungModel::new, 0.6f);
		add(Battleworld.KALAJENGKING, "kalajengking", KalajengkingModel::create, KalajengkingModel::new, 0.7f);
		add(Battleworld.KSATRIA, "ksatria", KsatriaModel::create, KsatriaModel::new, 0.45f);
		add(Battleworld.TABIB, "tabib", TabibModel::create, TabibModel::new, 0.35f);
	}

	private static void shakeCamera(Minecraft mc) {
		if (mc.player == null || mc.level == null || mc.isPaused()) return;
		int power = 0;
		for (Entity e : mc.level.entitiesForRendering()) {
			if (e instanceof BwMob mob && mob.distanceTo(mc.player) < 16) power = Math.max(power, mob.shake());
		}
		if (power == 0) return;
		float a = power * 0.12f * (power % 2 == 0 ? 1 : -1);
		mc.player.setXRot(mc.player.getXRot() + a);
		mc.player.setYRot(mc.player.getYRot() + a * 0.5f);
	}

	private static void add(EntityType<BwMob> type, String name, ModelLayerRegistry.TexturedLayerDefinitionProvider layer,
			Function<ModelPart, EntityModel<BwState>> model, float shadow) {
		ModelLayerLocation location = new ModelLayerLocation(Battleworld.id(name), "main");
		ModelLayerRegistry.registerModelLayer(location, layer);
		EntityRenderers.register(type, context -> new Renderer(context, model.apply(context.bakeLayer(location)), shadow, name));
	}

	private static class Renderer extends MobRenderer<BwMob, BwState, EntityModel<BwState>> {
		private final Identifier texture;
		private final Identifier[] variants = new Identifier[4];

		Renderer(EntityRendererProvider.Context context, EntityModel<BwState> model, float shadow, String name) {
			super(context, model, shadow);
			texture = Battleworld.id("textures/entity/" + name + ".png");
			boolean npc = name.equals("pemulung") || name.equals("tabib");
			for (int i = 0; i < 4; i++) {
				variants[i] = npc && i > 0 ? Battleworld.id("textures/entity/" + name + "_" + i + ".png") : texture;
			}
		}

		@Override
		public BwState createRenderState() {
			return new BwState();
		}

		@Override
		public void extractRenderState(BwMob entity, BwState state, float partialTick) {
			super.extractRenderState(entity, state, partialTick);
			state.variant = entity.variant();
			for (int i = 0; i < state.anims.length; i++) {
				state.anims[i].copyFrom(entity.anims[i]);
			}
		}

		@Override
		public Identifier getTextureLocation(BwState state) {
			return variants[state.variant];
		}
	}
}
