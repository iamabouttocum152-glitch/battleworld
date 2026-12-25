package com.battleworld;

import java.util.ArrayList;
import java.util.List;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BwItems {
	private static final List<Item> ALL = new ArrayList<>();

	private static void block(String name, int light) {
		ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, Battleworld.id(name));
		Block block = Registry.register(BuiltInRegistries.BLOCK, key,
				make(name, shape(name, BlockBehaviour.Properties.of().strength(1.5f).lightLevel(state -> light)).setId(key)));
		ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Battleworld.id(name));
		ALL.add(Registry.register(BuiltInRegistries.ITEM, itemKey,
				new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(itemKey))));
	}

	private static BlockBehaviour.Properties shape(String name, BlockBehaviour.Properties p) {
		return switch (name) {
			case "kawat_duri", "papirus" -> p.noOcclusion().noCollision();
			case "ranjau" -> p.noOcclusion();
			default -> p;
		};
	}

	// Bentuk perangkap: kawat duri setinggi semak, ranjau berupa pelat tipis.
	private static Block make(String name, BlockBehaviour.Properties p) {
		VoxelShape bentuk = switch (name) {
			case "kawat_duri" -> Block.box(2, 0, 2, 14, 13, 14);
			case "ranjau" -> Block.box(2, 0, 2, 14, 2, 14);
			default -> null;
		};
		if (bentuk == null) return new Block(p);
		return new Block(p) {
			@Override
			protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
				return bentuk;
			}
		};
	}

	private static void egg(String name, EntityType<? extends net.minecraft.world.entity.Mob> type) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Battleworld.id(name));
		ALL.add(0, Registry.register(BuiltInRegistries.ITEM, key, new SpawnEggItem(new Item.Properties().spawnEgg(type).setId(key))));
	}

	private static void item(String name, java.util.function.Function<Item.Properties, Item> factory, Item.Properties properties) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Battleworld.id(name));
		ALL.add(Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key))));
	}

	public static void initialize() {
		item("penawar_limbah", props -> new BwUseItem(props, false), new Item.Properties().stacksTo(8));
		item("ransum_tempur", props -> new BwUseItem(props, true), new Item.Properties().stacksTo(8));
		item("pedang_kristal", p -> new BwWeapon(p, "pedang"), new Item.Properties().sword(ToolMaterial.DIAMOND, 3f, -2.4f));
		item("kapak_karat", p -> new BwWeapon(p, "kapak"), new Item.Properties().sword(ToolMaterial.IRON, 6f, -3.0f));
		item("palu_kristal", p -> new BwWeapon(p, "palu"), new Item.Properties().sword(ToolMaterial.IRON, 7f, -3.2f));
		item("belati_kobra", p -> new BwWeapon(p, "belati"), new Item.Properties().sword(ToolMaterial.IRON, 2f, -1.8f));
		item("tongkat_asam", p -> new BwWeapon(p, "tongkat"), new Item.Properties().sword(ToolMaterial.STONE, 2f, -2.4f));
		item("beliung_cacing", Item::new, new Item.Properties().pickaxe(ToolMaterial.DIAMOND, 1f, -2.6f));
		item("zirah_buaya", Item::new, new Item.Properties().humanoidArmor(ArmorMaterials.IRON, ArmorType.CHESTPLATE));
		item("helm_karat", Item::new, new Item.Properties().humanoidArmor(ArmorMaterials.IRON, ArmorType.HELMET));
		item("celana_bor", Item::new, new Item.Properties().humanoidArmor(ArmorMaterials.IRON, ArmorType.LEGGINGS));
		item("sepatu_sisik", Item::new, new Item.Properties().humanoidArmor(ArmorMaterials.CHAINMAIL, ArmorType.BOOTS));
		item("sisik_asam", Item::new, new Item.Properties());
		item("debu_sayap", Item::new, new Item.Properties());
		item("rahang_bor", Item::new, new Item.Properties());
		item("taring_karat", Item::new, new Item.Properties());
		item("bulu_baja", Item::new, new Item.Properties());
		item("kelenjar_racun", Item::new, new Item.Properties());
		item("inti_kristal", Item::new, new Item.Properties());
		item("pelat_karat", Item::new, new Item.Properties());
		block("gerbang_battleworld", 14);
		block("tanah_radiasi", 0);
		block("tanah_limbah", 0);
		block("lumpur_beracun", 0);
		block("batu_radiasi", 0);
		block("kayu_racun", 0);
		block("papan_racun", 0);
		block("daun_racun", 0);
		block("kristal_jingga", 12);
		block("jamur_cahaya", 12);
		block("batang_jamur", 0);
		block("tudung_jamur", 0);
		block("tong_limbah", 0);
		block("plat_karat", 0);
		block("kaca_lab", 12);
		block("pasir_abu", 0);
		block("tanah_hangus", 0);
		block("batu_retak", 0);
		block("kayu_hangus", 0);
		block("besi_rongsok", 0);
		block("karung_pasir", 0);
		block("beton_bunker", 0);
		block("kawat_duri", 0);
		block("puing_bata", 0);
		block("ranjau", 0);
		block("lampu_darurat", 12);
		block("pelat_tank", 0);
		block("marmer_takhta", 0);
		block("bata_takhta", 0);
		block("pilar_takhta", 0);
		block("jalan_takhta", 0);
		block("atap_takhta", 0);
		block("emas_takhta", 0);
		block("obsidian_takhta", 0);
		block("ungu_takhta", 12);
		block("pasir_bulan", 0);
		block("pasir_bulan_gelap", 0);
		block("batu_sungai", 0);
		block("bata_piramida", 0);
		block("bata_ukir", 0);
		block("emas_bulan", 9);
		block("batang_palem", 0);
		block("daun_palem", 0);
		block("papirus", 0);
		block("kain_biru", 0);
		block("kain_krem", 0);
		block("kain_merah", 0);
		block("lentera_bulan", 15);
		block("kristal_bulan", 10);
		item("sabit_rembulan", p -> new BwWeapon(p, "sabit"), new Item.Properties().sword(ToolMaterial.IRON, 4f, -2.6f));
		item("jimat_bulan", Item::new, new Item.Properties());
		item("serpihan_bulan", Item::new, new Item.Properties());
		item("bulu_sfinks", Item::new, new Item.Properties());
		item("kulit_buaya", Item::new, new Item.Properties());
		item("taring_kobra", Item::new, new Item.Properties());
		item("perban_tua", Item::new, new Item.Properties());
		item("benang_perak", Item::new, new Item.Properties());
		item("roti_kurma", Item::new, new Item.Properties().food(net.minecraft.world.food.Foods.BREAD));
		item("kendi_oasis", Item::new, new Item.Properties().food(net.minecraft.world.food.Foods.APPLE));
		egg("penjaga_bulan_spawn_egg", Battleworld.PENJAGA_BULAN);
		egg("mumi_spawn_egg", Battleworld.MUMI);
		egg("buaya_spawn_egg", Battleworld.BUAYA);
		egg("kobra_spawn_egg", Battleworld.KOBRA);
		egg("singa_sfinks_spawn_egg", Battleworld.SINGA);
		egg("ksatria_spawn_egg", Battleworld.KSATRIA);
		egg("gergasi_spawn_egg", Battleworld.GERGASI);
		egg("kadal_spawn_egg", Battleworld.KADAL);
		egg("ngengat_spawn_egg", Battleworld.NGENGAT);
		egg("cacing_spawn_egg", Battleworld.CACING);
		egg("pemulung_spawn_egg", Battleworld.PEMULUNG);
		egg("tiran_spawn_egg", Battleworld.TIRAN);
		egg("anjing_spawn_egg", Battleworld.ANJING);
		egg("burung_spawn_egg", Battleworld.BURUNG);
		egg("kalajengking_spawn_egg", Battleworld.KALAJENGKING);
		egg("tabib_spawn_egg", Battleworld.TABIB);
		block("tk_jalan", 0);
		block("tk_garis", 14);
		block("tk_plaza", 0);
		block("tk_taman", 0);
		block("tk_dinding", 0);
		block("tk_kaca", 0);
		block("tk_sirip", 0);
		block("tk_hexa", 0);
		block("tk_pita", 0);
		block("tk_atap", 0);
		block("tk_emas", 0);
		block("tk_logam", 0);
		block("tk_kayu", 0);
		block("tk_kain", 0);
		block("tk_holo", 14);
		block("tk_lampu", 14);
		block("tk_daun", 0);
		block("tk_gelap", 0);
		block("tk_karpet", 0);
		egg("warga_ksatria_spawn_egg", BwWarga.KSATRIA);
		egg("warga_penjaga_spawn_egg", BwWarga.PENJAGA);
		egg("warga_pandai_spawn_egg", BwWarga.PANDAI);
		egg("warga_pedagang_spawn_egg", BwWarga.PEDAGANG);
		egg("warga_dokter_spawn_egg", BwWarga.DOKTER);
		egg("warga_ilmuwan_spawn_egg", BwWarga.ILMUWAN);
		egg("warga_koki_spawn_egg", BwWarga.KOKI);
		egg("warga_cendekia_spawn_egg", BwWarga.CENDEKIA);
		egg("warga_warga_spawn_egg", BwWarga.WARGA);
		egg("warga_wargi_spawn_egg", BwWarga.WARGI);
		egg("warga_anak_spawn_egg", BwWarga.ANAK);
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
				ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), Battleworld.id("tab")),
				FabricCreativeModeTab.builder()
						.title(Component.translatable("itemGroup.battleworld"))
						.icon(() -> new ItemStack(ALL.get(0)))
						.displayItems((params, output) -> ALL.forEach(output::accept))
						.build());
	}
}
