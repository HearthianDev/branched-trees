package net.hearthian.branchedTrees.blocks;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import net.hearthian.branchedTrees.blocks.enums.LeafType;
import net.hearthian.branchedTrees.tags.BranchedTreesTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.NonNull;

import java.util.Map;
import java.util.function.Function;

import static net.hearthian.branchedTrees.utils.initializer.STRIPPED_OAK_BRANCH;

public class BranchBlock extends TintedParticleLeavesBlock implements SimpleWaterloggedBlock {
//    public static final MapCodec<BranchBlock> CODEC = RecordCodecBuilder.mapCodec(
//            (i) -> i.group(
//                    ExtraCodecs.floatRange(0.0F, 1.0F).fieldOf("leaf_particle_chance")
//                            .forGetter((e) -> e.leafParticleChance), propertiesCodec()
//            ).apply(i, BranchBlock::new)
//    );
//    public static final MapCodec<BranchBlock> CODEC = RecordCodecBuilder.mapCodec((instance) -> instance.group(propertiesCodec()).apply(instance, BranchBlock::new));
    private static final Map<Direction.Axis, VoxelShape> SHAPES = Shapes.rotateAllAxis(Block.cube(8.0F, 8.0F, 8.0F));

    public static final EnumProperty<Direction.Axis> AXIS;
    public static final BooleanProperty LEAFED;
    public static final EnumProperty<LeafType> LEAF_TYPE;
    public static final BooleanProperty NORTH;
    public static final BooleanProperty EAST;
    public static final BooleanProperty SOUTH;
    public static final BooleanProperty WEST;
    public static final BooleanProperty UP;
    public static final BooleanProperty DOWN;
    public static final BooleanProperty WATERLOGGED;

    public static final Map<Direction, BooleanProperty> PROPERTY_BY_DIRECTION;

    private final Function<BlockState, VoxelShape> shapes;

//    public @NotNull MapCodec<BranchBlock> codec() {
//        return CODEC;
//    }

    public BranchBlock(LeafType defaultLeafType, Properties settings) {
        super(0.01F, settings);
        this.shapes = this.makeShapes();
        this.registerDefaultState(this.defaultBlockState().setValue(LEAF_TYPE, defaultLeafType).setValue(AXIS, Direction.Axis.Y).setValue(DISTANCE, 1).setValue(PERSISTENT, true).setValue(WATERLOGGED, false));
    }

    @Override
    public @NonNull VoxelShape getShape(@NonNull BlockState state, @NonNull BlockGetter world, @NonNull BlockPos pos, @NonNull CollisionContext context) {
        if (state.getValue(LEAFED)) {
            return Shapes.block();
        }

        return this.shapes.apply(state);
    }

    private Function<BlockState, VoxelShape> makeShapes() {
        Map<Direction, VoxelShape> shapes = Shapes.rotateAll(Block.box(4.0F, 4.0F, 0.0F, 12.0F, 12.0F, 4.0F));
        return this.getShapeForEachState((state) -> {
//            VoxelShape shape = Shapes.empty();
            VoxelShape shape = SHAPES.get(state.getValue(AXIS));

            for(Map.Entry<Direction, BooleanProperty> entry : PROPERTY_BY_DIRECTION.entrySet()) {
                if (state.getValue(entry.getValue())) {
                    shape = Shapes.or(shapes.get(entry.getKey()), shape);
                }
            }

            return shape;
        }, WATERLOGGED);
    }

    protected @NonNull FluidState getFluidState(final BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource() : super.getFluidState(state);
    }

    protected void spawnFallingLeavesParticle(final Level level, final @NonNull BlockPos pos, final @NonNull RandomSource random) {
        if (level.getBlockState(pos).getBlock() instanceof BranchBlock && level.getBlockState(pos).getValue(LEAFED)) {
            super.spawnFallingLeavesParticle(level, pos, random);
        }
    }

//    LeavesBlock
//    Blocks.OAK_LEAVES
//    Blocks.OAK_SLAB
//    Blocks.OAK_LOG
//    LogBlock
//    Blocks.OAK_FENCE

    protected float getDestroyProgress(final BlockState state, final @NonNull Player player, final @NonNull BlockGetter level, final @NonNull BlockPos pos) {
        boolean isLeafed = state.getValue(LEAFED);

        float destroySpeed = isLeafed ? 0.2F : state.getDestroySpeed(level, pos);

        if (destroySpeed == -1.0F) {
            return 0.0F;
        } else {
            boolean hasTool = isLeafed
                    ? (player.getMainHandItem().getItem().equals(Items.SHEARS) || player.getMainHandItem().is(ItemTags.HOES))
                    : player.getMainHandItem().is(ItemTags.AXES);

            int modifier = player.hasCorrectToolForDrops(state) ? 30 : 100;
            return (hasTool ? 9.0F : player.getDestroySpeed(state)) / destroySpeed / (float)modifier;
        }
    }

