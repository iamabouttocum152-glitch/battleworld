package com.battleworld;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

// Tata kota acak per seed (algoritma yang sama dengan preview) dan pembangunnya per chunk
public class BwTataKota {
	private static final int H = 300, N = H * 2;
	private static final byte LUAR = 0, KOTA = 1, JALAN = 2, PAKAI = 4, HALAMAN = 5, LAMPU = 6;
	private static final Rotation[] ARAH = {Rotation.NONE, Rotation.COUNTERCLOCKWISE_90, Rotation.CLOCKWISE_180, Rotation.CLOCKWISE_90};

	private record Gedung(String nama, int x0, int z0, int w, int d, int y, int arah) {}

	private final byte[] grid = new byte[N * N];
	private final short[] dasar = new short[N * N]; // tinggi rata di bawah bangunan
	private final List<Gedung> gedung = new ArrayList<>();
	private final long seed;
	private final double p1, p2;

	public BwTataKota(ServerLevel level) {
		seed = level.getSeed();
		Random r = new Random(seed);
		p1 = r.nextDouble() * 6;
		p2 = r.nextDouble() * 6;
		for (int z = -H; z < H; z++) {
			for (int x = -H; x < H; x++) {
				double tepi = 228 + 18 * Math.sin(3 * Math.atan2(z, x) + p1) + 12 * Math.sin(5 * Math.atan2(z, x) + p2);
				if (Math.hypot(x, z) < tepi) set(x, z, KOTA);
			}
		}
		// jalan raya berkelok dan jalan lingkar
		int k = 6 + r.nextInt(3);
		double a0 = r.nextDouble() * 6.28;
		for (int i = 0; i < k; i++) {
			double t = a0 + i * 6.283 / k + (r.nextDouble() - 0.5) * 0.35, ph = r.nextDouble() * 6, amp = 6 + r.nextDouble() * 14;
			for (int d = 92; d < 260; d++) {
				double o = amp * Math.sin(d / 35.0 + ph) * Math.min(1, (d - 92) / 40.0);
				jalan(Math.cos(t) * d - Math.sin(t) * o, Math.sin(t) * d + Math.cos(t) * o, 3);
			}
		}
		for (int ring : new int[] {112, 150, 188, 214}) {
			double ph = r.nextDouble() * 6;
			for (double t = 0; t < 6.283; t += 0.004) {
				double d = ring + 8 * Math.sin(t * 3 + ph);
				jalan(Math.cos(t) * d, Math.sin(t) * d, 2);
			}
		}
		for (int x = -97; x <= 97; x++) {
			for (int z = -97; z <= 97; z++) set(x, z, Math.max(Math.abs(x), Math.abs(z)) > 90 ? JALAN : HALAMAN);
		}
		susun(level, r);
	}

	private void susun(ServerLevel level, Random r) {
		for (int n = 0; n < 150000 && gedung.size() < 600; n++) {
			int x = r.nextInt(500) - 250, z = r.nextInt(500) - 250;
			double jarak = Math.hypot(x, z);
			String[] zona = n < 300 ? new String[] {"mal", "kembar", "labkubah"}
					: jarak < 110 ? new String[] {"jarum", "pelintir", "kembar", "jarum", "bertingkat"}
					: jarak < 155 ? new String[] {"pelintir", "bertingkat", "lengkung", "jarum", "labkubah", "mal"}
					: new String[] {"pod", "pod", "lengkung", "bertingkat", "pod", "labkubah"};
			String nama = n > 40000 ? "mini" : zona[r.nextInt(zona.length)];
			int arah = r.nextInt(4);
			var size = template(level, nama).getSize();
			int w = arah % 2 == 0 ? size.getX() : size.getZ(), d = arah % 2 == 0 ? size.getZ() : size.getX();
			int x0 = x - w / 2, z0 = z - d / 2;
			if (!kosong(x0, z0, w, d)) continue;
			int y = 0;
			for (int i : new int[] {x0, x, x0 + w}) {
				for (int j : new int[] {z0, z, z0 + d}) y = Math.max(y, medan(i, j));
			}
			for (int i = x0; i < x0 + w; i++) {
				for (int j = z0; j < z0 + d; j++) {
					set(i, j, PAKAI);
					dasar[(j + H) * N + i + H] = (short) y;
				}
			}
			gedung.add(new Gedung(nama, x0, z0, w, d, y, arah));
		}
	}

