package com.battleworld;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.commands.Commands;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.levelgen.Heightmap;

// Membangun Ibu Kota Takhta dari data/battleworld/kota/*.txt, dicicil per tick
public class BwCity {
	private static final ResourceKey<Biome> TAKHTA = ResourceKey.create(Registries.BIOME, Battleworld.id("ibu_kota_takhta"));
	private static final ArrayDeque<Runnable> JOBS = new ArrayDeque<>();

	public static void initialize() {
		CommandRegistrationCallback.EVENT.register((dispatcher, context, environment) -> dispatcher.register(
				Commands.literal("bwkota").executes(c -> {
					ServerPlayer player = c.getSource().getPlayerOrException();
					// hanya satu Ibu Kota Takhta per dunia
					java.nio.file.Path mark = c.getSource().getServer().getWorldPath(net.minecraft.world.level.storage.LevelResource.ROOT).resolve("battleworld_takhta.txt");
					if (java.nio.file.Files.exists(mark)) {
						player.sendSystemMessage(Component.literal("Ibu Kota Takhta sudah ada di dunia ini."));
						return 0;
					}
					build(c.getSource().getLevel(), player.blockPosition());
					try {
						java.nio.file.Files.writeString(mark, player.blockPosition().toShortString());
					} catch (java.io.IOException e) {
						throw new java.io.UncheckedIOException(e);
					}
					player.sendSystemMessage(Component.literal("Membangun Ibu Kota Takhta, tunggu sebentar..."));
					return 1;
				})));
		// haram bertarung di Ibu Kota Takhta
		ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> source.getEntity() == null
				|| !entity.level().getBiome(entity.blockPosition()).is(TAKHTA));
		CommandRegistrationCallback.EVENT.register((dispatcher, context, environment) -> dispatcher.register(
				Commands.literal("battleworld").executes(c -> {
					ServerPlayer player = c.getSource().getPlayerOrException();
					run(c.getSource().getServer(), "execute in battleworld:battleworld run tp " + player.getScoreboardName() + " 0 160 0");
					return 1;
				})));
		ServerTickEvents.END_SERVER_TICK.register(BwCity::arrivals);
		ServerTickEvents.END_SERVER_TICK.register(server -> {
			for (int i = 0; i < 12000 && !JOBS.isEmpty(); i++) JOBS.poll().run();
			// haram bagi monster
			if (server.getTickCount() % 20 != 0) return;
			for (ServerPlayer p : server.getPlayerList().getPlayers()) {
				ServerLevel level = (ServerLevel) p.level();
				for (Mob m : level.getEntitiesOfClass(Mob.class, p.getBoundingBox().inflate(128),
						m -> (m instanceof Enemy || m instanceof BwMob b && !b.isGood()) && level.getBiome(m.blockPosition()).is(TAKHTA))) {
					m.discard();
				}
			}
		});
	}

	private static final Map<java.util.UUID, Boolean> INSIDE = new HashMap<>();
	private static final Map<java.util.UUID, Integer> WAITING = new HashMap<>();

	private static void run(MinecraftServer server, String command) {
		server.getCommands().performPrefixedCommand(server.createCommandSourceStack().withSuppressedOutput(), command);
	}

	private static java.nio.file.Path mark(MinecraftServer server) {
		return server.getWorldPath(net.minecraft.world.level.storage.LevelResource.ROOT).resolve("battleworld_takhta.txt");
	}

	// setiap kali masuk Battleworld, pemain mendarat di Ibu Kota Takhta
	private static void arrivals(MinecraftServer server) {
		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			java.util.UUID id = player.getUUID();
			ServerLevel level = (ServerLevel) player.level();
			boolean inside = level.dimension().identifier().equals(Battleworld.id("battleworld"));
			Boolean before = INSIDE.put(id, inside);
			if (inside && Boolean.FALSE.equals(before)) WAITING.put(id, 0);
			if (!inside) WAITING.remove(id);
			Integer wait = WAITING.get(id);
			if (wait == null) continue;
			player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 100, 0));
			player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 100, 4));
			WAITING.put(id, wait + 1);
			try {
				if (java.nio.file.Files.exists(mark(server))) {
					if (!JOBS.isEmpty() || wait < 5) continue;
					String[] p = java.nio.file.Files.readString(mark(server)).trim().split(", ");
					int x = Integer.parseInt(p[0]), z = Integer.parseInt(p[2]) + 56;
					level.getChunk(x >> 4, z >> 4);
					player.teleportTo(x + 0.5, level.getHeight(Heightmap.Types.MOTION_BLOCKING, x, z) + 1, z + 0.5);
					WAITING.remove(id);
				} else if (wait == 1) {
					BlockPos spot = drySpot(level);
					player.teleportTo(spot.getX(), spot.getY() + 60, spot.getZ());
					player.sendSystemMessage(Component.literal("Mendarat di Ibu Kota Takhta, kota sedang dibangun..."));
				} else if (wait == 100) {
					BlockPos spot = drySpot(level);
					build(level, spot);
					java.nio.file.Files.writeString(mark(server), spot.toShortString());
				}
			} catch (java.io.IOException e) {
				throw new java.io.UncheckedIOException(e);
			}
		}
	}

	private static BlockPos drySpot(ServerLevel level) {
		for (int i = 0; i < 12; i++) {
			int x = i * 400;
			level.getChunk(x >> 4, 0);
			int y = level.getHeight(Heightmap.Types.OCEAN_FLOOR, x, 0);
			if (y > 63) return new BlockPos(x, y, 0);
		}
		return new BlockPos(0, 70, 0);
	}

	private static int ground(ServerLevel level, Map<Long, Integer> cache, int x, int z) {
		return cache.computeIfAbsent(((long) x << 32) ^ (z & 0xffffffffL), k -> {
			int y = level.getHeight(Heightmap.Types.OCEAN_FLOOR, x, z);
			BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos(x, y - 1, z);
			while (y > level.getMinY() + 5) {
				BlockState s = level.getBlockState(p.setY(y - 1));
				if (!(s.isAir() || s.is(BlockTags.LOGS) || s.is(BlockTags.LEAVES))) break;
				y--;
			}
			return y;
		});
	}

	private static BlockState state(String id) {
		return BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.parse(id)).defaultBlockState();
	}

	private static void set(ServerLevel level, int x, int y, int z, BlockState s) {
		JOBS.add(() -> level.setBlock(new BlockPos(x, y, z), s, 2));
	}

	private static void build(ServerLevel level, BlockPos center) {
		String text;
		try (InputStream in = BwCity.class.getResourceAsStream("/data/battleworld/kota/kota_" + level.getRandom().nextInt(3) + ".txt")) {
			text = new String(in.readAllBytes(), StandardCharsets.UTF_8);
		} catch (Exception e) {
			throw new IllegalStateException(e);
		}
		Map<Long, Integer> heights = new HashMap<>();
		ArrayDeque<Runnable> people = new ArrayDeque<>();
		int cx = center.getX(), cz = center.getZ();
		int flat = ground(level, heights, cx, cz), base = flat;
		for (String line : text.split("\n")) {
			String[] a = line.trim().split(" ");
			if (a[0].equals("G")) {
				base = ground(level, heights, cx + Integer.parseInt(a[1]), cz + Integer.parseInt(a[2]));
			} else if (a[0].equals("C")) {
				// ratakan lahan: bersihkan di atas dan pasang fondasi di bawah
				int reach = Integer.parseInt(a[1]);
				for (int x = cx - reach; x < cx + reach; x++) {
					for (int z = cz - reach; z < cz + reach; z++) {
						int top = level.getHeight(Heightmap.Types.WORLD_SURFACE, x, z);
						for (int y = top; y >= flat; y--) set(level, x, y, z, Blocks.AIR.defaultBlockState());
						int low = Math.max(ground(level, heights, x, z) - 1, flat - 16);
						for (int y = low; y < flat - 2; y++) set(level, x, y, z, state("battleworld:tk_dinding"));
					}
				}
			} else if (a[0].equals("R")) {
				int z = cz + Integer.parseInt(a[2]);
				BlockState s = state(a[5]);
				for (int x = cx + Integer.parseInt(a[1]); x <= cx + Integer.parseInt(a[3]); x++) {
					int y = ground(level, heights, x, z);
					set(level, x, y - 1, z, s);
					for (int i = 0; i < 12; i++) set(level, x, y + i, z, Blocks.AIR.defaultBlockState());
				}
			} else if (a[0].equals("F")) {
				BlockState s = state(a[7]);
				for (int y = Integer.parseInt(a[2]); y <= Integer.parseInt(a[5]); y++)
					for (int x = Integer.parseInt(a[1]); x <= Integer.parseInt(a[4]); x++)
						for (int z = Integer.parseInt(a[3]); z <= Integer.parseInt(a[6]); z++) set(level, cx + x, base + y, cz + z, s);
			} else if (a[0].equals("D")) {
				int x = cx + Integer.parseInt(a[1]), y = base + Integer.parseInt(a[2]), z = cz + Integer.parseInt(a[3]);
				BlockState door = Blocks.DARK_OAK_DOOR.defaultBlockState().setValue(DoorBlock.FACING, Direction.SOUTH);
				set(level, x, y, z, door);
				set(level, x, y + 1, z, door.setValue(DoorBlock.HALF, DoubleBlockHalf.UPPER));
			} else if (a[0].equals("B")) {
				int x = cx + Integer.parseInt(a[1]), y = base + Integer.parseInt(a[2]), z = cz + Integer.parseInt(a[3]);
				BlockState bed = state("minecraft:red_bed").setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.EAST);
				set(level, x, y, z, bed.setValue(BlockStateProperties.BED_PART, BedPart.FOOT));
				set(level, x + 1, y, z, bed.setValue(BlockStateProperties.BED_PART, BedPart.HEAD));
			} else if (a[0].equals("E")) {
				EntityType<BwWarga> type = BwWarga.byJob(a[1]);
				double x = cx + Integer.parseInt(a[3]) + 0.5, y = base + Integer.parseInt(a[4]), z = cz + Integer.parseInt(a[5]) + 0.5;
				people.add(() -> {
					BwWarga mob = type.create(level, EntitySpawnReason.COMMAND);
					if (mob == null) return;
					mob.setPos(x, y, z);
					mob.setPersistenceRequired();
					level.addFreshEntity(mob);
				});
			}
		}
		// tandai area sebagai bioma takhta (32x32x32 = batas fillbiome)
		int r = 112;
		for (int x = cx - r; x < cx + r; x += 32)
			for (int z = cz - r; z < cz + r; z += 32)
				for (int y = flat - 16; y < flat + 96; y += 32) {
					String cmd = "fillbiome " + x + " " + y + " " + z + " " + (x + 31) + " " + (y + 31) + " " + (z + 31) + " battleworld:ibu_kota_takhta";
					JOBS.add(() -> level.getServer().getCommands().performPrefixedCommand(
							level.getServer().createCommandSourceStack().withLevel(level).withSuppressedOutput(), cmd));
				}
		JOBS.addAll(people);
	}
}