    protected @NonNull InteractionResult useItemOn(final @NonNull ItemStack itemStack, final @NonNull BlockState state, final @NonNull Level level, final @NonNull BlockPos pos, final @NonNull Player player, final @NonNull InteractionHand hand, final @NonNull BlockHitResult hitResult) {
        if (!state.getValue(LEAFED)) {
            if (itemStack.is(ItemTags.LEAVES)) {
                if (level.isClientSide()) {
                    return InteractionResult.SUCCESS;
                }
                level.setBlockAndUpdate(pos, state.setValue(LEAFED, true)
                    .setValue(LEAF_TYPE, itemStack.is(Blocks.OAK_LEAVES.asItem())
                        ? LeafType.OAK
                        : itemStack.is(Blocks.AZALEA_LEAVES.asItem())
                            ? LeafType.AZALEA
                            : itemStack.is(Blocks.FLOWERING_AZALEA_LEAVES.asItem())
                                ? LeafType.FLOWER_AZALEA
                                : itemStack.is(Blocks.BIRCH_LEAVES.asItem())
                                    ? LeafType.BIRCH
                                    : itemStack.is(Blocks.JUNGLE_LEAVES.asItem())
                                        ? LeafType.JUNGLE
                                        : itemStack.is(Blocks.MANGROVE_LEAVES.asItem())
                                            ? LeafType.MANGROVE
                                            : itemStack.is(Blocks.CHERRY_LEAVES.asItem())
                                                ? LeafType.CHERRY
                                                : itemStack.is(Blocks.PALE_OAK_LEAVES.asItem())
                                                    ? LeafType.PALE_OAK
                                                    : itemStack.is(Blocks.DARK_OAK_LEAVES.asItem())
                                                        ? LeafType.DARK_OAK
                                                        : itemStack.is(Blocks.SPRUCE_LEAVES.asItem())
                                                            ? LeafType.SPRUCE
                                                            : itemStack.is(Blocks.ACACIA_LEAVES.asItem())
                                                                ? LeafType.ACACIA
                                                                : itemStack.is(Blocks.YELLOW_POPLAR_LEAVES.asItem())
                                                                    ? LeafType.YELLOW_POPLAR
                                                                    : itemStack.is(Blocks.ORANGE_POPLAR_LEAVES.asItem())
                                                                        ? LeafType.ORANGE_POPLAR
                                                                        : itemStack.is(Blocks.RED_POPLAR_LEAVES.asItem())
                                                                            ? LeafType.RED_POPLAR
                                                                            : LeafType.NONE
                ));
                level.playSound(null, pos, SoundEvents.GRASS.breakSound().get(), SoundSource.BLOCKS, 1.0f, 1.0f);
                itemStack.consume(1, player);

                return InteractionResult.CONSUME;
            }
            if (itemStack.is(ItemTags.AXES)) {
                if (level.isClientSide()) {
                    return InteractionResult.SUCCESS;
                }
                level.setBlockAndUpdate(pos, STRIPPED_OAK_BRANCH.defaultBlockState()
                        .setValue(AXIS, state.getValue(AXIS))
                        .setValue(LEAFED, state.getValue(LEAFED))
                        .setValue(DISTANCE, state.getValue(DISTANCE))
                        .setValue(PERSISTENT, state.getValue(PERSISTENT))
                        .setValue(NORTH, state.getValue(NORTH))
                        .setValue(EAST, state.getValue(EAST))
                        .setValue(SOUTH, state.getValue(SOUTH))
                        .setValue(WEST, state.getValue(WEST))
                        .setValue(UP, state.getValue(UP))
                        .setValue(DOWN, state.getValue(DOWN))
                        .setValue(WATERLOGGED, state.getValue(WATERLOGGED))
                );
                level.playSound(null, pos, SoundEvents.AXE_STRIP.value(), SoundSource.BLOCKS, 1.0f, 1.0f);

                return InteractionResult.CONSUME;
            }

        }

        return super.useItemOn(itemStack, state, level, pos, player, hand, hitResult);
    }

    protected @NonNull BlockState rotate(final @NonNull BlockState state, final @NonNull Rotation rotation) {
        return rotatePillar(state, rotation);
    }

