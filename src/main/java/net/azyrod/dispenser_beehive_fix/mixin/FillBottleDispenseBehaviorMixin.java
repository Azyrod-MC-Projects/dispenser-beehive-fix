package net.azyrod.dispenser_beehive_fix.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.FillBottleDispenseBehavior;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity.BeeReleaseStatus;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(FillBottleDispenseBehavior.class)
public class FillBottleDispenseBehaviorMixin {
    @Redirect(
            method = "execute",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/BeehiveBlock;releaseBeesAndResetHoneyLevel("
                            + "Lnet/minecraft/world/level/Level;"
                            + "Lnet/minecraft/world/level/block/state/BlockState;"
                            + "Lnet/minecraft/core/BlockPos;"
                            + "Lnet/minecraft/world/entity/player/Player;"
                            + "Lnet/minecraft/world/level/block/entity/BeehiveBlockEntity$BeeReleaseStatus;"
                            + ")V"
            )
    )
    private static void dispenserBottleHarvest$onlyResetHoneyLevel(
            BeehiveBlock beehiveBlock,
            Level level,
            BlockState blockState,
            BlockPos blockPos,
            Player player,
            BeeReleaseStatus beeReleaseStatus
    ) {
        beehiveBlock.resetHoneyLevel(level, blockState, blockPos);
    }
}
