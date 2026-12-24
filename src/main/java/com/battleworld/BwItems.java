package com.battleworld;

import java.util.ArrayList;
import java.util.List;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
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
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class BwItems {
	private static final List<Item> ALL = new ArrayList<>();

	private static void block(String name, int light) {
		ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, Battleworld.id(name));
		Block block = Registry.register(BuiltInRegistries.BLOCK, key,
				new Block(BlockBehaviour.Properties.of().strength(1.5f).lightLevel(state -> light).setId(key)));
		ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Battleworld.id(name));
		ALL.add(Registry.register(BuiltInRegistries.ITEM, itemKey,
				new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(itemKey))));
	}

	private static void egg(String name, EntityType<BwMob> type) {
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
		item("pedang_kristal", Item::new, new Item.Properties().sword(ToolMaterial.DIAMOND, 3f, -2.4f));
		item("kapak_karat", Item::new, new Item.Properties().sword(ToolMaterial.IRON, 6f, -3.0f));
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
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
				ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), Battleworld.id("tab")),
				FabricCreativeModeTab.builder()
						.title(Component.translatable("itemGroup.battleworld"))
						.icon(() -> new ItemStack(ALL.get(0)))
						.displayItems((params, output) -> ALL.forEach(output::accept))
						.build());
	}
}
