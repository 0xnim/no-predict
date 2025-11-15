package xyz.nim.nopredict.mixin.client;

import net.minecraft.block.TripwireBlock;
import net.minecraft.block.TripwireHookBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public class ClientPlayerInteractionManagerMixin {

    @Inject(method = "breakBlock",
            at = @At("HEAD"),
            cancellable = true)
    private void preventTripwireBreakPrediction(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        World world = MinecraftClient.getInstance().world;
        
        if (world != null && world.isClient) {
            var state = world.getBlockState(pos);
            
            if (state.getBlock() instanceof TripwireBlock || state.getBlock() instanceof TripwireHookBlock) {
                cir.setReturnValue(false);
            }
        }
    }
}