    public static @NonNull BlockState rotatePillar(final @NonNull BlockState state, final Rotation rotation) {
        switch (rotation) {
            case COUNTERCLOCKWISE_90:
            case CLOCKWISE_90:
                switch (state.getValue(AXIS)) {
                    case X -> {
                        return state.setValue(AXIS, Direction.Axis.Z);
                    }
                    case Z -> {
                        return state.setValue(AXIS, Direction.Axis.X);
                    }
                    default -> {
                        return state;
                    }
                }
            default:
                return state;
        }
    }

    public static boolean isExceptionForConnection(final BlockState state) {
        return  state.is(Blocks.BARRIER) || state.is(Blocks.CARVED_PUMPKIN) || state.is(Blocks.JACK_O_LANTERN) || state.is(Blocks.MELON) || state.is(Blocks.PUMPKIN) || state.is(BlockTags.SHULKER_BOXES);
    }

    public boolean connectsTo(final BlockState state, final Direction direction) {
        Block block = state.getBlock();
        boolean isBranch = state.is(BranchedTreesTags.BRANCHES);
        boolean isOriented = block instanceof BranchBlock && state.getValue(PROPERTY_BY_DIRECTION.get(direction.getOpposite()));
        return !isExceptionForConnection(state) && isOriented && isBranch;
    }

    protected @NonNull BlockState updateShape(final BlockState state, final @NonNull LevelReader level, final @NonNull ScheduledTickAccess ticks, final @NonNull BlockPos pos, final @NonNull Direction directionToNeighbour, final @NonNull BlockPos neighbourPos, final @NonNull BlockState neighbourState, final @NonNull RandomSource random) {
        if (state.getValue(WATERLOGGED)) {
            ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }

        return state.setValue(PROPERTY_BY_DIRECTION.get(directionToNeighbour), this.connectsTo(neighbourState, directionToNeighbour) || state.getValue(PROPERTY_BY_DIRECTION.get(directionToNeighbour)));
    }

    protected void createBlockStateDefinition(final StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AXIS, LEAFED, LEAF_TYPE, DISTANCE, PERSISTENT, NORTH, EAST, SOUTH, WEST, UP, DOWN, WATERLOGGED);
    }

    public @NonNull BlockState getStateForPlacement(final BlockPlaceContext context) {
        BlockPos pos = context.getClickedPos();
        Level level = context.getLevel();

        FluidState replacedFluidState = level.getFluidState(pos);
        Direction.Axis blockAxis = context.getClickedFace().getAxis();
        Direction blockDirection = context.getClickedFace().getOpposite();

        BlockState northBlockState = level.getBlockState(pos.north());
        BlockState eastBlockState = level.getBlockState(pos.east());
        BlockState southBlockState = level.getBlockState(pos.south());
        BlockState westBlockState = level.getBlockState(pos.west());
        BlockState upBlockState = level.getBlockState(pos.above());
        BlockState downBlockState = level.getBlockState(pos.below());

        return super.getStateForPlacement(context)
                .setValue(AXIS, blockAxis)
                .setValue(LEAFED, false)
                .setValue(DISTANCE, 1)
                .setValue(PERSISTENT, true)
                .setValue(NORTH,blockDirection == Direction.NORTH || this.connectsTo(northBlockState, Direction.NORTH))
                .setValue(EAST,blockDirection == Direction.EAST || this.connectsTo(eastBlockState, Direction.EAST))
                .setValue(SOUTH,blockDirection == Direction.SOUTH || this.connectsTo(southBlockState, Direction.SOUTH))
                .setValue(WEST,blockDirection == Direction.WEST || this.connectsTo(westBlockState, Direction.WEST))
                .setValue(UP,blockDirection == Direction.UP || this.connectsTo(upBlockState, Direction.UP))
                .setValue(DOWN,blockDirection == Direction.DOWN || this.connectsTo(downBlockState, Direction.DOWN))
                .setValue(WATERLOGGED, replacedFluidState.is(Fluids.WATER));
    }

    static {
        AXIS = BlockStateProperties.AXIS;
        LEAFED = BooleanProperty.create("leafed");
        LEAF_TYPE = EnumProperty.create("leaf_type", LeafType.class);
        NORTH = BlockStateProperties.NORTH;
        EAST = BlockStateProperties.EAST;
        SOUTH = BlockStateProperties.SOUTH;
        WEST = BlockStateProperties.WEST;
        UP = BlockStateProperties.UP;
        DOWN = BlockStateProperties.DOWN;
        WATERLOGGED = BlockStateProperties.WATERLOGGED;
        PROPERTY_BY_DIRECTION = ImmutableMap.copyOf(Maps.newEnumMap(Map.of(Direction.NORTH, NORTH, Direction.EAST, EAST, Direction.SOUTH, SOUTH, Direction.WEST, WEST, Direction.UP, UP, Direction.DOWN, DOWN)));
    }
}
