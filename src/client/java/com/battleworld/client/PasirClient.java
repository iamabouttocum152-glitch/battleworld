package com.battleworld.client;

import com.battleworld.Battleworld;
import com.battleworld.BwPasir;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;

public class PasirClient {
	public static void register() {
		add(Battleworld.PENJAGA_BULAN, "penjaga_bulan", 0, 0.6f);
		add(Battleworld.MUMI, "mumi", 1, 0.4f);
		add(Battleworld.BUAYA, "buaya", 2, 0.8f);
		add(Battleworld.KOBRA, "kobra", 3, 0.5f);
		add(Battleworld.SINGA, "singa_sfinks", 4, 0.9f);
	}

	private static void add(EntityType<BwPasir> type, String name, int mob, float shadow) {
		ModelLayerLocation location = new ModelLayerLocation(Battleworld.id(name), "main");
		ModelLayerRegistry.registerModelLayer(location, () -> PasirData.create(mob));
		EntityRenderers.register(type, context -> new Renderer(context, new PasirModel(context.bakeLayer(location), mob), shadow, name));
	}

	private static class Renderer extends MobRenderer<BwPasir, PasirState, PasirModel> {
		private final Identifier texture;

		Renderer(EntityRendererProvider.Context context, PasirModel model, float shadow, String name) {
			super(context, model, shadow);
			texture = Battleworld.id("textures/entity/" + name + ".png");
		}

		@Override
		public PasirState createRenderState() {
			return new PasirState();
		}

		@Override
		public void extractRenderState(BwPasir entity, PasirState state, float partialTick) {
			super.extractRenderState(entity, state, partialTick);
			state.move = entity.move();
			state.time = (entity.tickCount + partialTick - entity.animStart) / 20f;
		}

		@Override
		public Identifier getTextureLocation(PasirState state) {
			return texture;
		}
	}
}
