package net.fallenorder.eschatomagicon.block.tutorial;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;

public class SoundBlock extends Block
{
    public SoundBlock(Properties pProperties)
    {
        super(pProperties);
    }

    @Override
    public @NotNull InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
        if (pLevel.isClientSide) {
            pLevel.playSound(pPlayer, pPos, SoundEvents.AMETHYST_BLOCK_BREAK, SoundSource.BLOCKS,
                    1f, 1f);
            for(int i = 0; i < 3; i++) {
                pLevel.addParticle(ParticleTypes.NOTE,
                        pPos.getX() + 0.5D + (pLevel.random.nextDouble() - 0.5D) * 0.5D,
                        pPos.getY() + 0.9D + (pLevel.random.nextDouble() - 0.3D) * 0.3D,
                        pPos.getZ() + 0.5D + (pLevel.random.nextDouble() - 0.5D) * 0.5D,
                        pLevel.random.nextDouble(), 0, 0);
            }
        }

        return InteractionResult.SUCCESS;
    }
}
