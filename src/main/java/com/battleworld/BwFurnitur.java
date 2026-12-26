package com.battleworld;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

// Furnitur model 3D yang bisa menghadap 4 arah
public class BwFurnitur extends Block {
	public static final List<String> NAMES = List.of("sofa", "kursi", "meja", "komputer", "tv", "kulkas", "kompor", "wastafel", "lemari", "lampu_berdiri", "pot_tanaman", "lampu_gantung", "takhta", "bak_mandi", "toilet", "cermin", "kursi_mewah", "meja_rapat", "perapian", "piano", "peti_harta", "zirah", "vas_emas");
	private static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;

	public BwFurnitur(BlockBehaviour.Properties p) {
		super(p);
		registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
	}

	@Override
	protected BlockState rotate(BlockState state, Rotation rotation) {
		return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
	}

	@Override
	protected BlockState mirror(BlockState state, Mirror mirror) {
		return state.rotate(mirror.getRotation(state.getValue(FACING)));
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return Block.box(1, 0, 1, 15, 14, 15);
	}

	// ---- bisa diduduki: pemain menaiki entity tak terlihat ----
	private static final List<String> DUDUK = List.of("sofa", "kursi", "kursi_mewah", "toilet", "takhta");
	private static final List<Entity> SEATS = new ArrayList<>();

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
		if (!DUDUK.contains(BuiltInRegistries.BLOCK.getKey(this).getPath()) || player.isShiftKeyDown() || player.isPassenger()) {
			return InteractionResult.PASS;
		}
		if (level instanceof ServerLevel server) {
			if (!server.getEntitiesOfClass(Display.ItemDisplay.class, new AABB(pos)).isEmpty()) return InteractionResult.PASS;
			Entity seat = BuiltInRegistries.ENTITY_TYPE.getValue(Identifier.withDefaultNamespace("item_display"))
					.create(server, EntitySpawnReason.TRIGGERED);
			if (seat == null) return InteractionResult.PASS;
			seat.setPos(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5);
			server.addFreshEntity(seat);
			player.startRiding(seat);
			SEATS.add(seat);
		}
		return InteractionResult.SUCCESS;
	}

	// hapus kursi tak terlihat setelah pemain berdiri
	static void bersihkanKursi() {
		SEATS.removeIf(seat -> {
			if (!seat.getPassengers().isEmpty()) return false;
			seat.discard();
			return true;
		});
	}
}