	private byte at(int x, int z) {
		return x < -H || z < -H || x >= H || z >= H ? LUAR : grid[(z + H) * N + x + H];
	}

	private void set(int x, int z, byte v) {
		if (x >= -H && z >= -H && x < H && z < H) grid[(z + H) * N + x + H] = v;
	}

	private void jalan(double cx, double cz, int r) {
		for (int i = -r; i <= r; i++) {
			for (int j = -r; j <= r; j++) {
				int x = (int) Math.round(cx) + i, z = (int) Math.round(cz) + j;
				byte v = at(x, z);
				if (v == KOTA || v == JALAN) set(x, z, i == 0 && j == 0 ? LAMPU : JALAN);
			}
		}
	}

	private boolean kosong(int x0, int z0, int w, int d) {
		for (int i = x0; i < x0 + w; i++) {
			for (int j = z0; j < z0 + d; j++) {
				if (at(i, j) != KOTA) return false;
			}
		}
		return true;
	}

	private double hs(int x, int z) {
		double v = Math.sin(x * 127.1 + z * 311.7 + Math.floorMod(seed, 1000L)) * 43758.5453;
		return v - Math.floor(v);
	}

	private double noise(double x, double z) {
		int i = (int) Math.floor(x), j = (int) Math.floor(z);
		double f = x - i, g = z - j, u = f * f * (3 - 2 * f), v = g * g * (3 - 2 * g);
		return (hs(i, j) * (1 - u) + hs(i + 1, j) * u) * (1 - v) + (hs(i, j + 1) * (1 - u) + hs(i + 1, j + 1) * u) * v;
	}

	// tinggi medan berundak; halaman istana rata
	private int medan(int x, int z) {
		double y = noise(x / 95.0, z / 95.0) * 44 + noise(x / 34.0, z / 34.0) * 10 - 14;
		double c = Math.max(0, Math.min(1, (Math.max(Math.abs(x), Math.abs(z)) - 92) / 30.0));
		return Math.max(64, 70 + (int) Math.round((12 + (y - 12) * c) / 3) * 3);
	}

	// y udara pertama di atas lantai kota
	public int height(int x, int z) {
		if (at(x, z) == PAKAI) return dasar[(z + H) * N + x + H];
		return medan(x, z);
	}

	public boolean touches(int chunkX, int chunkZ) {
		for (int i = 0; i <= 15; i += 5) {
			for (int j = 0; j <= 15; j += 5) {
				if (at((chunkX << 4) + i, (chunkZ << 4) + j) != LUAR) return true;
			}
		}
		return false;
	}

	private Block lantai(int x, int z) {
		byte v = at(x, z);
		if (v == HALAMAN) return halaman(x, z);
		if (v == LAMPU) return Math.floorMod(x + z, 6) == 0 ? Blocks.SEA_LANTERN : Blocks.GRAY_CONCRETE;
		if (v == JALAN) return Blocks.GRAY_CONCRETE;
		if (Math.floorMod(x, 8) == 0 || Math.floorMod(z, 8) == 0) return Blocks.SMOOTH_STONE;
		return blok("lantai_marmer");
	}

	// pola halaman istana: bintang 16 sinar, cincin, medali sudut, jalan gerbang
	private Block halaman(int x, int z) {
		Block emas = blok("emas_ukir"), biru = blok("atap_safir"), putih = blok("marmer");
		int ax = Math.abs(x), az = Math.abs(z), m = Math.max(ax, az);
		double r = Math.hypot(x, z), a = Math.atan2(z, x), o = Math.max(m, (ax + az) / 1.38);
		if (m >= 86) return m % 2 == 0 ? biru : emas;
		if (ax <= 7 && z > 48) return ax >= 6 || (ax + z) % 8 < 2 ? emas : Blocks.RED_CONCRETE;
		double k = Math.hypot(ax - 72, az - 72);
		if (k < 15) return k < 3 ? emas : k % 5 < 1.2 ? biru : putih;
		for (int ring : new int[] {54, 66, 82}) {
			if (Math.abs(o - ring) < 1.5) return emas;
			if (Math.abs(o - ring) < 3) return biru;
		}
		double sinar = Math.abs(Math.sin(a * 8)) * r;
		if (r > 50 && r < 86 && sinar < (86 - r) * 0.28) return sinar < (86 - r) * 0.12 ? biru : emas;
		return (Math.floorDiv(x, 4) + Math.floorDiv(z, 4) & 1) == 0 ? putih : blok("lantai_marmer");
	}

