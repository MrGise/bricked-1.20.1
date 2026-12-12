package net.MrGise.bricked.content.block.custom;

import net.MrGise.bricked.Bricked;
import net.MrGise.bricked.content.client.screen.BrickStationMenu;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class BrickStation extends Block {
    private static final Text CONTAINER_TITLE = Bricked.util.key().withId("container", "brick_station");

    public BrickStation(Settings properties) {
        super(properties);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView view, BlockPos pos, ShapeContext context) {
        return VoxelShapes.union(Block.createCuboidShape(0, 0, 0, 2, 14, 2), Block.createCuboidShape(0, 0, 14, 2, 14, 16),
                Block.createCuboidShape(14, 0, 0, 16, 14, 2), Block.createCuboidShape(14, 0, 14, 16, 14, 16),
                Block.createCuboidShape(0, 14, 0, 16, 16, 16));
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult result) {
        if (world.isClient()) {
            return ActionResult.SUCCESS;
        } else {
            player.openHandledScreen(state.createScreenHandlerFactory(world, pos));
            return ActionResult.CONSUME;
        }
    }

    @Override
    public @Nullable NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) {
        return new SimpleNamedScreenHandlerFactory((i, inv, player) -> new BrickStationMenu(i, inv, ScreenHandlerContext.create(world, pos)), CONTAINER_TITLE);
    }
}
