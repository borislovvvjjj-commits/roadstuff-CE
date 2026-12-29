package net.killermapper.roadstuff.blocks;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BlockRoad extends BlockMeta {
    private final int variants;
    /** placement[variant][player direction] = metadata */
    private final int[][] placement;

    BlockRoad(int variants, int[][] placement) {
        super(Material.ROCK);
        this.variants = variants;
        this.placement = placement;
    }

    @Override
    protected int variants() {
        return variants;
    }

    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY,
            float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        int variant = meta >= 0 && meta < variants ? meta : 0;
        return getStateFromMeta(placement[variant][direction(placer, 2.5D)]);
    }
}