	private static Block blok(String name) {
		return net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(Battleworld.id(name));
	}

	private static StructureTemplate template(ServerLevel level, String name) {
		return level.getStructureManager().get(Battleworld.id("takhta/" + name))
				.orElseThrow(() -> new IllegalStateException("Template hilang: " + name));
	}

	private void taruh(ServerLevel level, String nama, BlockPos origin, Rotation rotation, BoundingBox box) {
		template(level, nama).placeInWorld(level, origin, origin,
				new StructurePlaceSettings().setRotation(rotation).setBoundingBox(box), level.getRandom(), 2);
	}

	public void build(ServerLevel level, int chunkX, int chunkZ) {
		level.getChunk(chunkX, chunkZ);
		int bx = chunkX << 4, bz = chunkZ << 4;
		BoundingBox box = new BoundingBox(bx, -64, bz, bx + 15, 319, bz + 15);
		for (int x = bx; x < bx + 16; x++) {
			for (int z = bz; z < bz + 16; z++) {
				if (at(x, z) == LUAR) continue;
				int y = height(x, z);
				int bawah = Math.max(level.getHeight(Heightmap.Types.OCEAN_FLOOR, x, z) - 1, y - 24);
				for (int j = level.getHeight(Heightmap.Types.WORLD_SURFACE, x, z); j >= y; j--) put(level, x, j, z, Blocks.AIR);
				for (int j = bawah; j < y - 1; j++) put(level, x, j, z, Blocks.SMOOTH_STONE);
				put(level, x, y - 1, z, lantai(x, z));
			}
		}
		// istana: 101 x 101 di pusat
		if (bx + 15 >= -50 && bx <= 50 && bz + 15 >= -50 && bz <= 50) {
			taruh(level, "istana", new BlockPos(-50, medan(0, 0) - 1, -50), Rotation.NONE, box);
		}
		for (Gedung g : gedung) {
			if (bx + 15 < g.x0 || bx >= g.x0 + g.w || bz + 15 < g.z0 || bz >= g.z0 + g.d) continue;
			BlockPos origin = template(level, g.nama).getZeroPositionWithTransform(
					new BlockPos(g.x0, g.y - 1, g.z0), Mirror.NONE, ARAH[g.arah]);
			taruh(level, g.nama, origin, ARAH[g.arah], box);
		}
		// tandai bioma takhta
		for (int y = 32; y < 288; y += 128) {
			level.getServer().getCommands().performPrefixedCommand(
					level.getServer().createCommandSourceStack().withLevel(level).withSuppressedOutput(),
					"fillbiome " + bx + " " + y + " " + bz + " " + (bx + 15) + " " + (y + 127) + " " + (bz + 15)
							+ " battleworld:ibu_kota_takhta");
		}
		// penghuni
		for (Gedung g : gedung) {
			int x = g.x0 + g.w / 2, z = g.z0 + g.d / 2;
			if (g.arah == 0) z = g.z0 + g.d;
			else if (g.arah == 1) x = g.x0 + g.w;
			else if (g.arah == 2) z = g.z0 - 1;
			else x = g.x0 - 1;
			if (x >> 4 != chunkX || z >> 4 != chunkZ) continue;
			String job = switch (g.nama) {
				case "labkubah" -> "ilmuwan";
				case "mal" -> "koki";
				case "pod" -> "warga";
				default -> "wargi";
			};
			penghuni(level, job, x, height(x, z), z);
		}
		for (int x = -8; x <= 8; x += 16) {
			if (x >> 4 == chunkX && 56 >> 4 == chunkZ) penghuni(level, "ksatria", x, height(x, 56), 56);
		}
	}

	private static void put(ServerLevel level, int x, int y, int z, Block block) {
		level.setBlock(new BlockPos(x, y, z), block.defaultBlockState(), 2 | 16);
	}

	private static void penghuni(ServerLevel level, String job, int x, int y, int z) {
		BwWarga mob = BwWarga.byJob(job).create(level, EntitySpawnReason.COMMAND);
		if (mob == null) return;
		mob.setPos(x + 0.5, y, z + 0.5);
		mob.setPersistenceRequired();
		level.addFreshEntity(mob);
	}
}
