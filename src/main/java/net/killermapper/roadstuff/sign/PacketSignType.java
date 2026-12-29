package net.killermapper.roadstuff.sign;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class PacketSignType implements IMessage {
    private short type;
    private byte shape;
    private BlockPos pos;

    public PacketSignType() {
    }

    public PacketSignType(int shape, int type, BlockPos pos) {
        this.shape = (byte) shape;
        this.type = (short) type;
        this.pos = pos;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        type = buf.readShort();
        shape = buf.readByte();
        pos = BlockPos.fromLong(buf.readLong());
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeShort(type);
        buf.writeByte(shape);
        buf.writeLong(pos.toLong());
    }

    public static class Handler implements IMessageHandler<PacketSignType, IMessage> {
        @Override
        public IMessage onMessage(PacketSignType message, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().player;
            player.getServerWorld().addScheduledTask(() -> {
                // Never trust the client: loaded chunk, within reach, allowed to edit, valid values.
                if (!player.world.isBlockLoaded(message.pos) || player.getDistanceSqToCenter(message.pos) > 64.0D
                        || !player.world.isBlockModifiable(player, message.pos) || !player.isAllowEdit()
                        || !SignTypes.valid(message.shape, message.type)) {
                    return;
                }
                TileEntity tile = player.world.getTileEntity(message.pos);
                if (tile instanceof TileEntityTrafficSign) {
                    ((TileEntityTrafficSign) tile).setSign(message.shape, message.type);
                }
            });
            return null;
        }
    }
}
