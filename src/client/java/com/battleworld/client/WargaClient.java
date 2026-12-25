package com.battleworld.client;

import java.util.function.Function;

import com.battleworld.Battleworld;
import com.battleworld.BwWarga;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;

public class WargaClient {
	public static void register() {
		add(BwWarga.KSATRIA, "warga_ksatria", WKsatriaModel::create, WKsatriaModel::new);
		add(BwWarga.PENJAGA, "warga_penjaga", WPenjagaModel::create, WPenjagaModel::new);
		add(BwWarga.PANDAI, "warga_pandai", WPandaiModel::create, WPandaiModel::new);
		add(BwWarga.PEDAGANG, "warga_pedagang", WPedagangModel::create, WPedagangModel::new);
		add(BwWarga.DOKTER, "warga_dokter", WDokterModel::create, WDokterModel::new);
		add(BwWarga.ILMUWAN, "warga_ilmuwan", WIlmuwanModel::create, WIlmuwanModel::new);
		add(BwWarga.KOKI, "warga_koki", WKokiModel::create, WKokiModel::new);
		add(BwWarga.CENDEKIA, "warga_cendekia", WCendekiaModel::create, WCendekiaModel::new);
		add(BwWarga.WARGA, "warga_warga", WWargaModel::create, WWargaModel::new);
		add(BwWarga.WARGI, "warga_wargi", WWargiModel::create, WWargiModel::new);
		add(BwWarga.ANAK, "warga_anak", WAnakModel::create, WAnakModel::new);
	}

	private static void add(EntityType<BwWarga> type, String name, ModelLayerRegistry.TexturedLayerDefinitionProvider layer,
			Function<ModelPart, EntityModel<WargaState>> model) {
		ModelLayerLocation location = new ModelLayerLocation(Battleworld.id(name), "main");
		ModelLayerRegistry.registerModelLayer(location, layer);
		EntityRenderers.register(type, context -> new Renderer(context, model.apply(context.bakeLayer(location)), name));
	}

	private static class Renderer extends MobRenderer<BwWarga, WargaState, EntityModel<WargaState>> {
		private final Identifier texture;

		Renderer(EntityRendererProvider.Context context, EntityModel<WargaState> model, String name) {
			super(context, model, 0.4f);
			texture = Battleworld.id("textures/entity/" + name + ".png");
		}

		@Override
		public WargaState createRenderState() {
			return new WargaState();
		}

		@Override
		public void extractRenderState(BwWarga entity, WargaState state, float partialTick) {
			super.extractRenderState(entity, state, partialTick);
			for (int i = 0; i < state.anims.length; i++) {
				state.anims[i].copyFrom(entity.anims[i]);
			}
		}

		@Override
		public Identifier getTextureLocation(WargaState state) {
			return texture;
		}
	}
}
