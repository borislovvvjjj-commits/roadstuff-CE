package net.killermapper.roadstuff.sign;

import net.killermapper.roadstuff.RoadStuff;
import net.killermapper.roadstuff.blocks.BlockMeta;
import net.minecraft.advancements.Advancement;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

/** Metadata 0 is a bare pole, 1 is a sign. Direction, shape and picture live in the tile entity. */
public class BlockTrafficSign extends BlockMeta {
    public BlockTrafficSign() {
        super(Material.IRON);
    }

    @Override
    protected int variants() {
        return 2;
    }

    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY,
            float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        return getStateFromMeta(meta & 1);
    }

    @Override
    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    @Override
    public TileEntity createTileEntity(World world, IBlockState state) {
        return new TileEntityTrafficSign();
    }

    @Override
    public void onBlockPlacedBy(World world, BlockPos pos, IBlockState state, EntityLivingBase placer, ItemStack stack) {
        TileEntity tile = world.getTileEntity(pos);
        if (tile instanceof TileEntityTrafficSign) {
            ((TileEntityTrafficSign) tile).setDirection(direction(placer, 2.5D));
        }
    }

    @Override
    public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand,
            EnumFacing facing, float hitX, float hitY, float hitZ) {
        TileEntity tile = world.getTileEntity(pos);
        if (state.getValue(META) == 0 || !(tile instanceof TileEntityTrafficSign)) {
            return false;
        }
        TileEntityTrafficSign sign = (TileEntityTrafficSign) tile;
        if (world.isRemote) {
            RoadStuff.proxy.openSignGui(sign);
        } else {
            grantConfigAdvancement((EntityPlayerMP) player);
            if (RoadStuff.enableDebug) {
                player.sendMessage(new TextComponentTranslation("tile.signdirection.number", sign.getDirection()));
                player.sendMessage(new TextComponentTranslation("tile.signshape.number", sign.getShape()));
                player.sendMessage(new TextComponentTranslation("tile.signtype.number", sign.getType()));
            }
        }
        return true;
    }

    private static void grantConfigAdvancement(EntityPlayerMP player) {
        Advancement advancement = player.getServerWorld().getAdvancementManager()
                .getAdvancement(new ResourceLocation(RoadStuff.MODID, "configsign"));
        if (advancement != null) {
            player.getAdvancements().grantCriterion(advancement, "done");
        }
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos) {
        TileEntity tile = world.getTileEntity(pos);
        if (!(tile instanceof TileEntityTrafficSign)) {
            return FULL_BLOCK_AABB;
        }
        TileEntityTrafficSign sign = (TileEntityTrafficSign) tile;
        double top = SignTypes.isLow(sign.getShape(), sign.getType()) ? 0.5D : 1.0D;
        boolean plate = state.getValue(META) != 0;
        switch (sign.getDirection()) {
            case 1:
                return plate ? new AxisAlignedBB(0.3, 0, 0, 0.5, top, 1) : new AxisAlignedBB(0.35, 0, 0.4, 0.5, top, 0.6);
            case 2:
                return plate ? new AxisAlignedBB(0, 0, 0.35, 1, top, 0.5) : new AxisAlignedBB(0.4, 0, 0.35, 0.6, top, 0.5);
            case 3:
                return plate ? new AxisAlignedBB(0.5, 0, 0, 0.7, top, 1) : new AxisAlignedBB(0.5, 0, 0.4, 0.65, top, 0.6);
            default:
                return plate ? new AxisAlignedBB(0, 0, 0.5, 1, top, 0.7) : new AxisAlignedBB(0.4, 0, 0.5, 0.6, top, 0.65);
        }
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return false;
    }

    @Override
    public BlockFaceShape getBlockFaceShape(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    @Override
    public EnumBlockRenderType getRenderType(IBlockState state) {
        // Drawn by the tile entity renderer.
        return EnumBlockRenderType.INVISIBLE;
    }
}
