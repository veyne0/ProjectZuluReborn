package com.projectzulu.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Optional;

public class block {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks("project_zulu_reborn");
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems("project_zulu_reborn");

    public static final DeferredBlock<RotatedPillarBlock> PALM_LOG =
            BLOCKS.registerBlock("palm_log",
                    RotatedPillarBlock::new,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG));

    public static final DeferredBlock<Block> PALM_PLANK =
            BLOCKS.registerBlock("palm_plank",
                    Block::new,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS));

    public static final DeferredBlock<SlabBlock> PALM_SLAB =
            BLOCKS.registerBlock("palm_slab",
                    SlabBlock::new,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB));

    public static final DeferredBlock<StairBlock> PALM_STAIRS =
            BLOCKS.register("palm_stairs",
                    () -> new StairBlock(PALM_PLANK.get().defaultBlockState(),
                            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS)));

    public static final DeferredBlock<LeavesBlock> PALM_LEAVES =
            BLOCKS.registerBlock("palm_leaves",
                    LeavesBlock::new,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES));

    public static final DeferredBlock<PalmSaplingBlock> PALM_SAPLING =
            BLOCKS.register("palm_sapling",
                    () -> new PalmSaplingBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));

    public static final DeferredItem<BlockItem> PALM_LOG_ITEM =
            ITEMS.registerSimpleBlockItem("palm_log", PALM_LOG);
    public static final DeferredItem<BlockItem> PALM_PLANK_ITEM =
            ITEMS.registerSimpleBlockItem("palm_plank", PALM_PLANK);
    public static final DeferredItem<BlockItem> PALM_SLAB_ITEM =
            ITEMS.registerSimpleBlockItem("palm_slab", PALM_SLAB);
    public static final DeferredItem<BlockItem> PALM_STAIRS_ITEM =
            ITEMS.registerSimpleBlockItem("palm_stairs", PALM_STAIRS);
    public static final DeferredItem<BlockItem> PALM_LEAVES_ITEM =
            ITEMS.registerSimpleBlockItem("palm_leaves", PALM_LEAVES);
    public static final DeferredItem<BlockItem> PALM_SAPLING_ITEM =
            ITEMS.registerSimpleBlockItem("palm_sapling", PALM_SAPLING);

    public static class PalmSaplingBlock extends SaplingBlock {
        private static final TreeGrower PALM_GROWER =
                new TreeGrower("palm", Optional.empty(), Optional.empty(), Optional.empty());

        public PalmSaplingBlock(BlockBehaviour.Properties properties) {
            super(PALM_GROWER, properties);
        }

        @Override
        protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
            return state.is(Blocks.SAND) || state.is(Blocks.RED_SAND) || super.mayPlaceOn(state, level, pos);
        }

        @Override
        public void advanceTree(ServerLevel level, BlockPos pos, BlockState state, RandomSource random) {
            if (state.getValue(STAGE) == 0) {
                level.setBlock(pos, state.cycle(STAGE), 4);
                return;
            }

            int height = 5 + random.nextInt(3);
            for (int i = 0; i < height; i++) {
                level.setBlock(pos.above(i), PALM_LOG.get().defaultBlockState(), 3);
            }

            BlockPos crown = pos.above(height);
            BlockState leaves = PALM_LEAVES.get().defaultBlockState().setValue(LeavesBlock.PERSISTENT, true);
            for (int dx = -2; dx <= 2; dx++) {
                for (int dz = -2; dz <= 2; dz++) {
                    int distance = Math.abs(dx) + Math.abs(dz);
                    if (distance > 2) {
                        continue;
                    }
                    BlockPos leafPos = crown.offset(dx, distance == 2 ? -1 : 0, dz);
                    if (level.isEmptyBlock(leafPos)) {
                        level.setBlock(leafPos, leaves, 2);
                    }
                }
            }
            level.setBlock(crown, leaves, 2);
        }
    }

    public static class PalmTreeSaplingBlock extends SaplingBlock {
        private static final TreeGrower PALM_TREE_GROWER =
                new TreeGrower("palm_tree", Optional.empty(), Optional.empty(), Optional.empty());

        public PalmTreeSaplingBlock(BlockBehaviour.Properties properties) {
            super(PALM_TREE_GROWER, properties);
        }

        @Override
        protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
            return state.is(Blocks.SAND) || state.is(Blocks.RED_SAND) || super.mayPlaceOn(state, level, pos);
        }

        @Override
        public void advanceTree(ServerLevel level, BlockPos pos, BlockState state, RandomSource random) {
            if (state.getValue(STAGE) == 0) {
                level.setBlock(pos, state.cycle(STAGE), 4);
                return;
            }

            int height = 5 + random.nextInt(3);
            for (int i = 0; i < height; i++) {
                level.setBlock(pos.above(i), PALMTREELOG.get().defaultBlockState(), 3);
            }

            BlockPos crown = pos.above(height);
            BlockState leaves = PALMTREELEAVES.get().defaultBlockState().setValue(LeavesBlock.PERSISTENT, true);
            for (int dx = -2; dx <= 2; dx++) {
                for (int dz = -2; dz <= 2; dz++) {
                    int distance = Math.abs(dx) + Math.abs(dz);
                    if (distance > 2) {
                        continue;
                    }
                    BlockPos leafPos = crown.offset(dx, distance == 2 ? -1 : 0, dz);
                    if (level.isEmptyBlock(leafPos)) {
                        level.setBlock(leafPos, leaves, 2);
                    }
                }
            }
            level.setBlock(crown, leaves, 2);
        }
    }

    // ==================== 植物 / 花草 ====================
    // 芦荟：可做 BushBlock 或 FlowerBlock，需自定义 mayPlaceOn 和生长逻辑，这里先用 FlowerBlock 占位
    public static final DeferredBlock<FlowerBlock> ALOEVERA =
            BLOCKS.register("aloevera", () -> new FlowerBlock(
                    MobEffects.REGENERATION, 100, BlockBehaviour.Properties.ofFullCopy(Blocks.POPPY)));

    // 夜光花（发光花，可用 FlowerBlock + lightLevel）
    public static final DeferredBlock<FlowerBlock> NIGHTBLOOM =
            BLOCKS.register("nightbloom", () -> new FlowerBlock(
                    MobEffects.GLOWING, 100, BlockBehaviour.Properties.ofFullCopy(Blocks.POPPY).lightLevel(s -> 10)));

    // 苦力怕花（普通花）
    public static final DeferredBlock<FlowerBlock> CREEPERBLOSSOM =
            BLOCKS.register("creeperblossom", () -> new FlowerBlock(
                    MobEffects.MOVEMENT_SPEED, 100, BlockBehaviour.Properties.ofFullCopy(Blocks.POPPY)));

    // 风滚草：原版是滚动实体/方块，先用 BushBlock 占位
    public static final DeferredBlock<Block> TUMBLEWEED =
            BLOCKS.register("tumbleweed", () -> new Block(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_BUSH)));

    public static final DeferredBlock<Block> QUICKSAND =
            BLOCKS.register("quicksand", () -> new Block(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.SAND)));

    // ==================== 砂土 / 流沙 ====================
    // 有水田/沙土多湿度变体：先用普通方块占位，后面按 properties 加
    public static final DeferredBlock<Block> WATEREDDIRT =
            BLOCKS.register("watereddirt", () -> new Block(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.FARMLAND)));


    // ==================== 矿物块 ====================
    public static final DeferredBlock<Block> JASPER =
            BLOCKS.register("jasper", () -> new Block(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));

    // ==================== 棕榈树系列 ====================
    public static final DeferredBlock<RotatedPillarBlock> PALMTREELOG =
            BLOCKS.register("palmtreelog", () -> new RotatedPillarBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)));

    public static final DeferredBlock<Block> PALMTREEPLANK =
            BLOCKS.register("palmtreeplank", () -> new Block(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));

    public static final DeferredBlock<SlabBlock> PALMTREESLAB =
            BLOCKS.register("palmtreeslab", () -> new SlabBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB)));

    // 双层半砖：原版通常用同一方块的不同状态，这里按独立 ID 占位为普通方块
    public static final DeferredBlock<Block> PALMTREEDOUBLESLAB =
            BLOCKS.register("palmtreedoubleslab", () -> new Block(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));

    public static final DeferredBlock<StairBlock> PALMTREESTAIRS =
            BLOCKS.register("palmtreestairs", () -> new StairBlock(
                    PALMTREEPLANK.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS)));

    public static final DeferredBlock<LeavesBlock> PALMTREELEAVES =
            BLOCKS.register("palmtreeleaves", () -> new LeavesBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));

    // 棕榈树苗：使用独立生长逻辑，生成新的 palmtreelog / palmtreeleaves
    public static final DeferredBlock<PalmTreeSaplingBlock> PALMTREESAPLING =
            BLOCKS.register("palmtreesapling", () -> new PalmTreeSaplingBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));

    // ==================== 装饰 / 机制方块 ====================
    // 尖刺：用普通方块占位，后续可做伤害碰撞
    public static final DeferredBlock<Block> SPIKES =
            BLOCKS.register("spikes", () -> new Block(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BARS)));

    /*public static final DeferredBlock<Block> CAMPFIRE =
            BLOCKS.register("campfire", () -> new Block(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.CAMPFIRE)));*/

    // 生物头颅：一个方块 18 个变体（blockstate variant=0..17），空手右键切换
    public static final DeferredBlock<MobSkullsBlock> MOBSKULLS =
            BLOCKS.register("mobskulls", () -> new MobSkullsBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.SKELETON_SKULL)));

    // 墓碑：还原原版 Project Zulu 的多块头模型，放置时朝向玩家
    public static final DeferredBlock<TombstoneBlock> TOMBSTONE =
            BLOCKS.register("tombstone", () -> new TombstoneBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion()));

    // 通用花盆：原版 FlowerPotBlock 需要传入内部方块，这里先用普通方块占位
    public static final DeferredBlock<Block> UNIVERSALFLOWERPOT =
            BLOCKS.register("universalflowerpot", () -> new Block(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWER_POT)));

    // 传统酿造台 / 下界酿造台：先用普通方块占位，后续挂 BrewingStandBlockEntity
    public static final DeferredBlock<Block> BREWINGSTANDSINGLE =
            BLOCKS.register("brewingstandsingle", () -> new Block(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BREWING_STAND)));

    public static final DeferredBlock<Block> BREWINGSTANDTRIPLE =
            BLOCKS.register("brewingstandtriple", () -> new Block(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BREWING_STAND)));

    // 受限刷怪笼：暂用普通方块占位；要恢复刷怪行为需要单独注册 BlockEntityType 和自定义刷怪笼方块实体
    public static final DeferredBlock<Block> LIMITEDMOBSPAWNER =
            BLOCKS.register("limitedmobspawner", () -> new Block(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.SPAWNER)));










    // ==================== 纯物品 ====================
    public static final DeferredItem<Item> COCONUT_ITEM =
            ITEMS.registerSimpleItem("coconut");

    // ==================== 方块物品 ====================
    // 植物 / 花草
    public static final DeferredItem<BlockItem> ALOEVERA_ITEM =
            ITEMS.registerSimpleBlockItem(block.ALOEVERA);

    public static final DeferredItem<BlockItem> NIGHTBLOOM_ITEM =
            ITEMS.registerSimpleBlockItem(block.NIGHTBLOOM);

    public static final DeferredItem<BlockItem> CREEPERBLOSSOM_ITEM =
            ITEMS.registerSimpleBlockItem(block.CREEPERBLOSSOM);

    public static final DeferredItem<BlockItem> TUMBLEWEED_ITEM =
            ITEMS.registerSimpleBlockItem(block.TUMBLEWEED);

    // 砂土 / 流沙
    public static final DeferredItem<BlockItem> WATEREDDIRT_ITEM =
            ITEMS.registerSimpleBlockItem(block.WATEREDDIRT);

    public static final DeferredItem<BlockItem> QUICKSAND_ITEM =
            ITEMS.registerSimpleBlockItem(block.QUICKSAND);

    // 矿物块
    public static final DeferredItem<BlockItem> JASPER_ITEM =
            ITEMS.registerSimpleBlockItem(block.JASPER);

    // 棕榈树系列
    public static final DeferredItem<BlockItem> PALMTREELOG_ITEM =
            ITEMS.registerSimpleBlockItem(block.PALMTREELOG);

    public static final DeferredItem<BlockItem> PALMTREEPLANK_ITEM =
            ITEMS.registerSimpleBlockItem(block.PALMTREEPLANK);

    public static final DeferredItem<BlockItem> PALMTREESLAB_ITEM =
            ITEMS.registerSimpleBlockItem(block.PALMTREESLAB);

    public static final DeferredItem<BlockItem> PALMTREEDOUBLESLAB_ITEM =
            ITEMS.registerSimpleBlockItem(block.PALMTREEDOUBLESLAB);

    public static final DeferredItem<BlockItem> PALMTREESTAIRS_ITEM =
            ITEMS.registerSimpleBlockItem(block.PALMTREESTAIRS);

    public static final DeferredItem<BlockItem> PALMTREELEAVES_ITEM =
            ITEMS.registerSimpleBlockItem(block.PALMTREELEAVES);

    public static final DeferredItem<BlockItem> PALMTREESAPLING_ITEM =
            ITEMS.registerSimpleBlockItem(block.PALMTREESAPLING);

    // 装饰 / 机制方块
    public static final DeferredItem<BlockItem> SPIKES_ITEM =
            ITEMS.registerSimpleBlockItem(block.SPIKES);

    /*public static final DeferredItem<BlockItem> CAMPFIRE_ITEM =
            ITEMS.registerSimpleBlockItem(block.CAMPFIRE);*/

    public static final DeferredItem<BlockItem> MOBSKULLS_ITEM =
            ITEMS.registerSimpleBlockItem(block.MOBSKULLS);

    public static final DeferredItem<BlockItem> TOMBSTONE_ITEM =
            ITEMS.registerSimpleBlockItem(block.TOMBSTONE);

    public static final DeferredItem<BlockItem> UNIVERSALFLOWERPOT_ITEM =
            ITEMS.registerSimpleBlockItem(block.UNIVERSALFLOWERPOT);

    public static final DeferredItem<BlockItem> BREWINGSTANDSINGLE_ITEM =
            ITEMS.registerSimpleBlockItem(block.BREWINGSTANDSINGLE);

    public static final DeferredItem<BlockItem> BREWINGSTANDTRIPLE_ITEM =
            ITEMS.registerSimpleBlockItem(block.BREWINGSTANDTRIPLE);

    public static final DeferredItem<BlockItem> LIMITEDMOBSPAWNER_ITEM =
            ITEMS.registerSimpleBlockItem(block.LIMITEDMOBSPAWNER);

    public static class MobSkullsBlock extends Block {
        public static final IntegerProperty VARIANT = IntegerProperty.create("variant", 0, 17);
        private static final VoxelShape SHAPE = Shapes.box(0.125D, 0.0D, 0.125D, 0.875D, 0.75D, 0.875D);

        public MobSkullsBlock(BlockBehaviour.Properties properties) {
            super(properties);
            this.registerDefaultState(this.stateDefinition.any().setValue(VARIANT, 0));
        }

        @Override
        protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            builder.add(VARIANT);
        }

        @Override
        protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
            return SHAPE;
        }

        @Override
        protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
            if (!level.isClientSide) {
                level.setBlock(pos, state.cycle(VARIANT), 3);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
    }

    public static class TombstoneBlock extends Block {
        public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
        private static final VoxelShape SHAPE = Shapes.box(0.1D, 0.0D, 0.1D, 0.9D, 1.0D, 0.9D);

        public TombstoneBlock(BlockBehaviour.Properties properties) {
            super(properties);
            this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
        }

        @Override
        protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            builder.add(FACING);
        }

        @Override
        public BlockState getStateForPlacement(BlockPlaceContext context) {
            return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
        }

        @Override
        protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
            return SHAPE;
        }
    }
}
