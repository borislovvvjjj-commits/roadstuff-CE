package net.killermapper.roadstuff.blocks;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

/** Half and double slabs. Bit 8 of the metadata marks an upper half slab. */
public class BlockRoadSlab extends BlockMeta {
    private static final AxisAlignedBB BOTTOM = new AxisAlignedBB(0, 0, 0, 1, 0.5, 1);
    private static final AxisAlignedBB TOP = new AxisAlignedBB(0, 0.5, 0, 1, 1, 1);

    private final boolean isDouble;
    private final int variants;
    /** rotation[variant][player direction] = metadata without the top bit */
    private final int[][] rotation;
    private BlockRoadSlab half;
    private BlockRoadSlab full;

    BlockRoadSlab(boolean isDouble, int variants, int[][] rotation) {
        super(Material.ROCK);
        this.isDouble = isDouble;
        this.variants = variants;
        this.rotation = rotation;
        this.fullBlock = isDouble;
        this.useNeighborBrightness = !isDouble;
        setLightOpacity(isDouble ? 255 : 0);
    }

    void pair(BlockRoadSlab halfSlab, BlockRoadSlab doubleSlab) {
        this.half = halfSlab;
        this.full = doubleSlab;
    }

    public BlockRoadSlab fullSlab() {
        return full;
    }

    @Override
    protected int variants() {
        return variants;
    }

    @Override
    public int variantOf(int meta) {
        return (meta & 7) % variants;
    }

    public int rotatedMeta(int variant, EntityLivingBase placer) {
        return rotation[variant >= 0 && variant < variants ? variant : 0][direction(placer, 0.5D)];
    }

    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY,
            float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        int result = rotatedMeta(meta, placer);
        if (!isDouble && (facing == EnumFacing.DOWN || (facing != EnumFacing.UP && hitY > 0.5F))) {
            result |= 8;
        }
        return getStateFromMeta(result);
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos) {
        if (isDouble) {
            return FULL_BLOCK_AABB;
        }
        return (state.getValue(META) & 8) != 0 ? TOP : BOTTOM;
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        // Also called from the Block constructor, before isDouble is assigned.
        return isDouble;
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return isDouble;
    }

    @Override
    public BlockFaceShape getBlockFaceShape(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        if (isDouble) {
            return BlockFaceShape.SOLID;
        }
        boolean top = (state.getValue(META) & 8) != 0;
        return face == (top ? EnumFacing.UP : EnumFacing.DOWN) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
    }

    @Override
    public boolean isSideSolid(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        return getBlockFaceShape(world, state, pos, side) == BlockFaceShape.SOLID;
    }

    @Override
    public boolean doesSideBlockRendering(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing face) {
        return getBlockFaceShape(world, state, pos, face) == BlockFaceShape.SOLID;
    }

    @Override
    public Item getItemDropped(IBlockState state, Random rand, int fortune) {
        return Item.getItemFromBlock(half);
    }

    @Override
    public int quantityDropped(Random random) {
        return isDouble ? 2 : 1;
    }

    @Override
    public ItemStack getPickBlock(IBlockState state, RayTraceResult target, World world, BlockPos pos, EntityPlayer player) {
        return new ItemStack(half, 1, damageDropped(state));
    }

    @Override
    protected ItemStack getSilkTouchDrop(IBlockState state) {
        return new ItemStack(half, isDouble ? 2 : 1, damageDropped(state));
    }
}
