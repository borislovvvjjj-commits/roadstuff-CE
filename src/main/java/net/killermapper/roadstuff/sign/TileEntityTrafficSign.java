package net.killermapper.roadstuff.sign;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;

public class TileEntityTrafficSign extends TileEntity {
    private byte direction;
    private byte shape;
    private short type;

    @Override
    public void readFromNBT(NBTTagCompound tag) {
        super.readFromNBT(tag);
        direction = tag.getByte("Direction");
        shape = tag.getByte("Shape");
        type = tag.getShort("SignType");
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.setByte("Direction", direction);
        tag.setByte("Shape", shape);
        tag.setShort("SignType", type);
        return tag;
    }

    public int getDirection() {
        return direction & 3;
    }

    public int getShape() {
        return shape;
    }

    public int getType() {
        return type;
    }

    public void setDirection(int value) {
        direction = (byte) value;
        sync();
    }

    public void setSign(int newShape, int newType) {
        shape = (byte) newShape;
        type = (short) newType;
        sync();
    }

    private void sync() {
        markDirty();
        if (world != null) {
            IBlockState state = world.getBlockState(pos);
            world.notifyBlockUpdate(pos, state, state, 3);
        }
    }

    @Override
    public NBTTagCompound getUpdateTag() {
        return writeToNBT(new NBTTagCompound());
    }

    @Override
    public SPacketUpdateTileEntity getUpdatePacket() {
        return new SPacketUpdateTileEntity(pos, 0, getUpdateTag());
    }

    @Override
    public void onDataPacket(NetworkManager net, SPacketUpdateTileEntity packet) {
        readFromNBT(packet.getNbtCompound());
    }
}
