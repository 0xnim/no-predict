package xyz.nim.nopredict.mixin.client;

import net.minecraft.block.BlockState;
import net.minecraft.block.TripwireHookBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TripwireHookBlock.class)
public class TripwireHookBlockMixin {

    @Inject(method = "getStateForNeighborUpdate",
            at = @At("HEAD"),
            cancellable = true)
    private void preventPredictionAttach(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random, CallbackInfoReturnable<BlockState> cir) {
        if (world instanceof net.minecraft.world.World w && w.isClient) {
            cir.setReturnValue(state);
        }
    }
}